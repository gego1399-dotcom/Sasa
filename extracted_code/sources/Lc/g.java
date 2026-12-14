package lc;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import ec.r;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ec.i f51373a;

    public g(ec.i iVar) {
        this.f51373a = (ec.i) Preconditions.checkNotNull(iVar);
    }

    public final String a() {
        try {
            ec.g gVar = (ec.g) this.f51373a;
            Parcel G02 = gVar.G0(2, gVar.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        try {
            ec.i iVar = this.f51373a;
            ec.i iVar2 = ((g) obj).f51373a;
            ec.g gVar = (ec.g) iVar;
            Parcel H02 = gVar.H0();
            r.d(H02, iVar2);
            Parcel G02 = gVar.G0(19, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final int hashCode() {
        try {
            ec.g gVar = (ec.g) this.f51373a;
            Parcel G02 = gVar.G0(20, gVar.H0());
            int readInt = G02.readInt();
            G02.recycle();
            return readInt;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }
}
