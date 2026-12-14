package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.meta.CheckoutMsdkUi;
import com.oppwa.mobile.connect.payment.processor.affirm.AffirmConfig;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CheckoutInfo implements Parcelable {
    public static final Parcelable.Creator<CheckoutInfo> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final double f39613a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39614b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39615c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f39616d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f39617e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f39618f;

    /* renamed from: g, reason: collision with root package name */
    private final Token[] f39619g;

    /* renamed from: h, reason: collision with root package name */
    private final String[] f39620h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f39621i;

    /* renamed from: j, reason: collision with root package name */
    private final CheckoutMsdkUi f39622j;

    /* renamed from: k, reason: collision with root package name */
    private final String f39623k;

    /* renamed from: l, reason: collision with root package name */
    private String f39624l;
    private String m;
    private final AffirmConfig n;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f39625a;

        /* renamed from: b, reason: collision with root package name */
        private String f39626b;

        /* renamed from: c, reason: collision with root package name */
        private double f39627c;

        /* renamed from: d, reason: collision with root package name */
        private String f39628d;

        /* renamed from: e, reason: collision with root package name */
        private String f39629e;

        /* renamed from: f, reason: collision with root package name */
        private String[] f39630f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f39631g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f39632h;

        /* renamed from: i, reason: collision with root package name */
        private Token[] f39633i;

        /* renamed from: j, reason: collision with root package name */
        private String[] f39634j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f39635k;

        /* renamed from: l, reason: collision with root package name */
        private CheckoutMsdkUi f39636l;
        private String m;
        private AffirmConfig n;

        public CheckoutInfo build() {
            return new CheckoutInfo(this, (a) null);
        }

        public void setAffirmConfig(AffirmConfig affirmConfig) {
            this.n = affirmConfig;
        }

        public Builder setAmount(double d7) {
            this.f39627c = d7;
            return this;
        }

        public Builder setBrands(String[] strArr) {
            this.f39630f = strArr;
            return this;
        }

        public Builder setBrandsActivated(boolean z5) {
            this.f39632h = z5;
            return this;
        }

        public Builder setCollectRedShieldDeviceId(boolean z5) {
            this.f39635k = z5;
            return this;
        }

        public Builder setCountryCode(String str) {
            this.f39629e = str;
            return this;
        }

        public Builder setCurrencyCode(String str) {
            this.f39628d = str;
            return this;
        }

        public Builder setEndpoint(String str) {
            this.f39625a = str;
            return this;
        }

        public Builder setKlarnaMerchantIds(String[] strArr) {
            this.f39634j = strArr;
            return this;
        }

        public Builder setLogLevel(String str) {
            this.m = str;
            return this;
        }

        public Builder setMsdkUi(CheckoutMsdkUi checkoutMsdkUi) {
            this.f39636l = checkoutMsdkUi;
            return this;
        }

        public Builder setResourcePath(String str) {
            this.f39626b = str;
            return this;
        }

        public Builder setShopBrandsOverridden(boolean z5) {
            this.f39631g = z5;
            return this;
        }

        public Builder setTokens(Token[] tokenArr) {
            this.f39633i = tokenArr;
            return this;
        }
    }

    public class a implements Parcelable.Creator<CheckoutInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutInfo createFromParcel(Parcel parcel) {
            return new CheckoutInfo(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutInfo[] newArray(int i10) {
            return new CheckoutInfo[i10];
        }
    }

    public /* synthetic */ CheckoutInfo(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Deprecated
    public static CheckoutInfo createCheckoutInfoFromJSON(JSONObject jSONObject) throws JSONException {
        try {
            return new CheckoutInfoResponseParser().parse(jSONObject.toString());
        } catch (Exception e10) {
            Logger.error(e10);
            throw new JSONException(e10.getMessage());
        }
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
            CheckoutInfo checkoutInfo = (CheckoutInfo) obj;
            if (Double.compare(checkoutInfo.f39613a, this.f39613a) == 0 && this.f39617e == checkoutInfo.f39617e && this.f39618f == checkoutInfo.f39618f && this.f39621i == checkoutInfo.f39621i && Objects.equals(this.f39614b, checkoutInfo.f39614b) && Objects.equals(this.f39615c, checkoutInfo.f39615c) && Arrays.equals(this.f39616d, checkoutInfo.f39616d) && Arrays.equals(this.f39619g, checkoutInfo.f39619g) && Arrays.equals(this.f39620h, checkoutInfo.f39620h) && this.f39622j == checkoutInfo.f39622j && Objects.equals(this.f39623k, checkoutInfo.f39623k) && Objects.equals(this.f39624l, checkoutInfo.f39624l) && Objects.equals(this.m, checkoutInfo.m) && Objects.equals(this.n, checkoutInfo.n)) {
                return true;
            }
        }
        return false;
    }

    public AffirmConfig getAffirmConfig() {
        return this.n;
    }

    public double getAmount() {
        return this.f39613a;
    }

    public String[] getBrands() {
        return this.f39616d;
    }

    public String getCountryCode() {
        return this.f39615c;
    }

    public String getCurrencyCode() {
        return this.f39614b;
    }

    public String getEndpoint() {
        return this.f39624l;
    }

    public String[] getKlarnaMerchantIds() {
        return this.f39620h;
    }

    public String getLogLevel() {
        return this.f39623k;
    }

    public CheckoutMsdkUi getMsdkUi() {
        return this.f39622j;
    }

    public String getResourcePath() {
        return this.m;
    }

    public Token[] getTokens() {
        return com.oppwa.mobile.connect.payment.a.a(this.f39619g);
    }

    public int hashCode() {
        return (((((Objects.hash(Double.valueOf(this.f39613a), this.f39614b, this.f39615c, Boolean.valueOf(this.f39617e), Boolean.valueOf(this.f39618f), Boolean.valueOf(this.f39621i), this.f39622j, this.f39623k, this.f39624l, this.m, this.n) * 31) + Arrays.hashCode(this.f39616d)) * 31) + Arrays.hashCode(this.f39619g)) * 31) + Arrays.hashCode(this.f39620h);
    }

    public boolean isBrandsActivated() {
        return this.f39618f;
    }

    public boolean isCollectRedShieldDeviceId() {
        return this.f39621i;
    }

    public boolean isShopBrandsOverridden() {
        return this.f39617e;
    }

    public void setEndpoint(String str) {
        this.f39624l = str;
    }

    public void setResourcePath(String str) {
        this.m = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39624l);
        parcel.writeString(this.m);
        parcel.writeParcelable(this.f39622j, 0);
        parcel.writeDouble(this.f39613a);
        parcel.writeString(this.f39614b);
        parcel.writeString(this.f39615c);
        parcel.writeByte(this.f39617e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39618f ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f39616d);
        parcel.writeTypedArray(this.f39619g, i10);
        parcel.writeStringArray(this.f39620h);
        parcel.writeByte(this.f39621i ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f39623k);
        parcel.writeParcelable(this.n, 0);
    }

    public /* synthetic */ CheckoutInfo(Builder builder, a aVar) {
        this(builder);
    }

    private CheckoutInfo(Builder builder) {
        this.f39624l = builder.f39625a;
        this.m = builder.f39626b;
        this.f39622j = builder.f39636l;
        this.f39613a = builder.f39627c;
        this.f39614b = builder.f39628d;
        this.f39615c = builder.f39629e;
        this.f39617e = builder.f39631g;
        this.f39618f = builder.f39632h;
        this.f39616d = builder.f39630f;
        this.f39619g = builder.f39633i;
        this.f39620h = builder.f39634j;
        this.f39621i = builder.f39635k;
        this.f39623k = builder.m;
        this.n = builder.n;
    }

    private CheckoutInfo(Parcel parcel) {
        this.f39624l = parcel.readString();
        this.m = parcel.readString();
        this.f39622j = (CheckoutMsdkUi) parcel.readParcelable(CheckoutMsdkUi.class.getClassLoader());
        this.f39613a = parcel.readDouble();
        this.f39614b = parcel.readString();
        this.f39615c = parcel.readString();
        this.f39617e = parcel.readByte() != 0;
        this.f39618f = parcel.readByte() != 0;
        this.f39616d = parcel.createStringArray();
        this.f39619g = (Token[]) parcel.createTypedArray(Token.CREATOR);
        this.f39620h = parcel.createStringArray();
        this.f39621i = parcel.readByte() != 0;
        this.f39623k = parcel.readString();
        this.n = (AffirmConfig) parcel.readParcelable(AffirmConfig.class.getClassLoader());
    }
}
