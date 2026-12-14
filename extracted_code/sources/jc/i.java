package jc;

import Em.X;
import Rh.C;
import W4.p;
import a.AbstractC1046a;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.TextureView;
import ci.AbstractC1626h;
import ci.C1618d;
import ci.C1624g;
import ci.C1632k;
import ci.C1646r0;
import ci.C1647s;
import ci.C1658z;
import ci.J;
import ci.Q0;
import ci.T;
import ci.TextureViewSurfaceTextureListenerC1630j;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.LatLng;
import dc.C2914i0;
import ec.InterfaceC3192A;
import ec.r;
import ec.v;
import ec.x;
import ec.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.o;

/* loaded from: classes3.dex */
public final class i extends Yb.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f50023b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1632k f50024q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(C2914i0 c2914i0, C1632k c1632k, int i10) {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener", 4);
        this.f50023b = i10;
        switch (i10) {
            case 2:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener", 4);
                break;
            case 3:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnCircleClickListener", 4);
                break;
            case 4:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnPolygonClickListener", 4);
                break;
            case 5:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnPolylineClickListener", 4);
                break;
            case 6:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", 4);
                break;
            case 7:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnCameraMoveListener", 4);
                break;
            case 8:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                super("com.google.android.gms.maps.internal.IOnMapClickListener", 4);
                break;
            default:
                this.f50024q = c1632k;
                Objects.requireNonNull(c2914i0);
                break;
        }
    }

    @Override // Yb.h
    public final boolean H0(int i10, Parcel parcel, Parcel parcel2) {
        kc.g gVar;
        TextureView k10;
        Object yVar;
        Object vVar;
        Object gVar2;
        Object jVar;
        int i11 = this.f50023b;
        int i12 = 2;
        int i13 = 3;
        C1632k c1632k = this.f50024q;
        switch (i11) {
            case 0:
                if (i10 != 1) {
                    return false;
                }
                LatLng latLng = (LatLng) r.a(parcel, LatLng.CREATOR);
                r.b(parcel);
                C1658z c1658z = c1632k.f23949b;
                C1646r0 n = AbstractC1626h.n(latLng);
                p pVar = new p(26);
                c1658z.getClass();
                String str = c1658z.f24096b;
                String p10 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onLongPress", str.length() > 0 ? ".".concat(str) : "");
                Sh.f fVar = c1658z.f24095a;
                Lazy lazy = C1658z.f24094c;
                new X(fVar, p10, AbstractC1046a.D(), null, 3).p(o.h(n), new bh.l(pVar, p10, 4));
                parcel2.writeNoException();
                return true;
            case 1:
                if (i10 != 1) {
                    return false;
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    gVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    gVar = queryLocalInterface instanceof kc.g ? (kc.g) queryLocalInterface : new kc.g(readStrongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate", 3);
                }
                r.b(parcel);
                C2914i0 c2914i0 = new C2914i0(gVar);
                c1632k.f23953f = c2914i0;
                C1647s c1647s = c1632k.f23970z;
                com.google.android.gms.auth.api.signin.internal.i iVar = c1632k.f23969y;
                Ze.b bVar = c1632k.f23968x;
                C1618d c1618d = c1632k.f23967w;
                Q0 q02 = c1632k.f23966v;
                C1618d c1618d2 = c1632k.u;
                J j10 = c1632k.f23964s;
                C1624g c1624g = c1632k.f23965t;
                boolean z5 = c1632k.f23958k;
                try {
                    kc.g gVar3 = (kc.g) c2914i0.f42131c;
                    Parcel H02 = gVar3.H0();
                    H02.writeInt(z5 ? 1 : 0);
                    Parcel G02 = gVar3.G0(20, H02);
                    G02.readInt();
                    G02.recycle();
                    c1632k.f23953f.s(c1632k.f23959l);
                    C2914i0 c2914i02 = c1632k.f23953f;
                    boolean z6 = c1632k.m;
                    c2914i02.getClass();
                    try {
                        kc.g gVar4 = (kc.g) c2914i02.f42131c;
                        Parcel H03 = gVar4.H0();
                        H03.writeInt(z6 ? 1 : 0);
                        gVar4.J0(41, H03);
                        f fVar2 = c1632k.f23952e;
                        if (fVar2 != null && (k10 = C1632k.k(fVar2)) != null) {
                            k10.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC1630j(k10.getSurfaceTextureListener(), c1632k.f23952e));
                        }
                        ai.i iVar2 = c1632k.f23961p;
                        if (iVar2 != null) {
                            Result.Companion companion = Result.INSTANCE;
                            iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                            c1632k.f23961p = null;
                        }
                        c1632k.v(c1632k);
                        Ze.b bVar2 = new Ze.b(c2914i0);
                        c1632k.f23935A = bVar2;
                        c1632k.f23936B = new Ze.a(bVar2);
                        c1632k.C();
                        Ze.a aVar = c1632k.f23936B;
                        j10.f23803e = aVar;
                        c1624g.f23909d = c1632k.f23935A;
                        c1624g.f23910e = c2914i0;
                        c1618d2.f23898e = c2914i0;
                        q02.f23847d = c2914i0;
                        c1618d.f23898e = c2914i0;
                        bVar.f19317b = c2914i0;
                        iVar.f28679d = c2914i0;
                        c1647s.f24019d = c2914i0;
                        C2914i0 c2914i03 = c1632k.f23953f;
                        if (c2914i03 != null) {
                            aVar.f19313e = c1632k;
                            aVar.f19314f = c1632k;
                            aVar.f19311c = c1632k;
                        }
                        if (c2914i03 != null) {
                            c1624g.f23912g = c1632k;
                            c1624g.d();
                        }
                        if (c1632k.f23953f != null) {
                            c1624g.f23913h = c1632k;
                            c1624g.d();
                        }
                        if (c1632k.f23953f != null) {
                            c1624g.f23914i = c1632k;
                        }
                        List list = c1632k.f23938D;
                        if (list != null) {
                            c1624g.a(list);
                        }
                        List list2 = c1632k.f23937C;
                        if (list2 != null) {
                            j10.a(list2);
                        }
                        List list3 = c1632k.f23939E;
                        if (list3 != null) {
                            c1618d2.b(list3);
                        }
                        List list4 = c1632k.f23940F;
                        if (list4 != null) {
                            q02.a(list4);
                        }
                        List list5 = c1632k.f23941G;
                        if (list5 != null) {
                            c1618d.a(list5);
                        }
                        List list6 = c1632k.f23942H;
                        if (list6 != null) {
                            bVar.f(list6);
                        }
                        List list7 = c1632k.f23943I;
                        if (list7 != null) {
                            iVar.s(list7);
                        }
                        List list8 = c1632k.f23944J;
                        if (list8 != null) {
                            c1647s.a(list8);
                        }
                        ArrayList arrayList = c1632k.f23947M;
                        if (arrayList != null && arrayList.size() == 4) {
                            c1632k.setPadding(((Float) c1632k.f23947M.get(0)).floatValue(), ((Float) c1632k.f23947M.get(1)).floatValue(), ((Float) c1632k.f23947M.get(2)).floatValue(), ((Float) c1632k.f23947M.get(3)).floatValue());
                        }
                        String str2 = c1632k.f23945K;
                        if (str2 != null) {
                            c1632k.A(str2);
                            c1632k.f23945K = null;
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e10) {
                        throw new lc.i((Throwable) e10);
                    }
                } catch (RemoteException e11) {
                    throw new lc.i((Throwable) e11);
                }
            case 2:
                if (i10 != 1) {
                    return false;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 == null) {
                    yVar = null;
                } else {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                    yVar = queryLocalInterface2 instanceof InterfaceC3192A ? (InterfaceC3192A) queryLocalInterface2 : new y(readStrongBinder2, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 3);
                }
                r.b(parcel);
                InterfaceC3192A interfaceC3192A = (InterfaceC3192A) Preconditions.checkNotNull(yVar);
                C1647s c1647s2 = c1632k.f23970z;
                try {
                    y yVar2 = (y) interfaceC3192A;
                    Parcel G03 = yVar2.G0(2, yVar2.H0());
                    String readString = G03.readString();
                    G03.recycle();
                    String str3 = (String) c1647s2.f24017b.get(readString);
                    if (str3 != null) {
                        C1658z c1658z2 = c1647s2.f24018c;
                        ci.r rVar = new ci.r(0);
                        c1658z2.getClass();
                        String str4 = c1658z2.f24096b;
                        String p11 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onGroundOverlayTap", str4.length() > 0 ? ".".concat(str4) : "");
                        Sh.f fVar3 = c1658z2.f24095a;
                        Lazy lazy2 = C1658z.f24094c;
                        new X(fVar3, p11, AbstractC1046a.D(), null, 3).p(o.h(str3), new bh.l(rVar, p11, 6));
                    }
                    parcel2.writeNoException();
                    return true;
                } catch (RemoteException e12) {
                    throw new lc.i((Throwable) e12);
                }
            case 3:
                if (i10 != 1) {
                    return false;
                }
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 == null) {
                    vVar = null;
                } else {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                    vVar = queryLocalInterface3 instanceof x ? (x) queryLocalInterface3 : new v(readStrongBinder3, "com.google.android.gms.maps.model.internal.ICircleDelegate", 3);
                }
                r.b(parcel);
                x xVar = (x) Preconditions.checkNotNull(vVar);
                C1618d c1618d3 = c1632k.f23967w;
                try {
                    v vVar2 = (v) xVar;
                    Parcel G04 = vVar2.G0(2, vVar2.H0());
                    String readString2 = G04.readString();
                    G04.recycle();
                    String str5 = (String) c1618d3.f23895b.get(readString2);
                    if (str5 != null) {
                        C1658z c1658z3 = c1618d3.f23896c;
                        p pVar2 = new p(23);
                        c1658z3.getClass();
                        String str6 = c1658z3.f24096b;
                        String p12 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCircleTap", str6.length() > 0 ? ".".concat(str6) : "");
                        Sh.f fVar4 = c1658z3.f24095a;
                        Lazy lazy3 = C1658z.f24094c;
                        new X(fVar4, p12, AbstractC1046a.D(), null, 3).p(o.h(str5), new bh.l(pVar2, p12, 13));
                    }
                    parcel2.writeNoException();
                    return true;
                } catch (RemoteException e13) {
                    throw new lc.i((Throwable) e13);
                }
            case 4:
                if (i10 != 1) {
                    return false;
                }
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 == null) {
                    gVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
                    gVar2 = queryLocalInterface4 instanceof ec.i ? (ec.i) queryLocalInterface4 : new ec.g(readStrongBinder4, "com.google.android.gms.maps.model.internal.IPolygonDelegate", 3);
                }
                r.b(parcel);
                ec.i iVar3 = (ec.i) Preconditions.checkNotNull(gVar2);
                C1618d c1618d4 = c1632k.u;
                try {
                    ec.g gVar5 = (ec.g) iVar3;
                    Parcel G05 = gVar5.G0(2, gVar5.H0());
                    String readString3 = G05.readString();
                    G05.recycle();
                    String str7 = (String) c1618d4.f23895b.get(readString3);
                    if (str7 != null) {
                        C1658z c1658z4 = c1618d4.f23896c;
                        ci.r rVar2 = new ci.r(7);
                        c1658z4.getClass();
                        String str8 = c1658z4.f24096b;
                        String p13 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolygonTap", str8.length() > 0 ? ".".concat(str8) : "");
                        Sh.f fVar5 = c1658z4.f24095a;
                        Lazy lazy4 = C1658z.f24094c;
                        new X(fVar5, p13, AbstractC1046a.D(), null, 3).p(o.h(str7), new bh.l(rVar2, p13, 14));
                    }
                    parcel2.writeNoException();
                    return true;
                } catch (RemoteException e14) {
                    throw new lc.i((Throwable) e14);
                }
            case 5:
                if (i10 != 1) {
                    return false;
                }
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 == null) {
                    jVar = null;
                } else {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                    jVar = queryLocalInterface5 instanceof ec.l ? (ec.l) queryLocalInterface5 : new ec.j(readStrongBinder5, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 3);
                }
                r.b(parcel);
                ec.l lVar = (ec.l) Preconditions.checkNotNull(jVar);
                Q0 q03 = c1632k.f23966v;
                try {
                    ec.j jVar2 = (ec.j) lVar;
                    Parcel G06 = jVar2.G0(2, jVar2.H0());
                    String readString4 = G06.readString();
                    G06.recycle();
                    String str9 = (String) q03.f23845b.get(readString4);
                    if (str9 != null) {
                        C1658z c1658z5 = q03.f23846c;
                        ci.r rVar3 = new ci.r(8);
                        c1658z5.getClass();
                        String str10 = c1658z5.f24096b;
                        String p14 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolylineTap", str10.length() > 0 ? ".".concat(str10) : "");
                        Sh.f fVar6 = c1658z5.f24095a;
                        Lazy lazy5 = C1658z.f24094c;
                        new X(fVar6, p14, AbstractC1046a.D(), null, 3).p(o.h(str9), new bh.l(rVar3, p14, i13));
                    }
                    parcel2.writeNoException();
                    return true;
                } catch (RemoteException e15) {
                    throw new lc.i((Throwable) e15);
                }
            case 6:
                if (i10 != 1) {
                    return false;
                }
                parcel.readInt();
                r.b(parcel);
                C1658z c1658z6 = c1632k.f23949b;
                p pVar3 = new p(29);
                c1658z6.getClass();
                String str11 = c1658z6.f24096b;
                String p15 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMoveStarted", str11.length() > 0 ? ".".concat(str11) : "");
                Sh.f fVar7 = c1658z6.f24095a;
                Lazy lazy6 = C1658z.f24094c;
                new X(fVar7, p15, AbstractC1046a.D(), null, 3).p(null, new bh.l(pVar3, p15, 9));
                parcel2.writeNoException();
                return true;
            case 7:
                if (i10 != 1) {
                    return false;
                }
                if (c1632k.f23954g) {
                    C1658z c1658z7 = c1632k.f23949b;
                    T t9 = new T(r2.f30694d, AbstractC1626h.n(c1632k.f23953f.k().f30691a), r2.f30693c, r2.f30692b);
                    p pVar4 = new p(28);
                    c1658z7.getClass();
                    String str12 = c1658z7.f24096b;
                    String p16 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMove", str12.length() > 0 ? ".".concat(str12) : "");
                    Sh.f fVar8 = c1658z7.f24095a;
                    Lazy lazy7 = C1658z.f24094c;
                    new X(fVar8, p16, AbstractC1046a.D(), null, 3).p(o.h(t9), new bh.l(pVar4, p16, i12));
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i10 != 1) {
                    return false;
                }
                LatLng latLng2 = (LatLng) r.a(parcel, LatLng.CREATOR);
                r.b(parcel);
                C1658z c1658z8 = c1632k.f23949b;
                C1646r0 n3 = AbstractC1626h.n(latLng2);
                p pVar5 = new p(25);
                c1658z8.getClass();
                String str13 = c1658z8.f24096b;
                String p17 = C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onTap", str13.length() > 0 ? ".".concat(str13) : "");
                Sh.f fVar9 = c1658z8.f24095a;
                Lazy lazy8 = C1658z.f24094c;
                new X(fVar9, p17, AbstractC1046a.D(), null, 3).p(o.h(n3), new bh.l(pVar5, p17, 10));
                parcel2.writeNoException();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, C1632k c1632k) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", 4);
        this.f50023b = 1;
        this.f50024q = c1632k;
    }
}
