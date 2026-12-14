package com.oppwa.mobile.connect.payment.samsungpay;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams;
import java.util.Map;
import java.util.Optional;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SamsungPayPaymentParams extends VirtualAccountPaymentParams {
    public static final Parcelable.Creator<SamsungPayPaymentParams> CREATOR = new a();

    public class a implements Parcelable.Creator<SamsungPayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SamsungPayPaymentParams createFromParcel(Parcel parcel) {
            return new SamsungPayPaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SamsungPayPaymentParams[] newArray(int i10) {
            return new SamsungPayPaymentParams[i10];
        }
    }

    public SamsungPayPaymentParams(String str, String str2) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.SAMSUNGPAY, str2);
        this.f39677g = a(getPaymentToken());
    }

    private String a(String str) throws PaymentException {
        try {
            return new JSONObject(str).getJSONObject("3DS").toString();
        } catch (Exception e10) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_SAMSUNGPAY, "Failed to parse Samsung payment token from json. " + ((String) Optional.ofNullable(e10.getMessage()).orElse(""))));
        }
    }

    @Override // com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("customParameters[tokenSource]", CheckoutConstants.PaymentBrands.SAMSUNGPAY);
        paramsForRequest.put("threeDSecure.mobileFlow", "auto");
        return paramsForRequest;
    }

    public SamsungPayPaymentParams(Parcel parcel) {
        super(parcel);
    }
}
