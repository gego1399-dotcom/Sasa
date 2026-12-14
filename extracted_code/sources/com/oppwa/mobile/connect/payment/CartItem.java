package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class CartItem implements Parcelable {
    public static final Parcelable.Creator<CartItem> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39583a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39584b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39585c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39586d;

    /* renamed from: e, reason: collision with root package name */
    private final String f39587e;

    /* renamed from: f, reason: collision with root package name */
    private final String f39588f;

    /* renamed from: g, reason: collision with root package name */
    private final String f39589g;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f39590a;

        /* renamed from: b, reason: collision with root package name */
        private String f39591b;

        /* renamed from: c, reason: collision with root package name */
        private String f39592c;

        /* renamed from: d, reason: collision with root package name */
        private String f39593d;

        /* renamed from: e, reason: collision with root package name */
        private String f39594e;

        /* renamed from: f, reason: collision with root package name */
        private String f39595f;

        /* renamed from: g, reason: collision with root package name */
        private String f39596g;

        public CartItem build() {
            return new CartItem(this);
        }

        public Builder setImageUrl(String str) {
            this.f39595f = str;
            return this;
        }

        public Builder setName(String str) {
            this.f39590a = str;
            return this;
        }

        public Builder setPrice(String str) {
            this.f39592c = str;
            return this;
        }

        public Builder setProductUrl(String str) {
            this.f39594e = str;
            return this;
        }

        public Builder setQuantity(String str) {
            this.f39591b = str;
            return this;
        }

        public Builder setSku(String str) {
            this.f39593d = str;
            return this;
        }

        public Builder setTotalDiscountAmount(String str) {
            this.f39596g = str;
            return this;
        }
    }

    public class a implements Parcelable.Creator<CartItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CartItem createFromParcel(Parcel parcel) {
            return new CartItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CartItem[] newArray(int i10) {
            return new CartItem[i10];
        }
    }

    public CartItem(Builder builder) {
        this.f39583a = builder.f39590a;
        this.f39584b = builder.f39591b;
        this.f39585c = builder.f39592c;
        this.f39586d = builder.f39593d;
        this.f39587e = builder.f39594e;
        this.f39588f = builder.f39595f;
        this.f39589g = builder.f39596g;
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
            CartItem cartItem = (CartItem) obj;
            if (Objects.equals(this.f39583a, cartItem.f39583a) && Objects.equals(this.f39584b, cartItem.f39584b) && Objects.equals(this.f39585c, cartItem.f39585c) && Objects.equals(this.f39586d, cartItem.f39586d) && Objects.equals(this.f39587e, cartItem.f39587e) && Objects.equals(this.f39588f, cartItem.f39588f) && Objects.equals(this.f39589g, cartItem.f39589g)) {
                return true;
            }
        }
        return false;
    }

    public String getImageUrl() {
        return this.f39588f;
    }

    public String getName() {
        return this.f39583a;
    }

    public String getPrice() {
        return this.f39585c;
    }

    public String getProductUrl() {
        return this.f39587e;
    }

    public String getQuantity() {
        return this.f39584b;
    }

    public String getSku() {
        return this.f39586d;
    }

    public String getTotalDiscountAmount() {
        return this.f39589g;
    }

    public int hashCode() {
        return Objects.hash(this.f39583a, this.f39584b, this.f39585c, this.f39586d, this.f39587e, this.f39588f, this.f39589g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39583a);
        parcel.writeString(this.f39584b);
        parcel.writeString(this.f39585c);
        parcel.writeString(this.f39586d);
        parcel.writeString(this.f39587e);
        parcel.writeString(this.f39588f);
        parcel.writeString(this.f39589g);
    }

    public CartItem(Parcel parcel) {
        this.f39583a = parcel.readString();
        this.f39584b = parcel.readString();
        this.f39585c = parcel.readString();
        this.f39586d = parcel.readString();
        this.f39587e = parcel.readString();
        this.f39588f = parcel.readString();
        this.f39589g = parcel.readString();
    }
}
