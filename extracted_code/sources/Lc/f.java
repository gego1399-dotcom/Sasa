package lc;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.LatLng;
import ec.C3196d;
import ec.r;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final ec.f f51372a;

    public f(ec.f fVar) {
        this.f51372a = (ec.f) Preconditions.checkNotNull(fVar);
    }

    public final String a() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel G02 = c3196d.G0(2, c3196d.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final LatLng b() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel G02 = c3196d.G0(4, c3196d.H0());
            LatLng latLng = (LatLng) r.a(G02, LatLng.CREATOR);
            G02.recycle();
            return latLng;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final String c() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel G02 = c3196d.G0(8, c3196d.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final String d() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel G02 = c3196d.G0(6, c3196d.H0());
            String readString = G02.readString();
            G02.recycle();
            return readString;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final boolean e() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel G02 = c3196d.G0(13, c3196d.H0());
            int i10 = r.f44017a;
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        try {
            ec.f fVar = this.f51372a;
            ec.f fVar2 = ((f) obj).f51372a;
            C3196d c3196d = (C3196d) fVar;
            Parcel H02 = c3196d.H0();
            r.d(H02, fVar2);
            Parcel G02 = c3196d.G0(16, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            return z5;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final void f(C4151b c4151b) {
        ec.f fVar = this.f51372a;
        try {
            Ub.c cVar = c4151b.f51365a;
            C3196d c3196d = (C3196d) fVar;
            Parcel H02 = c3196d.H0();
            r.d(H02, cVar);
            c3196d.J0(18, H02);
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final void g(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel H02 = c3196d.H0();
            r.c(H02, latLng);
            c3196d.J0(3, H02);
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final void h(String str) {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeString(str);
            c3196d.J0(7, H02);
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final int hashCode() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel G02 = c3196d.G0(17, c3196d.H0());
            int readInt = G02.readInt();
            G02.recycle();
            return readInt;
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final void i(String str) {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeString(str);
            c3196d.J0(5, H02);
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final void j(float f6) {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeFloat(f6);
            c3196d.J0(27, H02);
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public final void k() {
        try {
            C3196d c3196d = (C3196d) this.f51372a;
            c3196d.J0(11, c3196d.H0());
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }
}
