package ci;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import ec.InterfaceC3192A;
import lc.C4151b;

/* renamed from: ci.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1642p implements InterfaceC1644q {

    /* renamed from: a, reason: collision with root package name */
    public final lc.d f24004a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24005b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24006c;

    public C1642p(lc.d dVar, boolean z5) {
        this.f24004a = dVar;
        this.f24005b = dVar.b();
        this.f24006c = z5;
    }

    @Override // ci.InterfaceC1644q
    public final void a(C4151b c4151b) {
        lc.d dVar = this.f24004a;
        Preconditions.checkNotNull(c4151b, "imageDescriptor must not be null");
        try {
            Ub.c cVar = c4151b.f51365a;
            ec.y yVar = (ec.y) dVar.f51367a;
            Parcel H02 = yVar.H0();
            ec.r.d(H02, cVar);
            yVar.J0(21, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void b(LatLng latLng, Float f6, Float f10) {
        InterfaceC3192A interfaceC3192A = this.f24004a.f51367a;
        try {
            ec.y yVar = (ec.y) interfaceC3192A;
            Parcel H02 = yVar.H0();
            ec.r.c(H02, latLng);
            yVar.J0(3, H02);
            if (f10 == null) {
                float floatValue = f6.floatValue();
                try {
                    ec.y yVar2 = (ec.y) interfaceC3192A;
                    Parcel H03 = yVar2.H0();
                    H03.writeFloat(floatValue);
                    yVar2.J0(5, H03);
                    return;
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
            float floatValue2 = f6.floatValue();
            float floatValue3 = f10.floatValue();
            try {
                ec.y yVar3 = (ec.y) interfaceC3192A;
                Parcel H04 = yVar3.H0();
                H04.writeFloat(floatValue2);
                H04.writeFloat(floatValue3);
                yVar3.J0(6, H04);
            } catch (RemoteException e11) {
                throw new lc.i((Throwable) e11);
            }
        } catch (RemoteException e12) {
            throw new lc.i((Throwable) e12);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void e(LatLngBounds latLngBounds) {
        try {
            ec.y yVar = (ec.y) this.f24004a.f51367a;
            Parcel H02 = yVar.H0();
            ec.r.c(H02, latLngBounds);
            yVar.J0(9, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void setAnchor(float f6, float f10) {
    }

    @Override // ci.InterfaceC1644q
    public final void setBearing(float f6) {
        lc.d dVar = this.f24004a;
        dVar.getClass();
        try {
            ec.y yVar = (ec.y) dVar.f51367a;
            Parcel H02 = yVar.H0();
            H02.writeFloat(f6);
            yVar.J0(11, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void setClickable(boolean z5) {
        lc.d dVar = this.f24004a;
        dVar.getClass();
        try {
            ec.y yVar = (ec.y) dVar.f51367a;
            Parcel H02 = yVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            yVar.J0(22, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void setTransparency(float f6) {
        lc.d dVar = this.f24004a;
        dVar.getClass();
        try {
            ec.y yVar = (ec.y) dVar.f51367a;
            Parcel H02 = yVar.H0();
            H02.writeFloat(f6);
            yVar.J0(17, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void setVisible(boolean z5) {
        lc.d dVar = this.f24004a;
        dVar.getClass();
        try {
            ec.y yVar = (ec.y) dVar.f51367a;
            Parcel H02 = yVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            yVar.J0(15, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1644q
    public final void setZIndex(float f6) {
        lc.d dVar = this.f24004a;
        dVar.getClass();
        try {
            ec.y yVar = (ec.y) dVar.f51367a;
            Parcel H02 = yVar.H0();
            H02.writeFloat(f6);
            yVar.J0(13, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }
}
