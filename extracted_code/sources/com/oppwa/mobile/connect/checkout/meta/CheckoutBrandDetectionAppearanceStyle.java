package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CheckoutBrandDetectionAppearanceStyle implements Parcelable {
    ACTIVE,
    INACTIVE,
    NONE;

    public static final Parcelable.Creator<CheckoutBrandDetectionAppearanceStyle> CREATOR = new Parcelable.Creator<CheckoutBrandDetectionAppearanceStyle>() { // from class: com.oppwa.mobile.connect.checkout.meta.CheckoutBrandDetectionAppearanceStyle.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutBrandDetectionAppearanceStyle createFromParcel(Parcel parcel) {
            return CheckoutBrandDetectionAppearanceStyle.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutBrandDetectionAppearanceStyle[] newArray(int i10) {
            return new CheckoutBrandDetectionAppearanceStyle[i10];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(ordinal());
    }
}
