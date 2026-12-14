package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CVVMode implements Parcelable {
    NONE,
    REQUIRED,
    OPTIONAL;

    public static final Parcelable.Creator<CVVMode> CREATOR = new Parcelable.Creator<CVVMode>() { // from class: com.oppwa.mobile.connect.payment.CVVMode.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CVVMode createFromParcel(Parcel parcel) {
            return CVVMode.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CVVMode[] newArray(int i10) {
            return new CVVMode[i10];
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
