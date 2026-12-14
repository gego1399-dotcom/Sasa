package lc;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import ec.r;
import ec.v;
import ec.x;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final x f51366a;

    public c(x xVar) {
        this.f51366a = (x) Preconditions.checkNotNull(xVar);
    }

    public final String a() {
        try {
            v vVar = (v) this.f51366a;
            Parcel G02 = vVar.G0(2, vVar.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        try {
            x xVar = this.f51366a;
            x xVar2 = ((c) obj).f51366a;
            v vVar = (v) xVar;
            Parcel H02 = vVar.H0();
            r.d(H02, xVar2);
            Parcel G02 = vVar.G0(17, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final int hashCode() {
        try {
            v vVar = (v) this.f51366a;
            Parcel G02 = vVar.G0(18, vVar.H0());
            int readInt = G02.readInt();
            G02.recycle();
            return readInt;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }
}
