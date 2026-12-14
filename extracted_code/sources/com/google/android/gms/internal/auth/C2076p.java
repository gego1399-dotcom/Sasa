package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.auth.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2076p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int V1 = androidx.room.I.V1(parcel);
        String str = null;
        int i10 = 0;
        while (parcel.dataPosition() < V1) {
            int readInt = parcel.readInt();
            char c2 = (char) readInt;
            if (c2 == 1) {
                i10 = androidx.room.I.C1(parcel, readInt);
            } else if (c2 != 2) {
                androidx.room.I.K1(parcel, readInt);
            } else {
                str = androidx.room.I.t0(parcel, readInt);
            }
        }
        androidx.room.I.U0(parcel, V1);
        return new zzbw(i10, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbw[i10];
    }
}
