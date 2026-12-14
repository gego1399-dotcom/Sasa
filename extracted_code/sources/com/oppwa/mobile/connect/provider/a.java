package com.oppwa.mobile.connect.provider;

import A.B;
import android.text.TextUtils;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.ImagesRequest;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.model.BinInfo;
import com.oppwa.mobile.connect.provider.parser.BinInfoResponseParser;
import com.oppwa.mobile.connect.provider.parser.BrandsValidationResponseParser;
import com.oppwa.mobile.connect.provider.parser.CheckoutDataResponseParser;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import com.oppwa.mobile.connect.provider.parser.ImagesResponseParser;
import com.oppwa.mobile.connect.provider.parser.ThreeDSAuthResponseParser;
import com.oppwa.mobile.connect.provider.parser.transaction.TransactionResponseParserFactory;
import com.oppwa.mobile.connect.utils.Logger;
import com.oppwa.mobile.connect.utils.StringUtils;
import io.sentry.protocol.User;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class a {
    public Transaction a(Connect.ProviderMode providerMode, String str, Transaction transaction) throws PaymentException {
        PaymentParams paymentParams = transaction.getPaymentParams();
        String m = B.m("/v1/checkouts/", paymentParams.getCheckoutId(), str);
        try {
            Map<String, String> paramsForRequest = paymentParams.getParamsForRequest();
            a(paymentParams, m);
            TransactionResponseParserFactory.createParser(paymentParams.getPaymentBrand()).parse(StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, m, paramsForRequest, paymentParams.getCheckoutId())), transaction);
            return transaction;
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    public CheckoutInfo b(Connect.ProviderMode providerMode, String str) throws PaymentException {
        String format = String.format("/v1/checkouts/%1$s", str);
        Logger.info("Request: [GET] ".concat(format));
        try {
            String inputStreamToString = StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, format, null, str));
            if (TextUtils.isEmpty(inputStreamToString)) {
                throw new IllegalArgumentException("CheckoutInfo response is empty");
            }
            return new CheckoutInfoResponseParser().parse(inputStreamToString);
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    public HashMap<String, String> c(Connect.ProviderMode providerMode, String str) throws PaymentException {
        try {
            String inputStreamToString = StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, String.format("/v1/checkouts/%1$s/configuration/IDEAL_BANKS", str), null, str));
            if (inputStreamToString.isEmpty()) {
                return null;
            }
            return a(new JSONArray(inputStreamToString));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    public CheckoutData a(Connect.ProviderMode providerMode, String str) throws PaymentException {
        try {
            return new CheckoutDataResponseParser().parse(StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, String.format("/v1/checkouts/%1$s/data", str), null, str)));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError((String) Optional.ofNullable(e10.getMessage()).orElse("Malformed server response.")));
        }
    }

    public BrandsValidation a(Connect.ProviderMode providerMode, String str, String[] strArr) throws PaymentException {
        String str2 = String.format("/v1/checkouts/%1$s/brand?names=", str) + a(strArr);
        Logger.info("Request: [GET] " + str2);
        try {
            return new BrandsValidation(new BrandsValidation.Filter(new BrandsValidationResponseParser().parse(StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, str2, null, str)))).filter(strArr));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    public ImagesRequest a(Connect.ProviderMode providerMode, String[] strArr) throws PaymentException {
        try {
            return new ImagesResponseParser().parse(StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, "/v1/images?brands=" + a(strArr), null, null)));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    public BinInfo a(Connect.ProviderMode providerMode, String str, String str2) throws PaymentException {
        try {
            return new BinInfoResponseParser().parse(StringUtils.inputStreamToString(HttpUtils.makeRequest(providerMode, B.m("/v1/checkouts/", str2, "/bins"), Collections.singletonMap("bin", str), null)));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    public ThreeDS2Info a(String str, String str2) throws PaymentException {
        try {
            return new ThreeDSAuthResponseParser().parse(StringUtils.inputStreamToString(HttpUtils.a(str, (Map<String, String>) Collections.singletonMap("clientAuthRequest", str2))));
        } catch (Exception e10) {
            Logger.error(e10);
            throw new PaymentException(PaymentError.getPaymentProviderConnectionMalformedResponseError(e10.getMessage()));
        }
    }

    private static String a(String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            if (sb2.length() > 0) {
                sb2.append(',');
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private HashMap<String, String> a(JSONArray jSONArray) throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            hashMap.put(jSONObject.getString("name"), jSONObject.getString(User.JsonKeys.ID));
        }
        return hashMap;
    }

    public void a(PaymentParams paymentParams, String str) {
        StringBuilder sb2 = new StringBuilder(B.m("Request: [POST] ", str, "\n"));
        paymentParams.mask();
        Logger.info(sb2.toString());
        StringUtils.wipeString(sb2);
    }
}
