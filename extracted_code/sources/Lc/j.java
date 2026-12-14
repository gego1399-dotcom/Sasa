package lc;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import ec.o;
import ec.r;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final o f51375a;

    public j(o oVar) {
        this.f51375a = (o) Preconditions.checkNotNull(oVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        try {
            o oVar = this.f51375a;
            o oVar2 = ((j) obj).f51375a;
            ec.m mVar = (ec.m) oVar;
            Parcel H02 = mVar.H0();
            r.d(H02, oVar2);
            Parcel G02 = mVar.G0(8, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final int hashCode() {
        try {
            ec.m mVar = (ec.m) this.f51375a;
            Parcel G02 = mVar.G0(9, mVar.H0());
            int readInt = G02.readInt();
            G02.recycle();
            return readInt;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }
}
