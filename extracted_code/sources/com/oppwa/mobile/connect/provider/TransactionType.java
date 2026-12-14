package com.oppwa.mobile.connect.provider;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum TransactionType implements Parcelable {
    SYNC,
    ASYNC;

    public static final Parcelable.Creator<TransactionType> CREATOR = new Parcelable.Creator<TransactionType>() { // from class: com.oppwa.mobile.connect.provider.TransactionType.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransactionType createFromParcel(Parcel parcel) {
            return TransactionType.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransactionType[] newArray(int i10) {
            return new TransactionType[i10];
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
