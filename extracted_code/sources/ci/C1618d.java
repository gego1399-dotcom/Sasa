package ci;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import dc.C2914i0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: ci.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1618d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f23894a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f23895b;

    /* renamed from: c, reason: collision with root package name */
    public final C1658z f23896c;

    /* renamed from: d, reason: collision with root package name */
    public final float f23897d;

    /* renamed from: e, reason: collision with root package name */
    public C2914i0 f23898e;

    public C1618d(C1658z c1658z, float f6, int i10) {
        switch (i10) {
            case 1:
                this.f23894a = new HashMap();
                this.f23895b = new HashMap();
                this.f23896c = c1658z;
                this.f23897d = f6;
                break;
            default:
                this.f23894a = new HashMap();
                this.f23895b = new HashMap();
                this.f23896c = c1658z;
                this.f23897d = f6;
                break;
        }
    }

    public void a(List list) {
        ec.x vVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1625g0 c1625g0 = (C1625g0) it.next();
            float f6 = this.f23897d;
            C1612a c1612a = new C1612a(f6, 0);
            String f10 = AbstractC1626h.f(c1625g0, c1612a);
            CircleOptions circleOptions = (CircleOptions) c1612a.f23885d;
            boolean z5 = c1612a.f23884c;
            C2914i0 c2914i0 = this.f23898e;
            c2914i0.getClass();
            try {
                Preconditions.checkNotNull(circleOptions, "CircleOptions must not be null.");
                kc.g gVar = (kc.g) c2914i0.f42131c;
                Parcel H02 = gVar.H0();
                ec.r.c(H02, circleOptions);
                Parcel G02 = gVar.G0(35, H02);
                IBinder readStrongBinder = G02.readStrongBinder();
                int i10 = ec.w.f44019b;
                if (readStrongBinder == null) {
                    vVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                    vVar = queryLocalInterface instanceof ec.x ? (ec.x) queryLocalInterface : new ec.v(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", 3);
                }
                G02.recycle();
                lc.c cVar = new lc.c(vVar);
                this.f23894a.put(f10, new C1614b(cVar, z5, f6));
                this.f23895b.put(cVar.a(), f10);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
    }

    public void b(List list) {
        ec.i gVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            E0 e02 = (E0) it.next();
            float f6 = this.f23897d;
            C1612a c1612a = new C1612a(f6, 1);
            String k10 = AbstractC1626h.k(e02, c1612a);
            PolygonOptions polygonOptions = (PolygonOptions) c1612a.f23885d;
            boolean z5 = c1612a.f23884c;
            C2914i0 c2914i0 = this.f23898e;
            c2914i0.getClass();
            try {
                Preconditions.checkNotNull(polygonOptions, "PolygonOptions must not be null");
                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                Parcel H02 = gVar2.H0();
                ec.r.c(H02, polygonOptions);
                Parcel G02 = gVar2.G0(10, H02);
                IBinder readStrongBinder = G02.readStrongBinder();
                int i10 = ec.h.f44014b;
                if (readStrongBinder == null) {
                    gVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                    gVar = queryLocalInterface instanceof ec.i ? (ec.i) queryLocalInterface : new ec.g(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 3);
                }
                G02.recycle();
                lc.g gVar3 = new lc.g(gVar);
                this.f23894a.put(k10, new M0(gVar3, z5, f6));
                this.f23895b.put(gVar3.a(), k10);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
    }
}
