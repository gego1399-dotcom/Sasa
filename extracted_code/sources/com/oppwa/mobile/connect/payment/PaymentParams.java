package com.oppwa.mobile.connect.payment;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.provider.Connect;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class PaymentParams implements Parcelable {
    public static final Parcelable.Creator<PaymentParams> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    private static SoftReference<Pattern> f39653f;

    /* renamed from: a, reason: collision with root package name */
    private Connect.ProviderMode f39654a;

    /* renamed from: b, reason: collision with root package name */
    protected Map<String, String> f39655b;

    /* renamed from: c, reason: collision with root package name */
    private String f39656c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39657d;

    /* renamed from: e, reason: collision with root package name */
    private String f39658e;

    public class a implements Parcelable.Creator<PaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaymentParams createFromParcel(Parcel parcel) {
            return new PaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaymentParams[] newArray(int i10) {
            return new PaymentParams[i10];
        }
    }

    public PaymentParams(String str, String str2) throws PaymentException {
        this.f39654a = Connect.ProviderMode.LIVE;
        if (TextUtils.isEmpty(str)) {
            throw new PaymentException(PaymentError.getPaymentParamsCheckoutIdInvalidError());
        }
        this.f39656c = str;
        this.f39657d = str2;
        this.f39655b = new HashMap();
    }

    private void a(Map<String, String> map, Map<String, String> map2) {
        a("customParameters[SHOPPER_MSDKIntegrationType]", map.containsKey("customParameters[SHOPPER_MSDKIntegrationType]") ? null : "Custom", map2);
        map2.put("customParameters[SHOPPER_OS]", d());
        map2.put("customParameters[SHOPPER_device]", b());
        map2.put("customParameters[SHOPPER_MSDKVersion]", c());
        for (String str : map.keySet()) {
            a(str, map.get(str), map2);
        }
    }

    private static String b() {
        return Build.MANUFACTURER + " " + Build.BRAND + " " + Build.MODEL;
    }

    private static String c() {
        return BuildConfig.VERSION_NAME;
    }

    private static String d() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public boolean addParam(String str, String str2) {
        if (!a().matcher(str).matches() || str2.length() > 2048) {
            return false;
        }
        this.f39655b.put(str, str2);
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PaymentParams paymentParams = (PaymentParams) obj;
            if (this.f39655b.equals(paymentParams.f39655b) && this.f39656c.equals(paymentParams.f39656c) && Objects.equals(this.f39657d, paymentParams.f39657d) && Objects.equals(this.f39658e, paymentParams.f39658e) && Objects.equals(this.f39654a, paymentParams.f39654a)) {
                return true;
            }
        }
        return false;
    }

    public String getCheckoutId() {
        return this.f39656c;
    }

    public Parcelable.Creator<?> getCreator() {
        return CREATOR;
    }

    public Map<String, String> getParamsForRequest() {
        HashMap hashMap = new HashMap();
        String str = this.f39657d;
        if (str != null) {
            hashMap.put(PaymentDetailsUiComponentContainer.ARG_PAYMENT_BRAND, str);
        }
        hashMap.put("source", "MSDK");
        a("shopperResultUrl", this.f39658e, hashMap);
        a(this.f39655b, hashMap);
        return hashMap;
    }

    public String getPaymentBrand() {
        return this.f39657d;
    }

    public Connect.ProviderMode getProviderMode() {
        return this.f39654a;
    }

    public String getShopperResultUrl() {
        return this.f39658e;
    }

    public int hashCode() {
        return Objects.hash(this.f39655b, this.f39656c, this.f39657d, this.f39658e, this.f39654a);
    }

    public void mask() {
    }

    public void removeParam(String str) {
        this.f39655b.remove(str);
    }

    public void setCheckoutId(String str) {
        this.f39656c = str;
    }

    public void setProviderMode(Connect.ProviderMode providerMode) {
        this.f39654a = providerMode;
    }

    public void setShopperResultUrl(String str) {
        this.f39658e = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39656c);
        parcel.writeString(this.f39657d);
        parcel.writeString(this.f39658e);
        parcel.writeString(this.f39654a.name());
        parcel.writeInt(this.f39655b.size());
        if (this.f39655b.isEmpty()) {
            return;
        }
        for (String str : this.f39655b.keySet()) {
            parcel.writeString(str);
            parcel.writeString(this.f39655b.get(str));
        }
    }

    public PaymentParams(Parcel parcel) {
        this.f39654a = Connect.ProviderMode.LIVE;
        this.f39656c = parcel.readString();
        this.f39657d = parcel.readString();
        this.f39658e = parcel.readString();
        this.f39654a = Connect.ProviderMode.valueOf(parcel.readString());
        int readInt = parcel.readInt();
        this.f39655b = new HashMap();
        if (readInt > 0) {
            this.f39655b = new HashMap(readInt);
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f39655b.put(parcel.readString(), parcel.readString());
            }
        }
    }

    public void a(String str, String str2, Map<String, String> map) {
        if (str2 == null) {
            return;
        }
        map.put(str, str2);
    }

    private static Pattern a() {
        SoftReference<Pattern> softReference = f39653f;
        if (softReference == null || softReference.get() == null) {
            f39653f = new SoftReference<>(Pattern.compile("^[a-zA-Z0-9\\._\\]\\[]{2,64}$"));
        }
        return f39653f.get();
    }
}
