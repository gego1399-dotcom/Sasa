package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.PinConfig;
import lc.C4151b;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int V1 = I.V1(parcel);
        int i10 = 0;
        int i11 = 0;
        String str = null;
        IBinder iBinder = null;
        while (parcel.dataPosition() < V1) {
            int readInt = parcel.readInt();
            char c2 = (char) readInt;
            if (c2 == 2) {
                str = I.t0(parcel, readInt);
            } else if (c2 == 3) {
                iBinder = I.B1(parcel, readInt);
            } else if (c2 == 4) {
                i10 = I.C1(parcel, readInt);
            } else if (c2 != 5) {
                I.K1(parcel, readInt);
            } else {
                i11 = I.C1(parcel, readInt);
            }
        }
        I.U0(parcel, V1);
        PinConfig.Glyph glyph = new PinConfig.Glyph();
        glyph.f30751c = -5041134;
        glyph.f30752d = -16777216;
        glyph.f30749a = str;
        glyph.f30750b = iBinder != null ? new C4151b(ObjectWrapper.G0(iBinder)) : null;
        glyph.f30751c = i10;
        glyph.f30752d = i11;
        return glyph;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PinConfig.Glyph[i10];
    }
}
