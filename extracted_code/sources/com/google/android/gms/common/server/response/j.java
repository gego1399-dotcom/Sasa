package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: classes3.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int V1 = I.V1(parcel);
        String str = null;
        String str2 = null;
        zaa zaaVar = null;
        int i10 = 0;
        int i11 = 0;
        boolean z5 = false;
        int i12 = 0;
        boolean z6 = false;
        int i13 = 0;
        while (parcel.dataPosition() < V1) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i10 = I.C1(parcel, readInt);
                    break;
                case 2:
                    i11 = I.C1(parcel, readInt);
                    break;
                case 3:
                    z5 = I.w1(parcel, readInt);
                    break;
                case 4:
                    i12 = I.C1(parcel, readInt);
                    break;
                case 5:
                    z6 = I.w1(parcel, readInt);
                    break;
                case 6:
                    str = I.t0(parcel, readInt);
                    break;
                case 7:
                    i13 = I.C1(parcel, readInt);
                    break;
                case '\b':
                    str2 = I.t0(parcel, readInt);
                    break;
                case '\t':
                    zaaVar = (zaa) I.q0(parcel, readInt, zaa.CREATOR);
                    break;
                default:
                    I.K1(parcel, readInt);
                    break;
            }
        }
        I.U0(parcel, V1);
        return new FastJsonResponse.Field(i10, i11, z5, i12, z6, str, i13, str2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new FastJsonResponse.Field[i10];
    }
}
