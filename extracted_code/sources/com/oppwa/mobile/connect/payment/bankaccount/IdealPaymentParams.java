package com.oppwa.mobile.connect.payment.bankaccount;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.Map;

/* loaded from: classes4.dex */
public class IdealPaymentParams extends BankAccountPaymentParams {
    public static final Parcelable.Creator<IdealPaymentParams> CREATOR = new a();
    public static final String DEFAULT_COUNTRY = "NL";

    public class a implements Parcelable.Creator<IdealPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IdealPaymentParams createFromParcel(Parcel parcel) {
            return new IdealPaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IdealPaymentParams[] newArray(int i10) {
            return new IdealPaymentParams[i10];
        }
    }

    public IdealPaymentParams(String str, String str2) throws PaymentException {
        this(str, str2, DEFAULT_COUNTRY);
        if (!BankAccountPaymentParams.isBankNameValid(str2)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankNameInvalidError());
        }
    }

    @Override // com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        String bankName = getBankName();
        if (bankName != null) {
            paramsForRequest.put("bankAccount.bankName", bankName);
        } else {
            paramsForRequest.put("customParameters[SHOPPER_ENABLE_IDEAL_V2_WIDGET]", "true");
        }
        paramsForRequest.put("bankAccount.country", getCountry());
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    public IdealPaymentParams(String str, String str2, String str3) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.IDEAL, null, null, null, null, null, str3, str2);
        if (!BankAccountPaymentParams.isCountryValid(str3)) {
            throw new PaymentException(PaymentError.getPaymentParamsCountryCodeInvalidError());
        }
    }

    public IdealPaymentParams(Parcel parcel) {
        super(parcel);
    }
}
