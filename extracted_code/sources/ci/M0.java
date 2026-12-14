package ci;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class M0 implements N0 {

    /* renamed from: a, reason: collision with root package name */
    public final lc.g f23825a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23826b;

    /* renamed from: c, reason: collision with root package name */
    public final float f23827c;

    public M0(lc.g gVar, boolean z5, float f6) {
        this.f23825a = gVar;
        this.f23827c = f6;
        this.f23826b = gVar.a();
    }

    @Override // ci.N0
    public final void a(boolean z5) {
        try {
            ec.g gVar = (ec.g) this.f23825a.f51373a;
            Parcel H02 = gVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            gVar.J0(21, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void b(ArrayList arrayList) {
        lc.g gVar = this.f23825a;
        try {
            Preconditions.checkNotNull(arrayList, "points must not be null.");
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            H02.writeTypedList(arrayList);
            gVar2.J0(3, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void e(ArrayList arrayList) {
        try {
            ec.g gVar = (ec.g) this.f23825a.f51373a;
            Parcel H02 = gVar.H0();
            H02.writeList(arrayList);
            gVar.J0(5, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void setFillColor(int i10) {
        lc.g gVar = this.f23825a;
        gVar.getClass();
        try {
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            H02.writeInt(i10);
            gVar2.J0(11, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void setGeodesic(boolean z5) {
        lc.g gVar = this.f23825a;
        gVar.getClass();
        try {
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            gVar2.J0(17, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void setStrokeColor(int i10) {
        lc.g gVar = this.f23825a;
        gVar.getClass();
        try {
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            H02.writeInt(i10);
            gVar2.J0(9, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void setStrokeWidth(float f6) {
        float f10 = f6 * this.f23827c;
        lc.g gVar = this.f23825a;
        gVar.getClass();
        try {
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            H02.writeFloat(f10);
            gVar2.J0(7, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void setVisible(boolean z5) {
        lc.g gVar = this.f23825a;
        gVar.getClass();
        try {
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            gVar2.J0(15, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.N0
    public final void setZIndex(float f6) {
        lc.g gVar = this.f23825a;
        gVar.getClass();
        try {
            ec.g gVar2 = (ec.g) gVar.f51373a;
            Parcel H02 = gVar2.H0();
            H02.writeFloat(f6);
            gVar2.J0(13, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }
}
