package sc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;
import dc.i1;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class p extends AbstractC1600a implements n {
    public p(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.IMeasurementProxy", 3);
    }

    @Override // sc.n
    public final void B0(j jVar) {
        Parcel E02 = E0();
        i1.b(E02, jVar);
        J0(22, E02);
    }

    @Override // sc.n
    public final Map L() {
        Parcel F02 = F0(11, E0());
        HashMap readHashMap = F02.readHashMap(i1.f42133a);
        F02.recycle();
        return readHashMap;
    }

    @Override // sc.n
    public final void Z(l lVar) {
        Parcel E02 = E0();
        i1.b(E02, lVar);
        J0(21, E02);
    }

    @Override // sc.n
    public final void k(String str, String str2, Bundle bundle, long j10) {
        Parcel E02 = E0();
        E02.writeString(str);
        E02.writeString(str2);
        i1.c(E02, bundle);
        E02.writeLong(j10);
        J0(2, E02);
    }
}
