package com.oppwa.mobile.connect.payment.card;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public class CardPaymentParams extends BaseCardPaymentParams {
    public static final Parcelable.Creator<CardPaymentParams> CREATOR = new a();

    /* renamed from: j, reason: collision with root package name */
    private byte[] f39708j;

    /* renamed from: k, reason: collision with root package name */
    private final byte[] f39709k;

    /* renamed from: l, reason: collision with root package name */
    private final byte[] f39710l;
    private final byte[] m;
    private byte[] n;

    /* renamed from: o, reason: collision with root package name */
    private byte[] f39711o;

    /* renamed from: p, reason: collision with root package name */
    private BillingAddress f39712p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f39713q;

    public class a implements Parcelable.Creator<CardPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CardPaymentParams createFromParcel(Parcel parcel) {
            return new CardPaymentParams(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CardPaymentParams[] newArray(int i10) {
            return new CardPaymentParams[i10];
        }
    }

    public /* synthetic */ CardPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    private void a(BillingAddress billingAddress, Map<String, String> map) {
        a("billing.country", billingAddress.getCountry(), map);
        a("billing.state", billingAddress.getState(), map);
        a("billing.city", billingAddress.getCity(), map);
        a("billing.postcode", billingAddress.getPostCode(), map);
        a("billing.street1", billingAddress.getStreet1(), map);
        a("billing.street2", billingAddress.getStreet2(), map);
    }

    public static boolean isCardExpired(String str, String str2) {
        if (!isExpiryMonthValid(str) || !isExpiryYearValid(str2)) {
            return false;
        }
        int i10 = Calendar.getInstance().get(1);
        int i11 = Calendar.getInstance().get(2) + 1;
        int parseInt = Integer.parseInt(str);
        int parseInt2 = Integer.parseInt(str2);
        return parseInt2 < i10 || (parseInt2 == i10 && parseInt < i11);
    }

    public static boolean isCountryCodeValid(String str) {
        return str != null && com.oppwa.mobile.connect.payment.card.a.e().matcher(str).matches();
    }

    public static boolean isExpiryMonthValid(String str) {
        return str != null && com.oppwa.mobile.connect.payment.card.a.b().matcher(str).matches();
    }

    public static boolean isExpiryYearValid(String str) {
        return str != null && com.oppwa.mobile.connect.payment.card.a.c().matcher(str).matches();
    }

    public static boolean isHolderValid(String str) {
        if (str == null) {
            return false;
        }
        String normalizeHolder = Utils.normalizeHolder(str);
        if (normalizeHolder.isEmpty()) {
            return true;
        }
        return (!com.oppwa.mobile.connect.payment.card.a.d().matcher(normalizeHolder).matches() || Pattern.compile("^[0-9]{10,}$").matcher(Utils.normalizeCardNumber(str)).matches() || com.oppwa.mobile.connect.payment.card.a.a().matcher(str).matches()) ? false : true;
    }

    public static boolean isMobilePhoneNumberValid(String str) {
        return str != null && com.oppwa.mobile.connect.payment.card.a.e().matcher(str).matches();
    }

    public static boolean isNumberValid(String str, boolean z5) {
        String normalizeCardNumber = Utils.normalizeCardNumber(str);
        if (normalizeCardNumber == null || !com.oppwa.mobile.connect.payment.card.a.f().matcher(normalizeCardNumber).matches()) {
            return false;
        }
        if (z5) {
            return b.a(normalizeCardNumber);
        }
        return true;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        CardPaymentParams cardPaymentParams = (CardPaymentParams) obj;
        return this.f39713q == cardPaymentParams.f39713q && Arrays.equals(this.f39708j, cardPaymentParams.f39708j) && Arrays.equals(this.f39709k, cardPaymentParams.f39709k) && Arrays.equals(this.f39710l, cardPaymentParams.f39710l) && Arrays.equals(this.m, cardPaymentParams.m) && Arrays.equals(this.n, cardPaymentParams.n) && Arrays.equals(this.f39711o, cardPaymentParams.f39711o) && Objects.equals(this.f39712p, cardPaymentParams.f39712p);
    }

    public BillingAddress getBillingAddress() {
        return this.f39712p;
    }

    public String getCountryCode() {
        return Utils.stringFromBytes(this.f39711o);
    }

    public String getExpiryMonth() {
        return Utils.stringFromBytes(this.f39710l);
    }

    public String getExpiryYear() {
        return Utils.stringFromBytes(this.m);
    }

    public String getHolder() {
        return Utils.stringFromBytes(this.f39709k);
    }

    public String getMobilePhone() {
        return Utils.stringFromBytes(this.n);
    }

    public String getNumber() {
        return Utils.stringFromBytes(this.f39708j);
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        if (this.f39709k != null) {
            paramsForRequest.put("card.holder", getHolder());
        }
        paramsForRequest.put("card.number", getNumber());
        if (this.f39710l != null) {
            paramsForRequest.put("card.expiryMonth", getExpiryMonth());
        }
        if (this.m != null) {
            paramsForRequest.put("card.expiryYear", getExpiryYear());
        }
        if (this.f39713q) {
            paramsForRequest.put("createRegistration", "true");
        }
        if (this.n != null) {
            paramsForRequest.put("customer.mobile", getMobilePhone());
        }
        if (this.f39711o != null) {
            paramsForRequest.put("customParameters[MOBILE_COUNTRY_CODE]", getCountryCode());
        }
        BillingAddress billingAddress = this.f39712p;
        if (billingAddress != null) {
            a(billingAddress, paramsForRequest);
        }
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return Arrays.hashCode(this.f39711o) + AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(Objects.hash(Integer.valueOf(super.hashCode()), this.f39712p, Boolean.valueOf(this.f39713q)) * 31, 31, this.f39708j), 31, this.f39709k), 31, this.f39710l), 31, this.m), 31, this.n);
    }

    public boolean isTokenizationEnabled() {
        return this.f39713q;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public void mask() {
        super.mask();
        String number = getNumber();
        if (number.length() > 4) {
            this.f39708j = number.substring(number.length() - 4).getBytes();
        }
    }

    public PaymentParams setBillingAddress(BillingAddress billingAddress) {
        this.f39712p = billingAddress;
        return this;
    }

    public void setCountryCode(String str) {
        this.f39711o = Utils.bytesFromString(str);
    }

    public void setMobilePhone(String str) {
        this.n = Utils.bytesFromString(str);
    }

    public CardPaymentParams setTokenizationEnabled(boolean z5) {
        this.f39713q = z5;
        return this;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        Utils.writeByteArray(parcel, this.f39709k);
        Utils.writeByteArray(parcel, this.f39708j);
        Utils.writeByteArray(parcel, this.f39710l);
        Utils.writeByteArray(parcel, this.m);
        Utils.writeByteArray(parcel, this.n);
        Utils.writeByteArray(parcel, this.f39711o);
        parcel.writeParcelable(this.f39712p, 0);
        parcel.writeByte(this.f39713q ? (byte) 1 : (byte) 0);
    }

    public CardPaymentParams(String str, String str2, String str3, String str4, String str5, String str6, String str7) throws PaymentException {
        super(str, str2);
        if (str4 != null && !isHolderValid(str4)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardHolderInvalidError());
        }
        if (!isNumberValid(str3, false)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardNumberInvalidError());
        }
        if (str5 != null && !isExpiryMonthValid(str5)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardMonthInvalidError());
        }
        if (str6 != null && !isExpiryYearValid(str6)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardYearInvalidError());
        }
        if (str7 != null && !BaseCardPaymentParams.isCvvValid(str7)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardCvvInvalidError());
        }
        this.f39709k = Utils.bytesFromString(Utils.normalizeHolder(str4));
        this.f39708j = Utils.normalizeCardNumber(str3).getBytes();
        this.f39710l = Utils.bytesFromString(str5);
        this.m = Utils.bytesFromString(str6);
        a(str7);
        this.f39713q = false;
    }

    public CardPaymentParams(String str, String str2, String str3, String str4, String str5, String str6) throws PaymentException {
        this(str, "", str2, str3, str4, str5, str6);
    }

    private CardPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39709k = Utils.readByteArray(parcel);
        this.f39708j = Utils.readByteArray(parcel);
        this.f39710l = Utils.readByteArray(parcel);
        this.m = Utils.readByteArray(parcel);
        this.n = Utils.readByteArray(parcel);
        this.f39711o = Utils.readByteArray(parcel);
        this.f39712p = (BillingAddress) parcel.readParcelable(BillingAddress.class.getClassLoader());
        this.f39713q = parcel.readByte() != 0;
    }
}
