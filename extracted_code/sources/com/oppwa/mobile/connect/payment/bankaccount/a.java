package com.oppwa.mobile.connect.payment.bankaccount;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
class a extends BankAccountPaymentParams {
    public static final Parcelable.Creator<a> CREATOR = new C0011a();

    /* renamed from: com.oppwa.mobile.connect.payment.bankaccount.a$a, reason: collision with other inner class name */
    public class C0011a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public /* synthetic */ a(Parcel parcel, C0011a c0011a) {
        this(parcel);
    }

    @Override // com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        final Map<String, String> paramsForRequest = super.getParamsForRequest();
        final int i10 = 0;
        Optional.ofNullable(getHolder()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.payment.bankaccount.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        paramsForRequest.put("bankAccount.holder", (String) obj);
                        break;
                    case 1:
                        paramsForRequest.put("bankAccount.number", (String) obj);
                        break;
                    case 2:
                        paramsForRequest.put("bankAccount.routingNumber", (String) obj);
                        break;
                    default:
                        paramsForRequest.put("customParameters[ACI_INSTANTPAY.COUNTRY]", (String) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        Optional.ofNullable(getAccountNumber()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.payment.bankaccount.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        paramsForRequest.put("bankAccount.holder", (String) obj);
                        break;
                    case 1:
                        paramsForRequest.put("bankAccount.number", (String) obj);
                        break;
                    case 2:
                        paramsForRequest.put("bankAccount.routingNumber", (String) obj);
                        break;
                    default:
                        paramsForRequest.put("customParameters[ACI_INSTANTPAY.COUNTRY]", (String) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        Optional.ofNullable(getBankCode()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.payment.bankaccount.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        paramsForRequest.put("bankAccount.holder", (String) obj);
                        break;
                    case 1:
                        paramsForRequest.put("bankAccount.number", (String) obj);
                        break;
                    case 2:
                        paramsForRequest.put("bankAccount.routingNumber", (String) obj);
                        break;
                    default:
                        paramsForRequest.put("customParameters[ACI_INSTANTPAY.COUNTRY]", (String) obj);
                        break;
                }
            }
        });
        final int i13 = 3;
        Optional.ofNullable(getCountry()).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.payment.bankaccount.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i13) {
                    case 0:
                        paramsForRequest.put("bankAccount.holder", (String) obj);
                        break;
                    case 1:
                        paramsForRequest.put("bankAccount.number", (String) obj);
                        break;
                    case 2:
                        paramsForRequest.put("bankAccount.routingNumber", (String) obj);
                        break;
                    default:
                        paramsForRequest.put("customParameters[ACI_INSTANTPAY.COUNTRY]", (String) obj);
                        break;
                }
            }
        });
        return paramsForRequest;
    }

    public a(String str, String str2, String str3, String str4, String str5) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.ACI_INSTANTPAY, str2, null, str3, null, str4, str5, null);
        if (str2.isEmpty() || !BankAccountPaymentParams.isHolderValid(str2)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankAccountHolderInvalidError());
        }
        if (str3.isEmpty() || !BankAccountPaymentParams.isAccountNumberValid(str3)) {
            throw new PaymentException(PaymentError.getPaymentParamsBankAccountNumberInvalidError());
        }
        if (str4.isEmpty() || !BankAccountPaymentParams.isRoutingNumberValid(str4)) {
            throw new PaymentException(PaymentError.getPaymentParamsRoutingNumberInvalidError());
        }
        if (!BankAccountPaymentParams.isCountryValid(str5)) {
            throw new PaymentException(PaymentError.getPaymentParamsCountryCodeInvalidError());
        }
    }

    private a(Parcel parcel) {
        super(parcel);
    }
}
