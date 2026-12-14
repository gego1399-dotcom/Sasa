package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.google.android.gms.maps.model.PinConfig;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int V1 = I.V1(parcel);
        PinConfig.Glyph glyph = null;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < V1) {
            int readInt = parcel.readInt();
            char c2 = (char) readInt;
            if (c2 == 2) {
                i10 = I.C1(parcel, readInt);
            } else if (c2 == 3) {
                i11 = I.C1(parcel, readInt);
            } else if (c2 != 4) {
                I.K1(parcel, readInt);
            } else {
                glyph = (PinConfig.Glyph) I.q0(parcel, readInt, PinConfig.Glyph.CREATOR);
            }
        }
        I.U0(parcel, V1);
        return new PinConfig(i10, i11, glyph);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PinConfig[i10];
    }
}
