package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CheckoutStorePaymentDetailsMode implements Parcelable {
    ALWAYS,
    PROMPT,
    NEVER;

    public static final Parcelable.Creator<CheckoutStorePaymentDetailsMode> CREATOR = new Parcelable.Creator<CheckoutStorePaymentDetailsMode>() { // from class: com.oppwa.mobile.connect.checkout.meta.CheckoutStorePaymentDetailsMode.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutStorePaymentDetailsMode createFromParcel(Parcel parcel) {
            return CheckoutStorePaymentDetailsMode.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutStorePaymentDetailsMode[] newArray(int i10) {
            return new CheckoutStorePaymentDetailsMode[i10];
        }
    };

    public static CheckoutStorePaymentDetailsMode getByName(String str) {
        for (CheckoutStorePaymentDetailsMode checkoutStorePaymentDetailsMode : values()) {
            if (checkoutStorePaymentDetailsMode.name().equals(str)) {
                return checkoutStorePaymentDetailsMode;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(ordinal());
    }
}
