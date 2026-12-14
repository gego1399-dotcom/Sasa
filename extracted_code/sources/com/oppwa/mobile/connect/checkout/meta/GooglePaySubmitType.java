package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum GooglePaySubmitType implements Parcelable {
    BILLING,
    CUSTOMER;

    public static final Parcelable.Creator<GooglePaySubmitType> CREATOR = new Parcelable.Creator<GooglePaySubmitType>() { // from class: com.oppwa.mobile.connect.checkout.meta.GooglePaySubmitType.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GooglePaySubmitType createFromParcel(Parcel parcel) {
            return GooglePaySubmitType.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GooglePaySubmitType[] newArray(int i10) {
            return new GooglePaySubmitType[i10];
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
