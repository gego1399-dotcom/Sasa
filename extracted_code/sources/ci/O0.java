package ci;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.Cap;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class O0 implements P0 {

    /* renamed from: a, reason: collision with root package name */
    public final lc.h f23835a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23836b;

    /* renamed from: c, reason: collision with root package name */
    public final float f23837c;

    public O0(lc.h hVar, boolean z5, float f6) {
        this.f23835a = hVar;
        this.f23837c = f6;
        this.f23836b = hVar.a();
    }

    @Override // ci.P0
    public final void a(boolean z5) {
        try {
            ec.j jVar = (ec.j) this.f23835a.f51374a;
            Parcel H02 = jVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            jVar.J0(17, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void b(ArrayList arrayList) {
        lc.h hVar = this.f23835a;
        Preconditions.checkNotNull(arrayList, "points must not be null");
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            H02.writeTypedList(arrayList);
            jVar.J0(3, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void c(Cap cap) {
        lc.h hVar = this.f23835a;
        Preconditions.checkNotNull(cap, "endCap must not be null");
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            ec.r.c(H02, cap);
            jVar.J0(21, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void d(ArrayList arrayList) {
        try {
            ec.j jVar = (ec.j) this.f23835a.f51374a;
            Parcel H02 = jVar.H0();
            H02.writeTypedList(arrayList);
            jVar.J0(25, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void f(Cap cap) {
        lc.h hVar = this.f23835a;
        Preconditions.checkNotNull(cap, "startCap must not be null");
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            ec.r.c(H02, cap);
            jVar.J0(19, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void setColor(int i10) {
        lc.h hVar = this.f23835a;
        hVar.getClass();
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            H02.writeInt(i10);
            jVar.J0(7, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void setGeodesic(boolean z5) {
        lc.h hVar = this.f23835a;
        hVar.getClass();
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            jVar.J0(13, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void setJointType(int i10) {
        lc.h hVar = this.f23835a;
        hVar.getClass();
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            H02.writeInt(i10);
            jVar.J0(23, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void setVisible(boolean z5) {
        lc.h hVar = this.f23835a;
        hVar.getClass();
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            jVar.J0(11, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void setWidth(float f6) {
        float f10 = f6 * this.f23837c;
        lc.h hVar = this.f23835a;
        hVar.getClass();
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            H02.writeFloat(f10);
            jVar.J0(5, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.P0
    public final void setZIndex(float f6) {
        lc.h hVar = this.f23835a;
        hVar.getClass();
        try {
            ec.j jVar = (ec.j) hVar.f51374a;
            Parcel H02 = jVar.H0();
            H02.writeFloat(f6);
            jVar.J0(9, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }
}
