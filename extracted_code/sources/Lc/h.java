package lc;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import ec.r;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ec.l f51374a;

    public h(ec.l lVar) {
        this.f51374a = (ec.l) Preconditions.checkNotNull(lVar);
    }

    public final String a() {
        try {
            ec.j jVar = (ec.j) this.f51374a;
            Parcel G02 = jVar.G0(2, jVar.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        try {
            ec.l lVar = this.f51374a;
            ec.l lVar2 = ((h) obj).f51374a;
            ec.j jVar = (ec.j) lVar;
            Parcel H02 = jVar.H0();
            r.d(H02, lVar2);
            Parcel G02 = jVar.G0(15, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final int hashCode() {
        try {
            ec.j jVar = (ec.j) this.f51374a;
            Parcel G02 = jVar.G0(16, jVar.H0());
            int readInt = G02.readInt();
            G02.recycle();
            return readInt;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }
}
