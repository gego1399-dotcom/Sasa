package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CheckoutMsdkUi implements Parcelable {
    NATIVE,
    HYBRID;

    public static final Parcelable.Creator<CheckoutMsdkUi> CREATOR = new Parcelable.Creator<CheckoutMsdkUi>() { // from class: com.oppwa.mobile.connect.checkout.meta.CheckoutMsdkUi.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutMsdkUi createFromParcel(Parcel parcel) {
            return CheckoutMsdkUi.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutMsdkUi[] newArray(int i10) {
            return new CheckoutMsdkUi[i10];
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
