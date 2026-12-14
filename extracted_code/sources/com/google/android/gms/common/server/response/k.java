package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: classes3.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int V1 = I.V1(parcel);
        String str = null;
        int i10 = 0;
        FastJsonResponse.Field field = null;
        while (parcel.dataPosition() < V1) {
            int readInt = parcel.readInt();
            char c2 = (char) readInt;
            if (c2 == 1) {
                i10 = I.C1(parcel, readInt);
            } else if (c2 == 2) {
                str = I.t0(parcel, readInt);
            } else if (c2 != 3) {
                I.K1(parcel, readInt);
            } else {
                field = (FastJsonResponse.Field) I.q0(parcel, readInt, FastJsonResponse.Field.CREATOR);
            }
        }
        I.U0(parcel, V1);
        return new zam(field, str, i10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zam[i10];
    }
}
