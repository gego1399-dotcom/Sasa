package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class CheckoutData implements Parcelable {
    public static final Parcelable.Creator<CheckoutData> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final ShippingAddress f39597a;

    /* renamed from: b, reason: collision with root package name */
    private final BillingAddress f39598b;

    /* renamed from: c, reason: collision with root package name */
    private final Cart f39599c;

    /* renamed from: d, reason: collision with root package name */
    private final String f39600d;

    /* renamed from: e, reason: collision with root package name */
    private final String f39601e;

    /* renamed from: f, reason: collision with root package name */
    private final String f39602f;

    /* renamed from: g, reason: collision with root package name */
    private final String f39603g;

    /* renamed from: h, reason: collision with root package name */
    private final Merchant f39604h;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private ShippingAddress f39605a;

        /* renamed from: b, reason: collision with root package name */
        private BillingAddress f39606b;

        /* renamed from: c, reason: collision with root package name */
        private Cart f39607c;

        /* renamed from: d, reason: collision with root package name */
        private String f39608d;

        /* renamed from: e, reason: collision with root package name */
        private String f39609e;

        /* renamed from: f, reason: collision with root package name */
        private String f39610f;

        /* renamed from: g, reason: collision with root package name */
        private String f39611g;

        /* renamed from: h, reason: collision with root package name */
        private Merchant f39612h;

        public CheckoutData build() {
            return new CheckoutData(this);
        }

        public Builder setAmount(String str) {
            this.f39608d = str;
            return this;
        }

        public Builder setBilling(BillingAddress billingAddress) {
            this.f39606b = billingAddress;
            return this;
        }

        public Builder setCart(Cart cart) {
            this.f39607c = cart;
            return this;
        }

        public Builder setCurrency(String str) {
            this.f39609e = str;
            return this;
        }

        public Builder setMerchant(Merchant merchant) {
            this.f39612h = merchant;
            return this;
        }

        public Builder setMerchantTransactionId(String str) {
            this.f39611g = str;
            return this;
        }

        public Builder setShipping(ShippingAddress shippingAddress) {
            this.f39605a = shippingAddress;
            return this;
        }

        public Builder setTaxAmount(String str) {
            this.f39610f = str;
            return this;
        }
    }

    public class a implements Parcelable.Creator<CheckoutData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutData createFromParcel(Parcel parcel) {
            return new CheckoutData(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutData[] newArray(int i10) {
            return new CheckoutData[i10];
        }
    }

    public /* synthetic */ CheckoutData(Parcel parcel, a aVar) {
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
            CheckoutData checkoutData = (CheckoutData) obj;
            if (Objects.equals(this.f39597a, checkoutData.f39597a) && Objects.equals(this.f39598b, checkoutData.f39598b) && Objects.equals(this.f39599c, checkoutData.f39599c) && Objects.equals(this.f39600d, checkoutData.f39600d) && Objects.equals(this.f39601e, checkoutData.f39601e) && Objects.equals(this.f39602f, checkoutData.f39602f) && Objects.equals(this.f39603g, checkoutData.f39603g) && Objects.equals(this.f39604h, checkoutData.f39604h)) {
                return true;
            }
        }
        return false;
    }

    public String getAmount() {
        return this.f39600d;
    }

    public BillingAddress getBilling() {
        return this.f39598b;
    }

    public Cart getCart() {
        return this.f39599c;
    }

    public String getCurrency() {
        return this.f39601e;
    }

    public Merchant getMerchant() {
        return this.f39604h;
    }

    public String getMerchantTransactionId() {
        return this.f39603g;
    }

    public ShippingAddress getShipping() {
        return this.f39597a;
    }

    public String getTaxAmount() {
        return this.f39602f;
    }

    public int hashCode() {
        return Objects.hash(this.f39597a, this.f39598b, this.f39599c, this.f39600d, this.f39601e, this.f39602f, this.f39603g, this.f39604h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39600d);
        parcel.writeString(this.f39601e);
        parcel.writeString(this.f39602f);
        parcel.writeString(this.f39603g);
        parcel.writeParcelable(this.f39597a, i10);
        parcel.writeParcelable(this.f39598b, i10);
        parcel.writeParcelable(this.f39599c, i10);
        parcel.writeParcelable(this.f39604h, i10);
    }

    public CheckoutData(Builder builder) {
        this.f39597a = builder.f39605a;
        this.f39598b = builder.f39606b;
        this.f39599c = builder.f39607c;
        this.f39600d = builder.f39608d;
        this.f39601e = builder.f39609e;
        this.f39602f = builder.f39610f;
        this.f39603g = builder.f39611g;
        this.f39604h = builder.f39612h;
    }

    private CheckoutData(Parcel parcel) {
        this.f39600d = parcel.readString();
        this.f39601e = parcel.readString();
        this.f39602f = parcel.readString();
        this.f39603g = parcel.readString();
        this.f39597a = (ShippingAddress) parcel.readParcelable(ShippingAddress.class.getClassLoader());
        this.f39598b = (BillingAddress) parcel.readParcelable(BillingAddress.class.getClassLoader());
        this.f39599c = (Cart) parcel.readParcelable(Cart.class.getClassLoader());
        this.f39604h = (Merchant) parcel.readParcelable(Merchant.class.getClassLoader());
    }
}
