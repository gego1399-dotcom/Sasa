package com.oppwa.mobile.connect.payment.bankaccount;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.Map;

/* loaded from: classes4.dex */
class c extends BankAccountPaymentParams {
    public static final Parcelable.Creator<c> CREATOR = new a();

    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public /* synthetic */ c(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("bankAccount.country", "DE");
        if (this.f39693h != null) {
            paramsForRequest.put("bankAccount.iban", getIban());
        }
        if (this.f39694i != null) {
            paramsForRequest.put("bankAccount.number", getAccountNumber());
        }
        if (this.f39695j != null) {
            paramsForRequest.put("bankAccount.bic", getBic());
        }
        if (this.f39696k != null) {
            paramsForRequest.put("bankAccount.bankCode", getBankCode());
        }
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    public c(String str, String str2, String str3, String str4, String str5) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.GIROPAY, null, str2, str3, str4, str5, null, null);
        if (str2 != null && !BankAccountPaymentParams.isIbanValid(str2)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankAccountIbanInvalidError());
        }
        if (str3 != null && !BankAccountPaymentParams.isAccountNumberValid(str3)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankAccountNumberInvalidError());
        }
        if (str4 != null && !BankAccountPaymentParams.isBicValid(str4)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankAccountBicInvalidError());
        }
        if (str5 != null && !BankAccountPaymentParams.isBankCodeValid(str5)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankAccountBankCodeInvalidError());
        }
    }

    private c(Parcel parcel) {
        super(parcel);
    }
}
