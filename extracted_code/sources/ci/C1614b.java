package ci;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.LatLng;

/* renamed from: ci.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1614b implements InterfaceC1616c {

    /* renamed from: a, reason: collision with root package name */
    public final lc.c f23888a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23889b;

    /* renamed from: c, reason: collision with root package name */
    public final float f23890c;

    public C1614b(lc.c cVar, boolean z5, float f6) {
        this.f23888a = cVar;
        this.f23890c = f6;
        this.f23889b = cVar.a();
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void a(boolean z5) {
        try {
            ec.v vVar = (ec.v) this.f23888a.f51366a;
            Parcel H02 = vVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            vVar.J0(19, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c
    public final void g(LatLng latLng) {
        lc.c cVar = this.f23888a;
        try {
            Preconditions.checkNotNull(latLng, "center must not be null.");
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            ec.r.c(H02, latLng);
            vVar.J0(3, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setFillColor(int i10) {
        lc.c cVar = this.f23888a;
        cVar.getClass();
        try {
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            H02.writeInt(i10);
            vVar.J0(11, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c
    public final void setRadius(double d7) {
        lc.c cVar = this.f23888a;
        cVar.getClass();
        try {
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            H02.writeDouble(d7);
            vVar.J0(5, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setStrokeColor(int i10) {
        lc.c cVar = this.f23888a;
        cVar.getClass();
        try {
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            H02.writeInt(i10);
            vVar.J0(9, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setStrokeWidth(float f6) {
        float f10 = f6 * this.f23890c;
        lc.c cVar = this.f23888a;
        cVar.getClass();
        try {
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            H02.writeFloat(f10);
            vVar.J0(7, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setVisible(boolean z5) {
        lc.c cVar = this.f23888a;
        cVar.getClass();
        try {
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            vVar.J0(15, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setZIndex(float f6) {
        lc.c cVar = this.f23888a;
        cVar.getClass();
        try {
            ec.v vVar = (ec.v) cVar.f51366a;
            Parcel H02 = vVar.H0();
            H02.writeFloat(f6);
            vVar.J0(13, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }
}
