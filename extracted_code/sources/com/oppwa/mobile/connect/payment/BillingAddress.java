package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class BillingAddress implements Parcelable {
    public static final Parcelable.Creator<BillingAddress> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39536a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39537b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39538c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39539d;

    /* renamed from: e, reason: collision with root package name */
    private final String f39540e;

    /* renamed from: f, reason: collision with root package name */
    private final String f39541f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f39542g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f39543h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f39544i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f39545j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f39546k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f39547l;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f39548a;

        /* renamed from: b, reason: collision with root package name */
        private String f39549b;

        /* renamed from: c, reason: collision with root package name */
        private String f39550c;

        /* renamed from: d, reason: collision with root package name */
        private String f39551d;

        /* renamed from: e, reason: collision with root package name */
        private String f39552e;

        /* renamed from: f, reason: collision with root package name */
        private String f39553f;

        /* renamed from: g, reason: collision with root package name */
        private Boolean f39554g;

        /* renamed from: h, reason: collision with root package name */
        private Boolean f39555h;

        /* renamed from: i, reason: collision with root package name */
        private Boolean f39556i;

        /* renamed from: j, reason: collision with root package name */
        private Boolean f39557j;

        /* renamed from: k, reason: collision with root package name */
        private Boolean f39558k;

        /* renamed from: l, reason: collision with root package name */
        private Boolean f39559l;

        public BillingAddress build() {
            return new BillingAddress(this, (a) null);
        }

        public Builder setCity(String str) {
            this.f39550c = str;
            return this;
        }

        public Builder setCityRequired(Boolean bool) {
            this.f39556i = bool;
            return this;
        }

        public Builder setCountry(String str) {
            this.f39548a = str;
            return this;
        }

        public Builder setCountryRequired(Boolean bool) {
            this.f39554g = bool;
            return this;
        }

        public Builder setPostCode(String str) {
            this.f39551d = str;
            return this;
        }

        public Builder setPostCodeRequired(Boolean bool) {
            this.f39557j = bool;
            return this;
        }

        public Builder setState(String str) {
            this.f39549b = str;
            return this;
        }

        public Builder setStateRequired(Boolean bool) {
            this.f39555h = bool;
            return this;
        }

        public Builder setStreet1(String str) {
            this.f39552e = str;
            return this;
        }

        public Builder setStreet1Required(Boolean bool) {
            this.f39558k = bool;
            return this;
        }

        public Builder setStreet2(String str) {
            this.f39553f = str;
            return this;
        }

        public Builder setStreet2Required(Boolean bool) {
            this.f39559l = bool;
            return this;
        }
    }

    public class a implements Parcelable.Creator<BillingAddress> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BillingAddress createFromParcel(Parcel parcel) {
            return new BillingAddress(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BillingAddress[] newArray(int i10) {
            return new BillingAddress[i10];
        }
    }

    public /* synthetic */ BillingAddress(Parcel parcel, a aVar) {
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
            BillingAddress billingAddress = (BillingAddress) obj;
            if (this.f39542g == billingAddress.f39542g && this.f39543h == billingAddress.f39543h && this.f39544i == billingAddress.f39544i && this.f39545j == billingAddress.f39545j && this.f39546k == billingAddress.f39546k && this.f39547l == billingAddress.f39547l && Objects.equals(this.f39536a, billingAddress.f39536a) && Objects.equals(this.f39537b, billingAddress.f39537b) && Objects.equals(this.f39538c, billingAddress.f39538c) && Objects.equals(this.f39539d, billingAddress.f39539d) && Objects.equals(this.f39540e, billingAddress.f39540e) && Objects.equals(this.f39541f, billingAddress.f39541f)) {
                return true;
            }
        }
        return false;
    }

    public String getCity() {
        return this.f39538c;
    }

    public String getCountry() {
        return this.f39536a;
    }

    public String getPostCode() {
        return this.f39539d;
    }

    public String getState() {
        return this.f39537b;
    }

    public String getStreet1() {
        return this.f39540e;
    }

    public String getStreet2() {
        return this.f39541f;
    }

    public int hashCode() {
        return Objects.hash(this.f39536a, this.f39537b, this.f39538c, this.f39539d, this.f39540e, this.f39541f, Boolean.valueOf(this.f39542g), Boolean.valueOf(this.f39543h), Boolean.valueOf(this.f39544i), Boolean.valueOf(this.f39545j), Boolean.valueOf(this.f39546k), Boolean.valueOf(this.f39547l));
    }

    public boolean isCityRequired() {
        return this.f39544i;
    }

    public boolean isCountryRequired() {
        return this.f39542g;
    }

    public boolean isPostCodeRequired() {
        return this.f39545j;
    }

    public boolean isStateRequired() {
        return this.f39543h;
    }

    public boolean isStreet1Required() {
        return this.f39546k;
    }

    public boolean isStreet2Required() {
        return this.f39547l;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39536a);
        parcel.writeString(this.f39537b);
        parcel.writeString(this.f39538c);
        parcel.writeString(this.f39539d);
        parcel.writeString(this.f39540e);
        parcel.writeString(this.f39541f);
        parcel.writeByte(this.f39542g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39543h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39544i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39545j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39546k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39547l ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ BillingAddress(Builder builder, a aVar) {
        this(builder);
    }

    private BillingAddress(Builder builder) {
        this.f39536a = builder.f39548a;
        this.f39537b = builder.f39549b;
        this.f39538c = builder.f39550c;
        this.f39539d = builder.f39551d;
        this.f39540e = builder.f39552e;
        this.f39541f = builder.f39553f;
        this.f39542g = builder.f39554g == null || builder.f39554g.booleanValue();
        this.f39543h = builder.f39555h == null || builder.f39555h.booleanValue();
        this.f39544i = builder.f39556i == null || builder.f39556i.booleanValue();
        this.f39545j = builder.f39557j == null || builder.f39557j.booleanValue();
        this.f39546k = builder.f39558k == null || builder.f39558k.booleanValue();
        this.f39547l = builder.f39559l != null && builder.f39559l.booleanValue();
    }

    private BillingAddress(Parcel parcel) {
        this.f39536a = parcel.readString();
        this.f39537b = parcel.readString();
        this.f39538c = parcel.readString();
        this.f39539d = parcel.readString();
        this.f39540e = parcel.readString();
        this.f39541f = parcel.readString();
        this.f39542g = parcel.readByte() != 0;
        this.f39543h = parcel.readByte() != 0;
        this.f39544i = parcel.readByte() != 0;
        this.f39545j = parcel.readByte() != 0;
        this.f39546k = parcel.readByte() != 0;
        this.f39547l = parcel.readByte() != 0;
    }
}
