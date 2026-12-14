package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CheckoutBrandDetectionType implements Parcelable {
    REGEX,
    BINLIST;

    public static final Parcelable.Creator<CheckoutBrandDetectionType> CREATOR = new Parcelable.Creator<CheckoutBrandDetectionType>() { // from class: com.oppwa.mobile.connect.checkout.meta.CheckoutBrandDetectionType.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutBrandDetectionType createFromParcel(Parcel parcel) {
            return CheckoutBrandDetectionType.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutBrandDetectionType[] newArray(int i10) {
            return new CheckoutBrandDetectionType[i10];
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
