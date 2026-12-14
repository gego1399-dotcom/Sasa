package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class Customer implements Parcelable {
    public static final Parcelable.Creator<Customer> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39637a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39638b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39639c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39640d;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f39641a;

        /* renamed from: b, reason: collision with root package name */
        private String f39642b;

        /* renamed from: c, reason: collision with root package name */
        private String f39643c;

        /* renamed from: d, reason: collision with root package name */
        private String f39644d;

        public Customer build() {
            return new Customer(this.f39641a, this.f39642b, this.f39643c, this.f39644d, null);
        }

        public Builder setEmail(String str) {
            this.f39644d = str;
            return this;
        }

        public Builder setGivenName(String str) {
            this.f39641a = str;
            return this;
        }

        public Builder setPhone(String str) {
            this.f39643c = str;
            return this;
        }

        public Builder setSurname(String str) {
            this.f39642b = str;
            return this;
        }
    }

    public class a implements Parcelable.Creator<Customer> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Customer createFromParcel(Parcel parcel) {
            return new Customer(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Customer[] newArray(int i10) {
            return new Customer[i10];
        }
    }

    public /* synthetic */ Customer(String str, String str2, String str3, String str4, a aVar) {
        this(str, str2, str3, str4);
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
            Customer customer = (Customer) obj;
            if (Objects.equals(this.f39637a, customer.f39637a) && Objects.equals(this.f39638b, customer.f39638b) && Objects.equals(this.f39639c, customer.f39639c) && Objects.equals(this.f39640d, customer.f39640d)) {
                return true;
            }
        }
        return false;
    }

    public String getEmail() {
        return this.f39640d;
    }

    public String getGivenName() {
        return this.f39637a;
    }

    public String getPhone() {
        return this.f39639c;
    }

    public String getSurname() {
        return this.f39638b;
    }

    public int hashCode() {
        return Objects.hash(this.f39637a, this.f39638b, this.f39639c, this.f39640d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39637a);
        parcel.writeString(this.f39638b);
        parcel.writeString(this.f39639c);
        parcel.writeString(this.f39640d);
    }

    private Customer(String str, String str2, String str3, String str4) {
        this.f39637a = str;
        this.f39638b = str2;
        this.f39639c = str3;
        this.f39640d = str4;
    }

    public Customer(Parcel parcel) {
        this.f39637a = parcel.readString();
        this.f39638b = parcel.readString();
        this.f39639c = parcel.readString();
        this.f39640d = parcel.readString();
    }
}
