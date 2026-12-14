package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CheckoutSkipCVVMode implements Parcelable {
    NEVER,
    ALWAYS,
    FOR_STORED_CARDS;

    public static final Parcelable.Creator<CheckoutSkipCVVMode> CREATOR = new Parcelable.Creator<CheckoutSkipCVVMode>() { // from class: com.oppwa.mobile.connect.checkout.meta.CheckoutSkipCVVMode.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutSkipCVVMode createFromParcel(Parcel parcel) {
            return CheckoutSkipCVVMode.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutSkipCVVMode[] newArray(int i10) {
            return new CheckoutSkipCVVMode[i10];
        }
    };

    public static CheckoutSkipCVVMode getByName(String str) {
        for (CheckoutSkipCVVMode checkoutSkipCVVMode : values()) {
            if (checkoutSkipCVVMode.name().equalsIgnoreCase(str)) {
                return checkoutSkipCVVMode;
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
