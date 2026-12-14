package ci;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import ec.C3196d;
import java.lang.ref.WeakReference;
import lc.C4151b;

/* loaded from: classes4.dex */
public final class H implements I {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f23789a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23790b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23791c;

    public H(lc.f fVar, boolean z5) {
        this.f23789a = new WeakReference(fVar);
        this.f23791c = z5;
        this.f23790b = fVar.a();
    }

    @Override // ci.I
    public final void a(boolean z5) {
        if (((lc.f) this.f23789a.get()) == null) {
            return;
        }
        this.f23791c = z5;
    }

    @Override // ci.I
    public final void b(LatLng latLng) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        fVar.g(latLng);
    }

    @Override // ci.I
    public final void c(C4151b c4151b) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        fVar.f(c4151b);
    }

    @Override // ci.I
    public final void d(int i10) {
    }

    @Override // ci.I
    public final void setAlpha(float f6) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeFloat(f6);
            c3196d.J0(25, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setAnchor(float f6, float f10) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeFloat(f6);
            H02.writeFloat(f10);
            c3196d.J0(19, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setDraggable(boolean z5) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            c3196d.J0(9, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setFlat(boolean z5) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            c3196d.J0(20, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setInfoWindowAnchor(float f6, float f10) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeFloat(f6);
            H02.writeFloat(f10);
            c3196d.J0(24, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setInfoWindowText(String str, String str2) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        fVar.i(str);
        fVar.h(str2);
    }

    @Override // ci.I
    public final void setRotation(float f6) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            H02.writeFloat(f6);
            c3196d.J0(22, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setVisible(boolean z5) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            Parcel H02 = c3196d.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            c3196d.J0(14, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.I
    public final void setZIndex(float f6) {
        lc.f fVar = (lc.f) this.f23789a.get();
        if (fVar == null) {
            return;
        }
        fVar.j(f6);
    }
}
