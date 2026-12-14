package com.oppwa.mobile.connect.payment.ikanooi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.lang.ref.SoftReference;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class IkanoOiPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<IkanoOiPaymentParams> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    private static SoftReference<Pattern> f39731h;

    /* renamed from: i, reason: collision with root package name */
    private static SoftReference<Pattern> f39732i;

    /* renamed from: j, reason: collision with root package name */
    private static SoftReference<Pattern> f39733j;

    /* renamed from: g, reason: collision with root package name */
    private final String f39734g;

    public class a implements Parcelable.Creator<IkanoOiPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IkanoOiPaymentParams createFromParcel(Parcel parcel) {
            return new IkanoOiPaymentParams(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IkanoOiPaymentParams[] newArray(int i10) {
            return new IkanoOiPaymentParams[i10];
        }
    }

    public /* synthetic */ IkanoOiPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static boolean a(String str) {
        if (e().matcher(str).matches()) {
            return a(str, "ddMMyy");
        }
        return false;
    }

    private static boolean b(String str) {
        if (f().matcher(str).matches()) {
            return a(str, "ddMMyy");
        }
        return false;
    }

    private static boolean c(String str) {
        if (g().matcher(str).matches()) {
            return a(str, "yyyyMMdd");
        }
        return false;
    }

    private static Pattern e() {
        SoftReference<Pattern> softReference = f39733j;
        if (softReference == null || softReference.get() == null) {
            f39733j = new SoftReference<>(Pattern.compile("^[0-9]{6}-[a-zA-Z0-9]{4}$"));
        }
        return f39733j.get();
    }

    private static Pattern f() {
        SoftReference<Pattern> softReference = f39732i;
        if (softReference == null || softReference.get() == null) {
            f39732i = new SoftReference<>(Pattern.compile("^[0-9]{11}$"));
        }
        return f39732i.get();
    }

    private static Pattern g() {
        SoftReference<Pattern> softReference = f39731h;
        if (softReference == null || softReference.get() == null) {
            f39731h = new SoftReference<>(Pattern.compile("^[0-9]{12}$"));
        }
        return f39731h.get();
    }

    public static boolean isNationalIdentifierValid(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        str2.getClass();
        switch (str2) {
            case "IKANOOI_FI":
                return a(str);
            case "IKANOOI_NO":
                return b(str);
            case "IKANOOI_SE":
                return c(str);
            default:
                return false;
        }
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
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return Utils.compare(this.f39734g, ((IkanoOiPaymentParams) obj).f39734g);
        }
        return false;
    }

    public String getNationalIdentifier() {
        return this.f39734g;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("customer.identificationDocId", this.f39734g);
        paramsForRequest.put("customer.identificationDocType", "IDCARD");
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return this.f39734g.hashCode() + (super.hashCode() * 31);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f39734g);
    }

    public IkanoOiPaymentParams(String str, String str2, String str3) throws PaymentException {
        super(str, str2);
        if (!isNationalIdentifierValid(str3, str2)) {
            throw new PaymentException(PaymentError.getPaymentParamsNationalIdentifierInvalidError());
        }
        this.f39734g = str3;
    }

    private static boolean a(String str, String str2) {
        return b(str.substring(0, str2.length()), str2);
    }

    private static boolean b(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.parse(str);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    private IkanoOiPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39734g = parcel.readString();
    }
}
