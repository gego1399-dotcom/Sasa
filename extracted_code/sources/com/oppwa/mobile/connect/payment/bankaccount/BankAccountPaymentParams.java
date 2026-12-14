package com.oppwa.mobile.connect.payment.bankaccount;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public class BankAccountPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<BankAccountPaymentParams> CREATOR = new a();

    /* renamed from: o, reason: collision with root package name */
    private static SoftReference<Pattern> f39686o;

    /* renamed from: p, reason: collision with root package name */
    private static SoftReference<Pattern> f39687p;

    /* renamed from: q, reason: collision with root package name */
    private static SoftReference<Pattern> f39688q;

    /* renamed from: r, reason: collision with root package name */
    private static SoftReference<Pattern> f39689r;

    /* renamed from: s, reason: collision with root package name */
    private static SoftReference<Pattern> f39690s;

    /* renamed from: t, reason: collision with root package name */
    private static SoftReference<Pattern> f39691t;
    private static SoftReference<Pattern> u;

    /* renamed from: g, reason: collision with root package name */
    protected byte[] f39692g;

    /* renamed from: h, reason: collision with root package name */
    protected byte[] f39693h;

    /* renamed from: i, reason: collision with root package name */
    protected byte[] f39694i;

    /* renamed from: j, reason: collision with root package name */
    protected byte[] f39695j;

    /* renamed from: k, reason: collision with root package name */
    protected byte[] f39696k;

    /* renamed from: l, reason: collision with root package name */
    protected byte[] f39697l;
    protected byte[] m;
    protected boolean n;

    public class a implements Parcelable.Creator<BankAccountPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BankAccountPaymentParams createFromParcel(Parcel parcel) {
            return new BankAccountPaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BankAccountPaymentParams[] newArray(int i10) {
            return new BankAccountPaymentParams[i10];
        }
    }

    public BankAccountPaymentParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) throws PaymentException {
        super(str, str2);
        this.n = false;
        this.f39692g = Utils.bytesFromString(Utils.normalizeHolder(str3));
        this.f39693h = Utils.bytesFromString(str4);
        this.f39694i = Utils.bytesFromString(str5);
        this.f39695j = Utils.bytesFromString(str6);
        this.f39696k = Utils.bytesFromString(str7);
        this.f39697l = Utils.bytesFromString(str8);
        this.m = Utils.bytesFromString(str9);
    }

    public static BankAccountPaymentParams createAciInstantPayPaymentParams(String str, String str2, String str3, String str4, String str5) throws PaymentException {
        return new com.oppwa.mobile.connect.payment.bankaccount.a(str, str2, str3, str4, str5);
    }

    public static BankAccountPaymentParams createDirectDebitSepaPaymentParams(String str, String str2, String str3, boolean z5) throws PaymentException {
        return new b(str, str2, str3, z5);
    }

    public static BankAccountPaymentParams createGiroPayPaymentParams(String str, String str2, String str3, String str4, String str5) throws PaymentException {
        return new c(str, str2, str3, str4, str5);
    }

    @Deprecated
    public static BankAccountPaymentParams createIdealPaymentParams(String str, String str2) throws PaymentException {
        return new IdealPaymentParams(str, str2);
    }

    public static BankAccountPaymentParams createIdealTwoPaymentParams(String str, String str2) throws PaymentException {
        return new IdealPaymentParams(str, null, str2);
    }

    public static BankAccountPaymentParams createPaytrailPaymentParams(String str) throws PaymentException {
        return new e(str);
    }

    public static BankAccountPaymentParams createSofortPaymentParams(String str, String str2) throws PaymentException {
        return new f(str, str2);
    }

    private static Pattern e() {
        SoftReference<Pattern> softReference = f39689r;
        if (softReference == null || softReference.get() == null) {
            f39689r = new SoftReference<>(Pattern.compile("[0-9]{3,27}"));
        }
        return f39689r.get();
    }

    private static Pattern f() {
        SoftReference<Pattern> softReference = f39691t;
        if (softReference == null || softReference.get() == null) {
            f39691t = new SoftReference<>(Pattern.compile("[0-9]{1,12}"));
        }
        return f39691t.get();
    }

    private static Pattern g() {
        SoftReference<Pattern> softReference = f39688q;
        if (softReference == null || softReference.get() == null) {
            f39688q = new SoftReference<>(Pattern.compile("[\\s\\S]{1,255}"));
        }
        return f39688q.get();
    }

    private static Pattern h() {
        SoftReference<Pattern> softReference = f39690s;
        if (softReference == null || softReference.get() == null) {
            f39690s = new SoftReference<>(Pattern.compile("[a-zA-Z0-9]{8}$|^[a-zA-Z0-9]{11}"));
        }
        return f39690s.get();
    }

    private static Pattern i() {
        SoftReference<Pattern> softReference = f39687p;
        if (softReference == null || softReference.get() == null) {
            f39687p = new SoftReference<>(Pattern.compile("[A-Z]{2}"));
        }
        return f39687p.get();
    }

    public static boolean isAccountNumberValid(String str) {
        return str != null && e().matcher(str).matches();
    }

    public static boolean isBankCodeValid(String str) {
        return str != null && f().matcher(str).matches();
    }

    public static boolean isBankNameValid(String str) {
        return str != null && g().matcher(str).matches();
    }

    public static boolean isBicValid(String str) {
        return str != null && h().matcher(str).matches();
    }

    public static boolean isCountryValid(String str) {
        return str != null && i().matcher(str).matches();
    }

    public static boolean isHolderValid(String str) {
        String normalizeHolder;
        return (str == null || (normalizeHolder = Utils.normalizeHolder(str)) == null || !j().matcher(normalizeHolder).matches()) ? false : true;
    }

    public static boolean isIbanValid(String str) {
        return d.b(str);
    }

    public static boolean isRoutingNumberValid(String str) {
        return str != null && k().matcher(str).matches();
    }

    private static Pattern j() {
        SoftReference<Pattern> softReference = f39686o;
        if (softReference == null || softReference.get() == null) {
            f39686o = new SoftReference<>(Pattern.compile(".{3,128}"));
        }
        return f39686o.get();
    }

    private static Pattern k() {
        SoftReference<Pattern> softReference = u;
        if (softReference == null || softReference.get() == null) {
            u = new SoftReference<>(Pattern.compile("[0-9]{1,9}"));
        }
        return u.get();
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        BankAccountPaymentParams bankAccountPaymentParams = (BankAccountPaymentParams) obj;
        return this.n == bankAccountPaymentParams.n && Arrays.equals(this.f39692g, bankAccountPaymentParams.f39692g) && Arrays.equals(this.f39693h, bankAccountPaymentParams.f39693h) && Arrays.equals(this.f39694i, bankAccountPaymentParams.f39694i) && Arrays.equals(this.f39695j, bankAccountPaymentParams.f39695j) && Arrays.equals(this.f39696k, bankAccountPaymentParams.f39696k) && Arrays.equals(this.f39697l, bankAccountPaymentParams.f39697l) && Arrays.equals(this.m, bankAccountPaymentParams.m);
    }

    public String getAccountNumber() {
        return Utils.stringFromBytes(this.f39694i);
    }

    public String getBankCode() {
        return Utils.stringFromBytes(this.f39696k);
    }

    public String getBankName() {
        return Utils.stringFromBytes(this.m);
    }

    public String getBic() {
        return Utils.stringFromBytes(this.f39695j);
    }

    public String getCountry() {
        return Utils.stringFromBytes(this.f39697l);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Parcelable.Creator<?> getCreator() {
        return CREATOR;
    }

    public String getHolder() {
        return Utils.stringFromBytes(this.f39692g);
    }

    public String getIban() {
        return Utils.stringFromBytes(this.f39693h);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        return super.getParamsForRequest();
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(AbstractC4307q.d(super.hashCode() * 31, 31, this.f39692g), 31, this.f39693h), 31, this.f39694i), 31, this.f39695j), 31, this.f39696k), 31, this.f39697l), 31, this.m) + (this.n ? 1 : 0);
    }

    public boolean isTokenizationEnabled() {
        return this.n;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public void mask() {
        String iban;
        if (this.f39693h == null || (iban = getIban()) == null || iban.length() <= 4) {
            return;
        }
        this.f39693h = iban.substring(iban.length() - 4).getBytes();
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        Utils.writeByteArray(parcel, this.f39692g);
        Utils.writeByteArray(parcel, this.f39693h);
        Utils.writeByteArray(parcel, this.f39694i);
        Utils.writeByteArray(parcel, this.f39695j);
        Utils.writeByteArray(parcel, this.f39696k);
        Utils.writeByteArray(parcel, this.f39697l);
        Utils.writeByteArray(parcel, this.m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
    }

    public BankAccountPaymentParams(Parcel parcel) {
        super(parcel);
        this.n = false;
        this.f39692g = Utils.readByteArray(parcel);
        this.f39693h = Utils.readByteArray(parcel);
        this.f39694i = Utils.readByteArray(parcel);
        this.f39695j = Utils.readByteArray(parcel);
        this.f39696k = Utils.readByteArray(parcel);
        this.f39697l = Utils.readByteArray(parcel);
        this.m = Utils.readByteArray(parcel);
        this.n = parcel.readByte() != 0;
    }
}
