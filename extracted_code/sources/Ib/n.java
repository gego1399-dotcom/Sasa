package Ib;

import android.os.Parcel;
import cc.AbstractC1600a;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;

/* loaded from: classes3.dex */
public final class n extends AbstractC1600a implements p {
    public final boolean C() {
        Parcel G02 = G0(7, I0());
        int i10 = cc.j.f23683a;
        boolean z5 = G02.readInt() != 0;
        G02.recycle();
        return z5;
    }

    public final boolean N0(zzt zztVar, Ub.c cVar) {
        Parcel I02 = I0();
        int i10 = cc.j.f23683a;
        I02.writeInt(1);
        zztVar.writeToParcel(I02, 0);
        cc.j.b(I02, cVar);
        Parcel G02 = G0(5, I02);
        boolean z5 = G02.readInt() != 0;
        G02.recycle();
        return z5;
    }

    public final zzr O0(zzp zzpVar) {
        Parcel I02 = I0();
        int i10 = cc.j.f23683a;
        I02.writeInt(1);
        zzpVar.writeToParcel(I02, 0);
        Parcel G02 = G0(6, I02);
        zzr zzrVar = (zzr) cc.j.a(G02, zzr.CREATOR);
        G02.recycle();
        return zzrVar;
    }

    public final zzr P0(zzp zzpVar) {
        Parcel I02 = I0();
        int i10 = cc.j.f23683a;
        I02.writeInt(1);
        zzpVar.writeToParcel(I02, 0);
        Parcel G02 = G0(8, I02);
        zzr zzrVar = (zzr) cc.j.a(G02, zzr.CREATOR);
        G02.recycle();
        return zzrVar;
    }

    public final boolean Q0() {
        Parcel G02 = G0(9, I0());
        int i10 = cc.j.f23683a;
        boolean z5 = G02.readInt() != 0;
        G02.recycle();
        return z5;
    }
}
