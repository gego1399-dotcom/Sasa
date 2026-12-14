package com.oppwa.mobile.connect.payment.card;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.Arrays;
import java.util.Map;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public class IkanoPrivateLabelVAPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<IkanoPrivateLabelVAPaymentParams> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f39714g;

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f39715h;

    /* renamed from: i, reason: collision with root package name */
    private final byte[] f39716i;

    /* renamed from: j, reason: collision with root package name */
    private final byte[] f39717j;

    public class a implements Parcelable.Creator<IkanoPrivateLabelVAPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IkanoPrivateLabelVAPaymentParams createFromParcel(Parcel parcel) {
            return new IkanoPrivateLabelVAPaymentParams(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IkanoPrivateLabelVAPaymentParams[] newArray(int i10) {
            return new IkanoPrivateLabelVAPaymentParams[i10];
        }
    }

    public /* synthetic */ IkanoPrivateLabelVAPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static boolean isAccountExpired(String str, String str2) {
        return CardPaymentParams.isCardExpired(str, str2);
    }

    public static boolean isAccountNumberValid(String str) {
        return CardPaymentParams.isNumberValid(str, false);
    }

    public static boolean isAccountVerificationValid(String str) {
        return str != null && com.oppwa.mobile.connect.payment.card.a.g().matcher(str).matches();
    }

    public static boolean isExpiryMonthValid(String str) {
        return CardPaymentParams.isExpiryMonthValid(str);
    }

    public static boolean isExpiryYearValid(String str) {
        return CardPaymentParams.isExpiryYearValid(str);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        IkanoPrivateLabelVAPaymentParams ikanoPrivateLabelVAPaymentParams = (IkanoPrivateLabelVAPaymentParams) obj;
        return Arrays.equals(this.f39714g, ikanoPrivateLabelVAPaymentParams.f39714g) && Arrays.equals(this.f39715h, ikanoPrivateLabelVAPaymentParams.f39715h) && Arrays.equals(this.f39716i, ikanoPrivateLabelVAPaymentParams.f39716i) && Arrays.equals(this.f39717j, ikanoPrivateLabelVAPaymentParams.f39717j);
    }

    public String getAccountNumber() {
        return Utils.stringFromBytes(this.f39714g);
    }

    public String getAccountVerification() {
        return Utils.stringFromBytes(this.f39717j);
    }

    public String getExpiryMonth() {
        return Utils.stringFromBytes(this.f39715h);
    }

    public String getExpiryYear() {
        return Utils.stringFromBytes(this.f39716i);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("customParameters[GIFT_CARD_NUMBER]", getAccountNumber());
        paramsForRequest.put("customParameters[GIFT_CARD_EXPIRY_DATE]", getExpiryMonth() + "/" + getExpiryYear());
        String accountVerification = getAccountVerification();
        if (!TextUtils.isEmpty(accountVerification)) {
            paramsForRequest.put("customParameters[GIFT_CARD_CODE]", accountVerification);
        }
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return Arrays.hashCode(this.f39717j) + AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(super.hashCode() * 31, 31, this.f39714g), 31, this.f39715h), 31, this.f39716i);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        Utils.writeByteArray(parcel, this.f39714g);
        Utils.writeByteArray(parcel, this.f39715h);
        Utils.writeByteArray(parcel, this.f39716i);
        Utils.writeByteArray(parcel, this.f39717j);
    }

    public IkanoPrivateLabelVAPaymentParams(String str, String str2, String str3, String str4, String str5) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.IKANO_PRIVATE_LABEL_VA);
        if (!isAccountNumberValid(str2)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardNumberInvalidError());
        }
        if (!isExpiryMonthValid(str3)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardMonthInvalidError());
        }
        if (!isExpiryYearValid(str4)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardYearInvalidError());
        }
        if (isAccountExpired(str3, str4)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardExpiredError());
        }
        if (!TextUtils.isEmpty(str5) && !isAccountVerificationValid(str5)) {
            throw new PaymentException(PaymentError.getPaymentParamsAccountVerificationInvalidError());
        }
        this.f39714g = Utils.bytesFromString(str2);
        this.f39715h = Utils.bytesFromString(str3);
        this.f39716i = Utils.bytesFromString(str4);
        this.f39717j = Utils.bytesFromString(str5);
    }

    private IkanoPrivateLabelVAPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39714g = Utils.readByteArray(parcel);
        this.f39715h = Utils.readByteArray(parcel);
        this.f39716i = Utils.readByteArray(parcel);
        this.f39717j = Utils.readByteArray(parcel);
    }
}
