package com.oppwa.mobile.connect.checkout.dialog;

import B.Z0;
import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentsClient;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.utils.googlepay.IsReadyToPayRequestJsonBuilder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tc.InterfaceC4870f;
import uc.C4920c;

/* loaded from: classes4.dex */
public class GooglePayHelper {
    public static final String GATEWAY = "aciworldwide";

    public static void a(PaymentsClient paymentsClient, IsReadyToPayRequest isReadyToPayRequest, InterfaceC4870f interfaceC4870f) {
        paymentsClient.c(isReadyToPayRequest).c(interfaceC4870f);
    }

    public static PaymentsClient getPaymentsClient(Context context, Connect.ProviderMode providerMode) {
        int i10 = providerMode == Connect.ProviderMode.LIVE ? 1 : 3;
        Z0 z02 = new Z0(5);
        z02.f(i10);
        return new PaymentsClient(context, uc.d.f55462a, new C4920c(z02), GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static void isReadyToPayWithGoogle(Context context, Connect.ProviderMode providerMode, String str, InterfaceC4870f interfaceC4870f) throws PaymentException {
        a(getPaymentsClient(context, providerMode), IsReadyToPayRequest.f(a(str).toString()), interfaceC4870f);
    }

    public static JSONObject a(String str) throws PaymentException {
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("allowedPaymentMethods");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    optJSONArray.getJSONObject(i10).remove("tokenizationSpecification");
                }
                return new IsReadyToPayRequestJsonBuilder().setAllowedPaymentMethods(optJSONArray).toJson();
            }
            return new JSONObject();
        } catch (JSONException e10) {
            throw new PaymentException(PaymentError.getUnexpectedExceptionError(e10));
        }
    }
}
