package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class ShippingAddress implements Parcelable {
    public static final Parcelable.Creator<ShippingAddress> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39659a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39660b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39661c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39662d;

    /* renamed from: e, reason: collision with root package name */
    private final String f39663e;

    /* renamed from: f, reason: collision with root package name */
    private final String f39664f;

    /* renamed from: g, reason: collision with root package name */
    private final Customer f39665g;

    /* renamed from: h, reason: collision with root package name */
    private final String f39666h;

    /* renamed from: i, reason: collision with root package name */
    private final String f39667i;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f39668a;

        /* renamed from: b, reason: collision with root package name */
        private String f39669b;

        /* renamed from: c, reason: collision with root package name */
        private String f39670c;

        /* renamed from: d, reason: collision with root package name */
        private String f39671d;

        /* renamed from: e, reason: collision with root package name */
        private String f39672e;

        /* renamed from: f, reason: collision with root package name */
        private String f39673f;

        /* renamed from: g, reason: collision with root package name */
        private Customer f39674g;

        /* renamed from: h, reason: collision with root package name */
        private String f39675h;

        /* renamed from: i, reason: collision with root package name */
        private String f39676i;

        public ShippingAddress build() {
            return new ShippingAddress(this);
        }

        public Builder setCity(String str) {
            this.f39670c = str;
            return this;
        }

        public Builder setCost(String str) {
            this.f39675h = str;
            return this;
        }

        public Builder setCountry(String str) {
            this.f39672e = str;
            return this;
        }

        public Builder setCustomer(Customer customer) {
            this.f39674g = customer;
            return this;
        }

        public Builder setPhone(String str) {
            this.f39676i = str;
            return this;
        }

        public Builder setPostcode(String str) {
            this.f39673f = str;
            return this;
        }

        public Builder setState(String str) {
            this.f39671d = str;
            return this;
        }

        public Builder setStreet1(String str) {
            this.f39668a = str;
            return this;
        }

        public Builder setStreet2(String str) {
            this.f39669b = str;
            return this;
        }
    }

    public class a implements Parcelable.Creator<ShippingAddress> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShippingAddress createFromParcel(Parcel parcel) {
            return new ShippingAddress(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShippingAddress[] newArray(int i10) {
            return new ShippingAddress[i10];
        }
    }

    public /* synthetic */ ShippingAddress(Parcel parcel, a aVar) {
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
            ShippingAddress shippingAddress = (ShippingAddress) obj;
            if (Objects.equals(this.f39659a, shippingAddress.f39659a) && Objects.equals(this.f39660b, shippingAddress.f39660b) && Objects.equals(this.f39661c, shippingAddress.f39661c) && Objects.equals(this.f39662d, shippingAddress.f39662d) && Objects.equals(this.f39663e, shippingAddress.f39663e) && Objects.equals(this.f39664f, shippingAddress.f39664f) && Objects.equals(this.f39665g, shippingAddress.f39665g) && Objects.equals(this.f39666h, shippingAddress.f39666h) && Objects.equals(this.f39667i, shippingAddress.f39667i)) {
                return true;
            }
        }
        return false;
    }

    public String getCity() {
        return this.f39661c;
    }

    public String getCost() {
        return this.f39666h;
    }

    public String getCountry() {
        return this.f39663e;
    }

    public Customer getCustomer() {
        return this.f39665g;
    }

    public String getPhone() {
        return this.f39667i;
    }

    public String getPostcode() {
        return this.f39664f;
    }

    public String getState() {
        return this.f39662d;
    }

    public String getStreet1() {
        return this.f39659a;
    }

    public String getStreet2() {
        return this.f39660b;
    }

    public int hashCode() {
        return Objects.hash(this.f39659a, this.f39660b, this.f39661c, this.f39662d, this.f39663e, this.f39664f, this.f39665g, this.f39666h, this.f39667i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39659a);
        parcel.writeString(this.f39660b);
        parcel.writeString(this.f39661c);
        parcel.writeString(this.f39662d);
        parcel.writeString(this.f39663e);
        parcel.writeString(this.f39664f);
        parcel.writeString(this.f39666h);
        parcel.writeString(this.f39667i);
        parcel.writeParcelable(this.f39665g, i10);
    }

    public ShippingAddress(Builder builder) {
        this.f39659a = builder.f39668a;
        this.f39660b = builder.f39669b;
        this.f39661c = builder.f39670c;
        this.f39662d = builder.f39671d;
        this.f39663e = builder.f39672e;
        this.f39664f = builder.f39673f;
        this.f39665g = builder.f39674g;
        this.f39666h = builder.f39675h;
        this.f39667i = builder.f39676i;
    }

    private ShippingAddress(Parcel parcel) {
        this.f39659a = parcel.readString();
        this.f39660b = parcel.readString();
        this.f39661c = parcel.readString();
        this.f39662d = parcel.readString();
        this.f39663e = parcel.readString();
        this.f39664f = parcel.readString();
        this.f39666h = parcel.readString();
        this.f39667i = parcel.readString();
        this.f39665g = (Customer) parcel.readParcelable(Customer.class.getClassLoader());
    }
}
