package Ib;

import android.os.Parcel;
import cc.AbstractC1600a;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes3.dex */
public final class A extends AbstractC1600a implements B {
    @Override // Ib.B
    public final int a() {
        Parcel G02 = G0(2, I0());
        int readInt = G02.readInt();
        G02.recycle();
        return readInt;
    }

    @Override // Ib.B
    public final Ub.c f() {
        Parcel G02 = G0(1, I0());
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }
}
