package com.oppwa.mobile.connect.provider.threeds.v2.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.nsoftware.ipworks3ds.sdk.customization.UiCustomization;
import com.oppwa.mobile.connect.utils.ParcelUtils;
import h1.AbstractC3533l;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class ThreeDSConfig implements Parcelable {
    public static final Parcelable.Creator<ThreeDSConfig> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final EnumSet<ChallengeUiType> f39914a;

    /* renamed from: b, reason: collision with root package name */
    private final int f39915b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, String> f39916c;

    /* renamed from: d, reason: collision with root package name */
    private final UiCustomization f39917d;

    /* renamed from: e, reason: collision with root package name */
    private final String f39918e;

    /* renamed from: f, reason: collision with root package name */
    private final String[] f39919f;

    /* renamed from: g, reason: collision with root package name */
    private final String f39920g;

    /* renamed from: h, reason: collision with root package name */
    private final String[] f39921h;

    /* renamed from: i, reason: collision with root package name */
    private final String[] f39922i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f39923j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f39924k;

    public class a implements Parcelable.Creator<ThreeDSConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThreeDSConfig createFromParcel(Parcel parcel) {
            return new ThreeDSConfig(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThreeDSConfig[] newArray(int i10) {
            return new ThreeDSConfig[i10];
        }
    }

    public /* synthetic */ ThreeDSConfig(Parcel parcel, a aVar) {
        this(parcel);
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
            ThreeDSConfig threeDSConfig = (ThreeDSConfig) obj;
            if (Objects.equals(this.f39914a, threeDSConfig.f39914a) && this.f39915b == threeDSConfig.f39915b && Objects.equals(this.f39916c, threeDSConfig.f39916c) && Objects.equals(this.f39917d, threeDSConfig.f39917d) && Objects.equals(this.f39918e, threeDSConfig.f39918e) && Arrays.equals(this.f39919f, threeDSConfig.f39919f) && Objects.equals(this.f39920g, threeDSConfig.f39920g) && Arrays.equals(this.f39921h, threeDSConfig.f39921h) && Arrays.equals(this.f39922i, threeDSConfig.f39922i) && this.f39923j == threeDSConfig.f39923j && this.f39924k == threeDSConfig.f39924k) {
                return true;
            }
        }
        return false;
    }

    public String getAppSignature() {
        return this.f39920g;
    }

    public EnumSet<ChallengeUiType> getChallengeUiTypes() {
        return this.f39914a;
    }

    public String getClientConfigParam(String str) {
        return this.f39916c.get(str);
    }

    public Map<String, String> getClientConfigParams() {
        return this.f39916c;
    }

    public String[] getDeviceParameterBlacklist() {
        return this.f39919f;
    }

    public String getLocale() {
        return this.f39918e;
    }

    public String[] getMaliciousApps() {
        return this.f39922i;
    }

    public int getSdkMaxTimeout() {
        return this.f39915b;
    }

    public String[] getTrustedAppStores() {
        return this.f39921h;
    }

    public UiCustomization getUiCustomization() {
        return this.f39917d;
    }

    public int hashCode() {
        return (((((((((Objects.hash(this.f39914a, Integer.valueOf(this.f39915b), this.f39916c, this.f39917d, this.f39918e, this.f39920g) * 31) + Arrays.hashCode(this.f39919f)) * 31) + Arrays.hashCode(this.f39921h)) * 31) + Arrays.hashCode(this.f39922i)) * 31) + (this.f39923j ? 1 : 0)) * 31) + (this.f39924k ? 1 : 0);
    }

    public boolean isBrowserDataRequired() {
        return this.f39924k;
    }

    public boolean isThreeDSRequestorAppUrlUsed() {
        return this.f39923j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ThreeDSConfig {\n\tchallengeUiTypes=");
        sb2.append(this.f39914a);
        sb2.append("\n\tsdkMaxTimeout=");
        sb2.append(this.f39915b);
        sb2.append("\n\tclientConfigParams=");
        sb2.append(this.f39916c);
        sb2.append("\n\tuiCustomization=");
        sb2.append(this.f39917d);
        sb2.append("\n\tlocale=");
        sb2.append(this.f39918e);
        sb2.append("\n\tdeviceParameterBlacklist=");
        sb2.append(Arrays.toString(this.f39919f));
        sb2.append("\n\tappSignature=");
        sb2.append(this.f39920g);
        sb2.append("\n\ttrustedAppStores=");
        sb2.append(Arrays.toString(this.f39921h));
        sb2.append("\n\tmaliciousApps=");
        sb2.append(Arrays.toString(this.f39922i));
        sb2.append("\n\tisThreeDSRequestorAppUrlUsed=");
        sb2.append(this.f39923j);
        sb2.append("\n\tisBrowserDataRequired=");
        return AbstractC3533l.l(sb2, this.f39924k, "\n}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f39914a.size());
        Iterator<E> it = this.f39914a.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((ChallengeUiType) it.next(), 0);
        }
        parcel.writeInt(this.f39915b);
        ParcelUtils.writeStringMap(parcel, this.f39916c);
        parcel.writeParcelable(this.f39917d, i10);
        parcel.writeString(this.f39918e);
        parcel.writeStringArray(this.f39919f);
        parcel.writeString(this.f39920g);
        parcel.writeStringArray(this.f39921h);
        parcel.writeStringArray(this.f39922i);
        parcel.writeByte(this.f39923j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39924k ? (byte) 1 : (byte) 0);
    }

    public ThreeDSConfig(Builder builder) {
        this.f39914a = builder.f39925a;
        this.f39915b = builder.f39926b;
        this.f39916c = builder.f39927c;
        this.f39917d = builder.f39928d;
        this.f39918e = builder.f39929e;
        this.f39919f = builder.f39930f;
        this.f39920g = builder.f39931g;
        this.f39921h = builder.f39932h;
        this.f39922i = builder.f39933i;
        this.f39923j = builder.f39934j;
        this.f39924k = builder.f39935k;
    }

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private EnumSet<ChallengeUiType> f39925a;

        /* renamed from: b, reason: collision with root package name */
        private int f39926b;

        /* renamed from: c, reason: collision with root package name */
        private Map<String, String> f39927c;

        /* renamed from: d, reason: collision with root package name */
        private UiCustomization f39928d;

        /* renamed from: e, reason: collision with root package name */
        private String f39929e;

        /* renamed from: f, reason: collision with root package name */
        private String[] f39930f;

        /* renamed from: g, reason: collision with root package name */
        private String f39931g;

        /* renamed from: h, reason: collision with root package name */
        private String[] f39932h;

        /* renamed from: i, reason: collision with root package name */
        private String[] f39933i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f39934j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f39935k;

        public Builder() {
            this.f39925a = EnumSet.allOf(ChallengeUiType.class);
            this.f39926b = 5;
            this.f39927c = new HashMap();
        }

        public Builder addClientConfigParam(String str, String str2) {
            this.f39927c.put(str, str2);
            return this;
        }

        public ThreeDSConfig build() {
            return new ThreeDSConfig(this);
        }

        public Builder setAppSignature(String str) {
            this.f39931g = str;
            return this;
        }

        public Builder setBrowserDataRequired(boolean z5) {
            this.f39935k = z5;
            return this;
        }

        public Builder setChallengeUiTypes(EnumSet<ChallengeUiType> enumSet) {
            this.f39925a = enumSet;
            return this;
        }

        public Builder setDeviceParameterBlacklist(String[] strArr) {
            this.f39930f = strArr;
            return this;
        }

        public Builder setLocale(String str) {
            this.f39929e = str;
            return this;
        }

        public Builder setMaliciousApps(String[] strArr) {
            this.f39933i = strArr;
            return this;
        }

        public Builder setSdkMaxTimeout(int i10) {
            this.f39926b = i10;
            return this;
        }

        public Builder setThreeDSRequestorAppUrlUsed(boolean z5) {
            this.f39934j = z5;
            return this;
        }

        public Builder setTrustedAppStores(String[] strArr) {
            this.f39932h = strArr;
            return this;
        }

        public Builder setUiCustomization(UiCustomization uiCustomization) {
            this.f39928d = uiCustomization;
            return this;
        }

        public Builder(ThreeDSConfig threeDSConfig) {
            this.f39925a = EnumSet.allOf(ChallengeUiType.class);
            this.f39926b = 5;
            this.f39927c = new HashMap();
            if (threeDSConfig != null) {
                this.f39925a = threeDSConfig.f39914a;
                this.f39926b = threeDSConfig.f39915b;
                this.f39927c = threeDSConfig.f39916c;
                this.f39928d = threeDSConfig.f39917d;
                this.f39929e = threeDSConfig.f39918e;
                this.f39930f = threeDSConfig.f39919f;
                this.f39931g = threeDSConfig.f39920g;
                this.f39932h = threeDSConfig.f39921h;
                this.f39933i = threeDSConfig.f39922i;
                this.f39934j = threeDSConfig.f39923j;
                this.f39935k = threeDSConfig.f39924k;
            }
        }
    }

    private ThreeDSConfig(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f39914a = EnumSet.noneOf(ChallengeUiType.class);
        if (readInt > 0) {
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f39914a.add((ChallengeUiType) parcel.readParcelable(ChallengeUiType.class.getClassLoader()));
            }
        }
        this.f39915b = parcel.readInt();
        this.f39916c = ParcelUtils.readStringMap(parcel);
        this.f39917d = parcel.readParcelable(UiCustomization.class.getClassLoader());
        this.f39918e = parcel.readString();
        this.f39919f = parcel.createStringArray();
        this.f39920g = parcel.readString();
        this.f39921h = parcel.createStringArray();
        this.f39922i = parcel.createStringArray();
        this.f39923j = parcel.readByte() != 0;
        this.f39924k = parcel.readByte() != 0;
    }
}
