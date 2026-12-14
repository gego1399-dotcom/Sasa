package sc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cc.AbstractC1600a;
import dc.W;
import dc.X;
import dc.Y;
import dc.i1;

/* loaded from: classes.dex */
public final class v extends AbstractC1600a implements t {
    @Override // sc.t
    public final W getService(Ub.c cVar, n nVar, h hVar) {
        W y6;
        Parcel E02 = E0();
        i1.b(E02, cVar);
        i1.b(E02, nVar);
        i1.b(E02, hVar);
        Parcel F02 = F0(1, E02);
        IBinder readStrongBinder = F02.readStrongBinder();
        int i10 = X.f42029a;
        if (readStrongBinder == null) {
            y6 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.tagmanager.internal.ITagManagerService");
            y6 = queryLocalInterface instanceof W ? (W) queryLocalInterface : new Y(readStrongBinder);
        }
        F02.recycle();
        return y6;
    }
}
