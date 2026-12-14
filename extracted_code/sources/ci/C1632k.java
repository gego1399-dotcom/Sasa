package ci;

import a.AbstractC1046a;
import a4.C1123a;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import dc.C2914i0;
import ec.AbstractBinderC3194b;
import ec.C3193a;
import ec.C3196d;
import ec.InterfaceC3192A;
import ec.InterfaceC3195c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* renamed from: ci.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1632k implements Ph.b, DefaultLifecycleObserver, InterfaceC1638n, InterfaceC1656x, InterfaceC1610F, io.flutter.plugin.platform.h, jc.a, jc.b, jc.d, jc.e {

    /* renamed from: A, reason: collision with root package name */
    public Ze.b f23935A;

    /* renamed from: B, reason: collision with root package name */
    public Ze.a f23936B;

    /* renamed from: C, reason: collision with root package name */
    public List f23937C;

    /* renamed from: D, reason: collision with root package name */
    public List f23938D;

    /* renamed from: E, reason: collision with root package name */
    public List f23939E;

    /* renamed from: F, reason: collision with root package name */
    public List f23940F;

    /* renamed from: G, reason: collision with root package name */
    public List f23941G;

    /* renamed from: H, reason: collision with root package name */
    public List f23942H;

    /* renamed from: I, reason: collision with root package name */
    public List f23943I;

    /* renamed from: J, reason: collision with root package name */
    public List f23944J;

    /* renamed from: K, reason: collision with root package name */
    public String f23945K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f23946L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f23947M;

    /* renamed from: a, reason: collision with root package name */
    public final int f23948a;

    /* renamed from: b, reason: collision with root package name */
    public final C1658z f23949b;

    /* renamed from: c, reason: collision with root package name */
    public final Sh.f f23950c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleMapOptions f23951d;

    /* renamed from: e, reason: collision with root package name */
    public jc.f f23952e;

    /* renamed from: f, reason: collision with root package name */
    public C2914i0 f23953f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f23954g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f23955h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f23956i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f23957j = true;

    /* renamed from: k, reason: collision with root package name */
    public boolean f23958k = true;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23959l = false;
    public boolean m = true;
    public boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    public final float f23960o;

    /* renamed from: p, reason: collision with root package name */
    public ai.i f23961p;

    /* renamed from: q, reason: collision with root package name */
    public final Context f23962q;

    /* renamed from: r, reason: collision with root package name */
    public final B5.K f23963r;

    /* renamed from: s, reason: collision with root package name */
    public final J f23964s;

    /* renamed from: t, reason: collision with root package name */
    public final C1624g f23965t;
    public final C1618d u;

    /* renamed from: v, reason: collision with root package name */
    public final Q0 f23966v;

    /* renamed from: w, reason: collision with root package name */
    public final C1618d f23967w;

    /* renamed from: x, reason: collision with root package name */
    public final Ze.b f23968x;

    /* renamed from: y, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f23969y;

    /* renamed from: z, reason: collision with root package name */
    public final C1647s f23970z;

    public C1632k(int i10, Context context, Sh.f fVar, B5.K k10, GoogleMapOptions googleMapOptions, A0 a02) {
        this.f23948a = i10;
        this.f23962q = context;
        this.f23951d = googleMapOptions;
        this.f23952e = new jc.f(context, googleMapOptions);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f23960o = f6;
        this.f23950c = fVar;
        C1658z c1658z = new C1658z(fVar, Integer.toString(i10));
        this.f23949b = c1658z;
        String num = Integer.toString(i10);
        InterfaceC1656x.f24066l0.getClass();
        C1655w.b(fVar, this, num);
        String num2 = Integer.toString(i10);
        InterfaceC1610F.f23766m0.getClass();
        C1609E.b(fVar, this, num2);
        AssetManager assets = context.getAssets();
        this.f23963r = k10;
        C1624g c1624g = new C1624g(c1658z, context, a02);
        this.f23965t = c1624g;
        this.f23964s = new J(c1658z, c1624g, assets, f6, new C1123a(25), a02);
        this.u = new C1618d(c1658z, f6, 1);
        this.f23966v = new Q0(c1658z, assets, f6);
        this.f23967w = new C1618d(c1658z, f6, 0);
        this.f23968x = new Ze.b();
        this.f23969y = new com.google.android.gms.auth.api.signin.internal.i(c1658z);
        this.f23970z = new C1647s(c1658z, assets, f6);
    }

    public static TextureView k(ViewGroup viewGroup) {
        TextureView k10;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (k10 = k((ViewGroup) childAt)) != null) {
                return k10;
            }
        }
        return null;
    }

    public final boolean A(String str) {
        MapStyleOptions mapStyleOptions = (str == null || str.isEmpty()) ? null : new MapStyleOptions(str);
        C2914i0 c2914i0 = this.f23953f;
        Objects.requireNonNull(c2914i0);
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Parcel H02 = gVar.H0();
            ec.r.c(H02, mapStyleOptions);
            Parcel G02 = gVar.G0(91, H02);
            boolean z5 = G02.readInt() != 0;
            G02.recycle();
            this.f23946L = z5;
            return z5;
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public final void B(List list, List list2, List list3) {
        lc.f fVar;
        C1624g c1624g;
        Iterator it;
        H h6;
        Ze.a aVar;
        J j10 = this.f23964s;
        j10.a(list);
        HashMap hashMap = j10.f23801c;
        C1624g c1624g2 = j10.f23804f;
        HashMap hashMap2 = j10.f23800b;
        HashMap hashMap3 = j10.f23799a;
        C1123a c1123a = j10.f23807i;
        float f6 = j10.f23806h;
        AssetManager assetManager = j10.f23805g;
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            x0 x0Var = (x0) it2.next();
            String str = x0Var.f24078l;
            C1611G c1611g = (C1611G) hashMap3.get(str);
            if (c1611g != null) {
                String str2 = x0Var.m;
                String str3 = c1611g.f23781c;
                if (Objects.equals(str2, str3)) {
                    c1624g = c1624g2;
                    it = it2;
                    AbstractC1626h.j(x0Var, c1611g, assetManager, f6, c1123a);
                    H h10 = (H) hashMap2.get(str);
                    if (h10 != null) {
                        AbstractC1626h.j(x0Var, h10, assetManager, f6, c1123a);
                    }
                } else {
                    if (str3 != null) {
                        it = it2;
                        c1624g = c1624g2;
                        ((List) hashMap5.computeIfAbsent(str3, new Ag.a(18))).add(c1611g);
                    } else {
                        c1624g = c1624g2;
                        it = it2;
                    }
                    C1611G c1611g2 = new C1611G(str, str2, j10.f23808j);
                    AbstractC1626h.j(x0Var, c1611g2, assetManager, f6, c1123a);
                    hashMap3.put(str, c1611g2);
                    if (str2 != null) {
                        ((List) hashMap4.computeIfAbsent(str2, new Ag.a(19))).add(c1611g2);
                    } else {
                        Ze.a aVar2 = j10.f23803e;
                        lc.f d7 = aVar2.f19315g.f19317b.d(c1611g2.f23779a);
                        aVar2.f19309a.add(d7);
                        aVar2.f19310b.f19316a.put(d7, aVar2);
                        hashMap2.put(str, new H(d7, c1611g2.f23783e));
                        hashMap.put(d7.a(), str);
                    }
                    if (str3 == null && (h6 = (H) hashMap2.remove(str)) != null && (aVar = j10.f23803e) != null) {
                        lc.f fVar2 = (lc.f) h6.f23789a.get();
                        if (fVar2 != null) {
                            Ze.b bVar = aVar.f19310b;
                            if (aVar.f19309a.remove(fVar2)) {
                                bVar.f19316a.remove(fVar2);
                                Ze.b.h(fVar2);
                            }
                        }
                        hashMap.remove(h6.f23790b);
                    }
                }
                it2 = it;
                c1624g2 = c1624g;
            }
        }
        C1624g c1624g3 = c1624g2;
        for (Map.Entry entry : hashMap5.entrySet()) {
            c1624g3.f((String) entry.getKey(), (List) entry.getValue());
        }
        for (Map.Entry entry2 : hashMap4.entrySet()) {
            c1624g3.b((String) entry2.getKey(), (List) entry2.getValue());
        }
        HashMap hashMap6 = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            String str4 = (String) it3.next();
            C1611G c1611g3 = (C1611G) hashMap3.get(str4);
            if (c1611g3 != null) {
                String str5 = c1611g3.f23781c;
                if (str5 != null) {
                    ((List) hashMap6.computeIfAbsent(str5, new Ag.a(17))).add(c1611g3);
                } else {
                    H h11 = (H) hashMap2.get(str4);
                    if (h11 != null) {
                        arrayList.add(h11);
                    }
                }
            }
        }
        for (Map.Entry entry3 : hashMap6.entrySet()) {
            c1624g3.f((String) entry3.getKey(), (List) entry3.getValue());
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            H h12 = (H) it4.next();
            Ze.a aVar3 = j10.f23803e;
            if (aVar3 != null && (fVar = (lc.f) h12.f23789a.get()) != null) {
                Ze.b bVar2 = aVar3.f19310b;
                if (aVar3.f19309a.remove(fVar)) {
                    bVar2.f19316a.remove(fVar);
                    Ze.b.h(fVar);
                }
            }
        }
        Iterator it5 = list3.iterator();
        while (it5.hasNext()) {
            String str6 = (String) it5.next();
            hashMap3.remove(str6);
            H h13 = (H) hashMap2.remove(str6);
            if (h13 != null) {
                hashMap.remove(h13.f23790b);
            }
        }
    }

    public final void C() {
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        Context context = this.f23962q;
        if (context.checkPermission("android.permission.ACCESS_FINE_LOCATION", myPid, myUid) != 0 && context.checkPermission("android.permission.ACCESS_COARSE_LOCATION", Process.myPid(), Process.myUid()) != 0) {
            Log.e("GoogleMapController", "Cannot enable MyLocation layer as location permissions are not granted");
            return;
        }
        C2914i0 c2914i0 = this.f23953f;
        boolean z5 = this.f23955h;
        c2914i0.getClass();
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Parcel H02 = gVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            gVar.J0(22, H02);
            io.flutter.plugin.platform.y m = this.f23953f.m();
            boolean z6 = this.f23956i;
            m.getClass();
            try {
                kc.c cVar = (kc.c) m.f47495b;
                Parcel H03 = cVar.H0();
                H03.writeInt(z6 ? 1 : 0);
                cVar.J0(3, H03);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        } catch (RemoteException e11) {
            throw new lc.i((Throwable) e11);
        }
    }

    public final void D(List list, List list2, List list3) {
        C1618d c1618d = this.u;
        c1618d.b(list);
        HashMap hashMap = c1618d.f23894a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            E0 e02 = (E0) it.next();
            M0 m02 = (M0) hashMap.get(e02.f23756a);
            if (m02 != null) {
                AbstractC1626h.k(e02, m02);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            M0 m03 = (M0) hashMap.remove((String) it2.next());
            if (m03 != null) {
                try {
                    ec.g gVar = (ec.g) m03.f23825a.f51373a;
                    gVar.J0(1, gVar.H0());
                    c1618d.f23895b.remove(m03.f23826b);
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
        }
    }

    public final void E(List list, List list2, List list3) {
        Q0 q02 = this.f23966v;
        q02.a(list);
        HashMap hashMap = q02.f23844a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            F0 f02 = (F0) it.next();
            O0 o02 = (O0) hashMap.get(f02.f23767a);
            if (o02 != null) {
                AbstractC1626h.l(f02, o02, q02.f23849f, q02.f23848e);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            O0 o03 = (O0) hashMap.remove((String) it2.next());
            if (o03 != null) {
                try {
                    ec.j jVar = (ec.j) o03.f23835a.f51374a;
                    jVar.J0(1, jVar.H0());
                    q02.f23845b.remove(o03.f23836b);
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
        }
    }

    public final void F(List list, List list2, List list3) {
        T0 t02;
        com.google.android.gms.auth.api.signin.internal.i iVar = this.f23969y;
        iVar.s(list);
        HashMap hashMap = (HashMap) iVar.f28677b;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            J0 j02 = (J0) it.next();
            T0 t03 = (T0) hashMap.get(j02.f23809a);
            if (t03 != null) {
                boolean z5 = j02.f23810b;
                lc.j jVar = t03.f23863a;
                jVar.getClass();
                try {
                    ec.m mVar = (ec.m) jVar.f51375a;
                    Parcel H02 = mVar.H0();
                    int i10 = ec.r.f44017a;
                    H02.writeInt(z5 ? 1 : 0);
                    mVar.J0(10, H02);
                    float f6 = (float) j02.f23811c;
                    lc.j jVar2 = t03.f23863a;
                    jVar2.getClass();
                    try {
                        ec.m mVar2 = (ec.m) jVar2.f51375a;
                        Parcel H03 = mVar2.H0();
                        H03.writeFloat(f6);
                        mVar2.J0(12, H03);
                        float f10 = j02.f23812d;
                        lc.j jVar3 = t03.f23863a;
                        jVar3.getClass();
                        try {
                            ec.m mVar3 = (ec.m) jVar3.f51375a;
                            Parcel H04 = mVar3.H0();
                            H04.writeFloat(f10);
                            mVar3.J0(4, H04);
                            boolean z6 = j02.f23813e;
                            lc.j jVar4 = t03.f23863a;
                            jVar4.getClass();
                            try {
                                ec.m mVar4 = (ec.m) jVar4.f51375a;
                                Parcel H05 = mVar4.H0();
                                int i11 = ec.r.f44017a;
                                H05.writeInt(z6 ? 1 : 0);
                                mVar4.J0(6, H05);
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        } catch (RemoteException e11) {
                            throw new lc.i((Throwable) e11);
                        }
                    } catch (RemoteException e12) {
                        throw new lc.i((Throwable) e12);
                    }
                } catch (RemoteException e13) {
                    throw new lc.i((Throwable) e13);
                }
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str != null && (t02 = (T0) hashMap.get(str)) != null) {
                lc.j jVar5 = t02.f23863a;
                jVar5.getClass();
                try {
                    ec.m mVar5 = (ec.m) jVar5.f51375a;
                    mVar5.J0(1, mVar5.H0());
                    hashMap.remove(str);
                } catch (RemoteException e14) {
                    throw new lc.i((Throwable) e14);
                }
            }
        }
    }

    @Override // jc.e
    public final void b(lc.f fVar) {
        String a2 = fVar.a();
        LatLng b7 = fVar.b();
        J j10 = this.f23964s;
        String str = (String) j10.f23801c.get(a2);
        if (str == null) {
            return;
        }
        C1658z c1658z = j10.f23802d;
        C1646r0 n = AbstractC1626h.n(b7);
        r rVar = new r(3);
        c1658z.getClass();
        String str2 = c1658z.f24096b;
        String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragEnd", str2.length() > 0 ? ".".concat(str2) : "");
        Sh.f fVar2 = c1658z.f24095a;
        Lazy lazy = C1658z.f24094c;
        new Em.X(fVar2, p10, AbstractC1046a.D(), null, 3).p(CollectionsKt.listOf(str, n), new bh.l(rVar, p10, 1));
    }

    @Override // jc.e
    public final void c(lc.f fVar) {
        String a2 = fVar.a();
        LatLng b7 = fVar.b();
        J j10 = this.f23964s;
        String str = (String) j10.f23801c.get(a2);
        if (str == null) {
            return;
        }
        C1658z c1658z = j10.f23802d;
        C1646r0 n = AbstractC1626h.n(b7);
        r rVar = new r(1);
        c1658z.getClass();
        String str2 = c1658z.f24096b;
        String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDrag", str2.length() > 0 ? ".".concat(str2) : "");
        Sh.f fVar2 = c1658z.f24095a;
        Lazy lazy = C1658z.f24094c;
        new Em.X(fVar2, p10, AbstractC1046a.D(), null, 3).p(CollectionsKt.listOf(str, n), new bh.l(rVar, p10, 5));
    }

    @Override // jc.d
    public final boolean d(lc.f fVar) {
        String a2 = fVar.a();
        J j10 = this.f23964s;
        String str = (String) j10.f23801c.get(a2);
        if (str == null) {
            return false;
        }
        return j10.b(str);
    }

    @Override // io.flutter.plugin.platform.h
    public final void dispose() {
        if (this.n) {
            return;
        }
        this.n = true;
        int i10 = this.f23948a;
        String num = Integer.toString(i10);
        InterfaceC1656x.f24066l0.getClass();
        Sh.f fVar = this.f23950c;
        C1655w.b(fVar, null, num);
        String num2 = Integer.toString(i10);
        InterfaceC1610F.f23766m0.getClass();
        C1609E.b(fVar, null, num2);
        v(null);
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 != null) {
            Ze.a aVar = this.f23936B;
            aVar.f19313e = null;
            aVar.f19314f = null;
            aVar.f19311c = null;
        }
        C1624g c1624g = this.f23965t;
        if (c2914i0 != null) {
            c1624g.f23912g = null;
            c1624g.d();
        }
        if (this.f23953f != null) {
            c1624g.f23913h = null;
            c1624g.d();
        }
        if (this.f23953f != null) {
            c1624g.f23914i = null;
        }
        jc.f fVar2 = this.f23952e;
        if (fVar2 != null) {
            fVar2.b();
            this.f23952e = null;
        }
        androidx.lifecycle.r rVar = ((C1640o) this.f23963r.f1509b).f24000a;
        if (rVar != null) {
            rVar.c(this);
        }
    }

    @Override // jc.e
    public final void e(lc.f fVar) {
        String a2 = fVar.a();
        LatLng b7 = fVar.b();
        J j10 = this.f23964s;
        String str = (String) j10.f23801c.get(a2);
        if (str == null) {
            return;
        }
        C1658z c1658z = j10.f23802d;
        C1646r0 n = AbstractC1626h.n(b7);
        r rVar = new r(5);
        c1658z.getClass();
        String str2 = c1658z.f24096b;
        String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragStart", str2.length() > 0 ? ".".concat(str2) : "");
        Sh.f fVar2 = c1658z.f24095a;
        Lazy lazy = C1658z.f24094c;
        new Em.X(fVar2, p10, AbstractC1046a.D(), null, 3).p(CollectionsKt.listOf(str, n), new bh.l(rVar, p10, 12));
    }

    @Override // ci.InterfaceC1638n
    public final void f(boolean z5) {
        this.f23951d.f30683k = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public final void g(LatLngBounds latLngBounds) {
        C2914i0 c2914i0 = this.f23953f;
        c2914i0.getClass();
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Parcel H02 = gVar.H0();
            ec.r.c(H02, latLngBounds);
            gVar.J0(95, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final View getView() {
        return this.f23952e;
    }

    @Override // ci.InterfaceC1638n
    public final void h(String str) {
        if (this.f23953f == null) {
            this.f23945K = str;
        } else {
            A(str);
        }
    }

    @Override // jc.b
    public final void i(lc.f fVar) {
        String a2 = fVar.a();
        J j10 = this.f23964s;
        String str = (String) j10.f23801c.get(a2);
        if (str == null) {
            return;
        }
        j10.f23802d.a(str, new r(4));
    }

    public final void j(V v10, Long l10) {
        if (this.f23953f == null) {
            throw new C1628i("GoogleMap uninitialized", "animateCamera called prior to map initialization", null);
        }
        io.flutter.plugin.platform.y b7 = AbstractC1626h.b(v10, this.f23960o);
        Ub.c cVar = (Ub.c) b7.f47495b;
        if (l10 == null) {
            C2914i0 c2914i0 = this.f23953f;
            c2914i0.getClass();
            try {
                Preconditions.checkNotNull(b7, "CameraUpdate must not be null.");
                kc.g gVar = (kc.g) c2914i0.f42131c;
                Parcel H02 = gVar.H0();
                ec.r.d(H02, cVar);
                gVar.J0(5, H02);
                return;
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
        C2914i0 c2914i02 = this.f23953f;
        int intValue = l10.intValue();
        c2914i02.getClass();
        try {
            Preconditions.checkNotNull(b7, "CameraUpdate must not be null.");
            kc.g gVar2 = (kc.g) c2914i02.f42131c;
            Parcel H03 = gVar2.H0();
            ec.r.d(H03, cVar);
            H03.writeInt(intValue);
            H03.writeStrongBinder(null);
            gVar2.J0(7, H03);
        } catch (RemoteException e11) {
            throw new lc.i((Throwable) e11);
        }
    }

    public final ArrayList l(String str) {
        C1624g c1624g = this.f23965t;
        We.c cVar = (We.c) c1624g.f23907b.get(str);
        if (cVar == null) {
            throw new C1628i("Invalid clusterManagerId", "getClusters called with invalid clusterManagerId:".concat(str), null);
        }
        Xe.d dVar = cVar.f18009d;
        Set c32 = dVar.f18325b.c3(c1624g.f23910e.k().f30692b);
        ArrayList arrayList = new ArrayList(c32.size());
        Iterator it = c32.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1626h.d(str, (We.a) it.next()));
        }
        return arrayList;
    }

    public final C1637m0 m(String str) {
        C1646r0 n;
        C1647s c1647s = this.f23970z;
        C1642p c1642p = (C1642p) c1647s.f24016a.get(str);
        lc.d dVar = c1642p == null ? null : c1642p.f24004a;
        if (dVar == null) {
            return null;
        }
        C1642p c1642p2 = (C1642p) c1647s.f24016a.get(str);
        boolean z5 = c1642p2 == null ? false : c1642p2.f24006c;
        C1648s0 c1648s0 = null;
        K k10 = new K(new P(new byte[]{0}, EnumC1650t0.f24028c, 1.0d, null, null));
        if (z5) {
            LatLngBounds a2 = dVar.a();
            C1648s0 c1648s02 = new C1648s0(AbstractC1626h.n(a2.f30726b), AbstractC1626h.n(a2.f30725a));
            n = null;
            c1648s0 = c1648s02;
        } else {
            n = AbstractC1626h.n(dVar.c());
        }
        InterfaceC3192A interfaceC3192A = dVar.f51367a;
        try {
            ec.y yVar = (ec.y) interfaceC3192A;
            Parcel G02 = yVar.G0(7, yVar.H0());
            float readFloat = G02.readFloat();
            G02.recycle();
            Double valueOf = Double.valueOf(readFloat);
            try {
                ec.y yVar2 = (ec.y) interfaceC3192A;
                Parcel G03 = yVar2.G0(8, yVar2.H0());
                float readFloat2 = G03.readFloat();
                G03.recycle();
                Double valueOf2 = Double.valueOf(readFloat2);
                LatLng c2 = dVar.c();
                LatLngBounds a10 = dVar.a();
                LatLng latLng = a10.f30726b;
                C1648s0 c1648s03 = c1648s0;
                double d7 = latLng.f30723a;
                LatLng latLng2 = a10.f30725a;
                double d8 = latLng2.f30723a;
                C1646r0 c1646r0 = n;
                double d10 = 1.0d - ((c2.f30723a - d8) / (d7 - d8));
                double d11 = latLng2.f30724b;
                double d12 = latLng.f30724b;
                double d13 = d11 <= d12 ? d12 - d11 : 360.0d - (d11 - d12);
                double d14 = c2.f30724b;
                if (d14 < d11) {
                    d14 += 360.0d;
                }
                C1633k0 c1633k0 = new C1633k0((d14 - d11) / d13, d10);
                try {
                    ec.y yVar3 = (ec.y) interfaceC3192A;
                    Parcel G04 = yVar3.G0(18, yVar3.H0());
                    float readFloat3 = G04.readFloat();
                    G04.recycle();
                    double d15 = readFloat3;
                    try {
                        ec.y yVar4 = (ec.y) interfaceC3192A;
                        Parcel G05 = yVar4.G0(12, yVar4.H0());
                        float readFloat4 = G05.readFloat();
                        G05.recycle();
                        double d16 = readFloat4;
                        try {
                            ec.y yVar5 = (ec.y) interfaceC3192A;
                            Parcel G06 = yVar5.G0(14, yVar5.H0());
                            float readFloat5 = G06.readFloat();
                            G06.recycle();
                            long j10 = (long) readFloat5;
                            try {
                                ec.y yVar6 = (ec.y) interfaceC3192A;
                                Parcel G07 = yVar6.G0(16, yVar6.H0());
                                int i10 = ec.r.f44017a;
                                boolean z6 = G07.readInt() != 0;
                                G07.recycle();
                                try {
                                    ec.y yVar7 = (ec.y) interfaceC3192A;
                                    Parcel G08 = yVar7.G0(23, yVar7.H0());
                                    boolean z10 = G08.readInt() != 0;
                                    G08.recycle();
                                    return new C1637m0(str, k10, c1646r0, c1648s03, valueOf, valueOf2, c1633k0, d15, d16, j10, z6, z10);
                                } catch (RemoteException e10) {
                                    throw new lc.i((Throwable) e10);
                                }
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        } catch (RemoteException e12) {
                            throw new lc.i((Throwable) e12);
                        }
                    } catch (RemoteException e13) {
                        throw new lc.i((Throwable) e13);
                    }
                } catch (RemoteException e14) {
                    throw new lc.i((Throwable) e14);
                }
            } catch (RemoteException e15) {
                throw new lc.i((Throwable) e15);
            }
        } catch (RemoteException e16) {
            throw new lc.i((Throwable) e16);
        }
    }

    public final C1646r0 n(D0 d02) {
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            throw new C1628i("GoogleMap uninitialized", "getLatLng called prior to map initialization", null);
        }
        io.flutter.plugin.platform.y l10 = c2914i0.l();
        Point point = new Point((int) d02.f23752a, (int) d02.f23753b);
        Preconditions.checkNotNull(point);
        try {
            kc.b bVar = (kc.b) l10.f47495b;
            Ub.c wrap = ObjectWrapper.wrap(point);
            Parcel H02 = bVar.H0();
            ec.r.d(H02, wrap);
            Parcel G02 = bVar.G0(1, H02);
            LatLng latLng = (LatLng) ec.r.a(G02, LatLng.CREATOR);
            G02.recycle();
            return AbstractC1626h.n(latLng);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public final D0 o(C1646r0 c1646r0) {
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            throw new C1628i("GoogleMap uninitialized", "getScreenCoordinate called prior to map initialization", null);
        }
        io.flutter.plugin.platform.y l10 = c2914i0.l();
        LatLng latLng = new LatLng(c1646r0.f24014a, c1646r0.f24015b);
        Preconditions.checkNotNull(latLng);
        try {
            kc.b bVar = (kc.b) l10.f47495b;
            Parcel H02 = bVar.H0();
            ec.r.c(H02, latLng);
            Parcel G02 = bVar.G0(2, H02);
            Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
            G02.recycle();
            Point point = (Point) ObjectWrapper.unwrap(G03);
            return new D0(point.x, point.y);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // jc.a
    public final void onCameraIdle() {
        this.f23965t.onCameraIdle();
        W4.p pVar = new W4.p(27);
        C1658z c1658z = this.f23949b;
        c1658z.getClass();
        String str = c1658z.f24096b;
        String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraIdle", str.length() > 0 ? ".".concat(str) : "");
        Sh.f fVar = c1658z.f24095a;
        Lazy lazy = C1658z.f24094c;
        new Em.X(fVar, p10, AbstractC1046a.D(), null, 3).p(null, new bh.l(pVar, p10, 11));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(InterfaceC1349x interfaceC1349x) {
        if (this.n) {
            return;
        }
        this.f23952e.a(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(InterfaceC1349x interfaceC1349x) {
        jc.f fVar;
        interfaceC1349x.getLifecycle().c(this);
        if (this.n || (fVar = this.f23952e) == null) {
            return;
        }
        fVar.b();
        this.f23952e = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(InterfaceC1349x interfaceC1349x) {
        if (this.n) {
            return;
        }
        this.f23952e.d();
    }

    @Override // Ph.b
    public final void onRestoreInstanceState(Bundle bundle) {
        if (this.n) {
            return;
        }
        this.f23952e.a(bundle);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC1349x interfaceC1349x) {
        if (this.n) {
            return;
        }
        this.f23952e.d();
    }

    @Override // Ph.b
    public final void onSaveInstanceState(Bundle bundle) {
        if (this.n) {
            return;
        }
        this.f23952e.f50018a.onSaveInstanceState(bundle);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC1349x interfaceC1349x) {
        if (this.n) {
            return;
        }
        this.f23952e.f50018a.onStart();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC1349x interfaceC1349x) {
        if (this.n) {
            return;
        }
        this.f23952e.f50018a.onStop();
    }

    public final I0 p(String str) {
        Parcel parcel;
        boolean z5;
        T0 t02 = (T0) ((HashMap) this.f23969y.f28677b).get(str);
        lc.j jVar = t02 == null ? null : t02.f23863a;
        if (jVar == null) {
            return null;
        }
        ec.o oVar = jVar.f51375a;
        try {
            ec.m mVar = (ec.m) oVar;
            Parcel G02 = mVar.G0(7, mVar.H0());
            int i10 = ec.r.f44017a;
            if (G02.readInt() != 0) {
                parcel = G02;
                z5 = true;
            } else {
                parcel = G02;
                z5 = false;
            }
            parcel.recycle();
            try {
                ec.m mVar2 = (ec.m) oVar;
                Parcel G03 = mVar2.G0(11, mVar2.H0());
                boolean z6 = G03.readInt() != 0;
                G03.recycle();
                try {
                    ec.m mVar3 = (ec.m) oVar;
                    Parcel G04 = mVar3.G0(13, mVar3.H0());
                    float readFloat = G04.readFloat();
                    G04.recycle();
                    double d7 = readFloat;
                    try {
                        ec.m mVar4 = (ec.m) oVar;
                        Parcel G05 = mVar4.G0(5, mVar4.H0());
                        float readFloat2 = G05.readFloat();
                        G05.recycle();
                        return new I0(z5, z6, d7, readFloat2);
                    } catch (RemoteException e10) {
                        throw new lc.i((Throwable) e10);
                    }
                } catch (RemoteException e11) {
                    throw new lc.i((Throwable) e11);
                }
            } catch (RemoteException e12) {
                throw new lc.i((Throwable) e12);
            }
        } catch (RemoteException e13) {
            throw new lc.i((Throwable) e13);
        }
    }

    public final C1648s0 q() {
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            throw new C1628i("GoogleMap uninitialized", "getVisibleRegion called prior to map initialization", null);
        }
        LatLngBounds latLngBounds = c2914i0.l().k().f30796e;
        return new C1648s0(AbstractC1626h.n(latLngBounds.f30726b), AbstractC1626h.n(latLngBounds.f30725a));
    }

    public final L0 r() {
        C2914i0 c2914i0 = this.f23953f;
        Objects.requireNonNull(c2914i0);
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Parcel G02 = gVar.G0(3, gVar.H0());
            float readFloat = G02.readFloat();
            G02.recycle();
            Double valueOf = Double.valueOf(readFloat);
            C2914i0 c2914i02 = this.f23953f;
            Objects.requireNonNull(c2914i02);
            try {
                kc.g gVar2 = (kc.g) c2914i02.f42131c;
                Parcel G03 = gVar2.G0(2, gVar2.H0());
                float readFloat2 = G03.readFloat();
                G03.recycle();
                return new L0(valueOf, Double.valueOf(readFloat2));
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        } catch (RemoteException e11) {
            throw new lc.i((Throwable) e11);
        }
    }

    public final void s(String str) {
        H h6 = (H) this.f23964s.f23800b.get(str);
        if (h6 == null) {
            throw new C1628i("Invalid markerId", "hideInfoWindow called with invalid markerId", null);
        }
        lc.f fVar = (lc.f) h6.f23789a.get();
        if (fVar == null) {
            return;
        }
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            c3196d.J0(12, c3196d.H0());
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setBuildingsEnabled(boolean z5) {
        this.m = z5;
    }

    @Override // ci.InterfaceC1638n
    public final void setCompassEnabled(boolean z5) {
        io.flutter.plugin.platform.y m = this.f23953f.m();
        m.getClass();
        try {
            kc.c cVar = (kc.c) m.f47495b;
            Parcel H02 = cVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            cVar.J0(2, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setIndoorEnabled(boolean z5) {
        this.f23958k = z5;
    }

    @Override // ci.InterfaceC1638n
    public final void setMapToolbarEnabled(boolean z5) {
        io.flutter.plugin.platform.y m = this.f23953f.m();
        m.getClass();
        try {
            kc.c cVar = (kc.c) m.f47495b;
            Parcel H02 = cVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            cVar.J0(18, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setMapType(int i10) {
        C2914i0 c2914i0 = this.f23953f;
        c2914i0.getClass();
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Parcel H02 = gVar.H0();
            H02.writeInt(i10);
            gVar.J0(16, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setMinMaxZoomPreference(Float f6, Float f10) {
        C2914i0 c2914i0 = this.f23953f;
        c2914i0.getClass();
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            gVar.J0(94, gVar.H0());
            if (f6 != null) {
                C2914i0 c2914i02 = this.f23953f;
                float floatValue = f6.floatValue();
                c2914i02.getClass();
                try {
                    kc.g gVar2 = (kc.g) c2914i02.f42131c;
                    Parcel H02 = gVar2.H0();
                    H02.writeFloat(floatValue);
                    gVar2.J0(92, H02);
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
            if (f10 != null) {
                C2914i0 c2914i03 = this.f23953f;
                float floatValue2 = f10.floatValue();
                c2914i03.getClass();
                try {
                    kc.g gVar3 = (kc.g) c2914i03.f42131c;
                    Parcel H03 = gVar3.H0();
                    H03.writeFloat(floatValue2);
                    gVar3.J0(93, H03);
                } catch (RemoteException e11) {
                    throw new lc.i((Throwable) e11);
                }
            }
        } catch (RemoteException e12) {
            throw new lc.i((Throwable) e12);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setMyLocationButtonEnabled(boolean z5) {
        if (this.f23956i == z5) {
            return;
        }
        this.f23956i = z5;
        if (this.f23953f != null) {
            C();
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setMyLocationEnabled(boolean z5) {
        if (this.f23955h == z5) {
            return;
        }
        this.f23955h = z5;
        if (this.f23953f != null) {
            C();
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setPadding(float f6, float f10, float f11, float f12) {
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            ArrayList arrayList = this.f23947M;
            if (arrayList == null) {
                this.f23947M = new ArrayList();
            } else {
                arrayList.clear();
            }
            this.f23947M.add(Float.valueOf(f6));
            this.f23947M.add(Float.valueOf(f10));
            this.f23947M.add(Float.valueOf(f11));
            this.f23947M.add(Float.valueOf(f12));
            return;
        }
        float f13 = this.f23960o;
        int i10 = (int) (f10 * f13);
        int i11 = (int) (f6 * f13);
        int i12 = (int) (f12 * f13);
        int i13 = (int) (f11 * f13);
        try {
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Parcel H02 = gVar.H0();
            H02.writeInt(i10);
            H02.writeInt(i11);
            H02.writeInt(i12);
            H02.writeInt(i13);
            gVar.J0(39, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setRotateGesturesEnabled(boolean z5) {
        io.flutter.plugin.platform.y m = this.f23953f.m();
        m.getClass();
        try {
            kc.c cVar = (kc.c) m.f47495b;
            Parcel H02 = cVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            cVar.J0(7, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setScrollGesturesEnabled(boolean z5) {
        io.flutter.plugin.platform.y m = this.f23953f.m();
        m.getClass();
        try {
            kc.c cVar = (kc.c) m.f47495b;
            Parcel H02 = cVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            cVar.J0(4, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setTiltGesturesEnabled(boolean z5) {
        io.flutter.plugin.platform.y m = this.f23953f.m();
        m.getClass();
        try {
            kc.c cVar = (kc.c) m.f47495b;
            Parcel H02 = cVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            cVar.J0(6, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setTrackCameraPosition(boolean z5) {
        this.f23954g = z5;
    }

    @Override // ci.InterfaceC1638n
    public final void setTrafficEnabled(boolean z5) {
        this.f23959l = z5;
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            return;
        }
        c2914i0.s(z5);
    }

    @Override // ci.InterfaceC1638n
    public final void setZoomControlsEnabled(boolean z5) {
        if (this.f23957j == z5) {
            return;
        }
        this.f23957j = z5;
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 != null) {
            io.flutter.plugin.platform.y m = c2914i0.m();
            m.getClass();
            try {
                kc.c cVar = (kc.c) m.f47495b;
                Parcel H02 = cVar.H0();
                int i10 = ec.r.f44017a;
                H02.writeInt(z5 ? 1 : 0);
                cVar.J0(1, H02);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
    }

    @Override // ci.InterfaceC1638n
    public final void setZoomGesturesEnabled(boolean z5) {
        io.flutter.plugin.platform.y m = this.f23953f.m();
        m.getClass();
        try {
            kc.c cVar = (kc.c) m.f47495b;
            Parcel H02 = cVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            cVar.J0(5, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public final boolean t() {
        C2914i0 c2914i0 = this.f23953f;
        InterfaceC3195c interfaceC3195c = null;
        if (c2914i0 == null) {
            throw new C1628i("GoogleMap uninitialized", "isAdvancedMarkersAvailable() called prior to map initialization", null);
        }
        if (((io.flutter.plugin.platform.y) c2914i0.f42130b) == null) {
            try {
                kc.g gVar = (kc.g) c2914i0.f42131c;
                Parcel G02 = gVar.G0(109, gVar.H0());
                IBinder readStrongBinder = G02.readStrongBinder();
                int i10 = AbstractBinderC3194b.f44013b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMapCapabilitiesDelegate");
                    interfaceC3195c = queryLocalInterface instanceof InterfaceC3195c ? (InterfaceC3195c) queryLocalInterface : new C3193a(readStrongBinder, "com.google.android.gms.maps.model.internal.IMapCapabilitiesDelegate", 3);
                }
                G02.recycle();
                c2914i0.f42130b = new io.flutter.plugin.platform.y(interfaceC3195c);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
        io.flutter.plugin.platform.y yVar = (io.flutter.plugin.platform.y) c2914i0.f42130b;
        yVar.getClass();
        try {
            C3193a c3193a = (C3193a) ((InterfaceC3195c) yVar.f47495b);
            boolean z5 = true;
            Parcel G03 = c3193a.G0(1, c3193a.H0());
            int i11 = ec.r.f44017a;
            if (G03.readInt() == 0) {
                z5 = false;
            }
            G03.recycle();
            return z5;
        } catch (RemoteException e11) {
            throw new lc.i((Throwable) e11);
        }
    }

    public final void u(V v10) {
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            throw new C1628i("GoogleMap uninitialized", "moveCamera called prior to map initialization", null);
        }
        io.flutter.plugin.platform.y b7 = AbstractC1626h.b(v10, this.f23960o);
        try {
            Preconditions.checkNotNull(b7, "CameraUpdate must not be null.");
            kc.g gVar = (kc.g) c2914i0.f42131c;
            Ub.c cVar = (Ub.c) b7.f47495b;
            Parcel H02 = gVar.H0();
            ec.r.d(H02, cVar);
            gVar.J0(4, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public final void v(C1632k c1632k) {
        C2914i0 c2914i0 = this.f23953f;
        if (c2914i0 == null) {
            return;
        }
        kc.g gVar = (kc.g) c2914i0.f42131c;
        try {
            if (c1632k == null) {
                Parcel H02 = gVar.H0();
                ec.r.d(H02, null);
                gVar.J0(96, H02);
            } else {
                jc.i iVar = new jc.i(c2914i0, c1632k, 6);
                Parcel H03 = gVar.H0();
                ec.r.d(H03, iVar);
                gVar.J0(96, H03);
            }
            C2914i0 c2914i02 = this.f23953f;
            kc.g gVar2 = (kc.g) c2914i02.f42131c;
            try {
                if (c1632k == null) {
                    Parcel H04 = gVar2.H0();
                    ec.r.d(H04, null);
                    gVar2.J0(97, H04);
                } else {
                    jc.i iVar2 = new jc.i(c2914i02, c1632k, 7);
                    Parcel H05 = gVar2.H0();
                    ec.r.d(H05, iVar2);
                    gVar2.J0(97, H05);
                }
                C2914i0 c2914i03 = this.f23953f;
                kc.g gVar3 = (kc.g) c2914i03.f42131c;
                try {
                    if (c1632k == null) {
                        Parcel H06 = gVar3.H0();
                        ec.r.d(H06, null);
                        gVar3.J0(99, H06);
                    } else {
                        jc.h hVar = new jc.h(c2914i03, c1632k);
                        Parcel H07 = gVar3.H0();
                        ec.r.d(H07, hVar);
                        gVar3.J0(99, H07);
                    }
                    C2914i0 c2914i04 = this.f23953f;
                    kc.g gVar4 = (kc.g) c2914i04.f42131c;
                    try {
                        if (c1632k == null) {
                            Parcel H08 = gVar4.H0();
                            ec.r.d(H08, null);
                            gVar4.J0(85, H08);
                        } else {
                            jc.i iVar3 = new jc.i(c2914i04, c1632k, 4);
                            Parcel H09 = gVar4.H0();
                            ec.r.d(H09, iVar3);
                            gVar4.J0(85, H09);
                        }
                        C2914i0 c2914i05 = this.f23953f;
                        kc.g gVar5 = (kc.g) c2914i05.f42131c;
                        try {
                            if (c1632k == null) {
                                Parcel H010 = gVar5.H0();
                                ec.r.d(H010, null);
                                gVar5.J0(87, H010);
                            } else {
                                jc.i iVar4 = new jc.i(c2914i05, c1632k, 5);
                                Parcel H011 = gVar5.H0();
                                ec.r.d(H011, iVar4);
                                gVar5.J0(87, H011);
                            }
                            C2914i0 c2914i06 = this.f23953f;
                            kc.g gVar6 = (kc.g) c2914i06.f42131c;
                            try {
                                if (c1632k == null) {
                                    Parcel H012 = gVar6.H0();
                                    ec.r.d(H012, null);
                                    gVar6.J0(89, H012);
                                } else {
                                    jc.i iVar5 = new jc.i(c2914i06, c1632k, 3);
                                    Parcel H013 = gVar6.H0();
                                    ec.r.d(H013, iVar5);
                                    gVar6.J0(89, H013);
                                }
                                C2914i0 c2914i07 = this.f23953f;
                                kc.g gVar7 = (kc.g) c2914i07.f42131c;
                                try {
                                    if (c1632k == null) {
                                        Parcel H014 = gVar7.H0();
                                        ec.r.d(H014, null);
                                        gVar7.J0(28, H014);
                                    } else {
                                        jc.i iVar6 = new jc.i(c2914i07, c1632k, 8);
                                        Parcel H015 = gVar7.H0();
                                        ec.r.d(H015, iVar6);
                                        gVar7.J0(28, H015);
                                    }
                                    C2914i0 c2914i08 = this.f23953f;
                                    kc.g gVar8 = (kc.g) c2914i08.f42131c;
                                    try {
                                        if (c1632k == null) {
                                            Parcel H016 = gVar8.H0();
                                            ec.r.d(H016, null);
                                            gVar8.J0(29, H016);
                                        } else {
                                            jc.i iVar7 = new jc.i(c2914i08, c1632k, 0);
                                            Parcel H017 = gVar8.H0();
                                            ec.r.d(H017, iVar7);
                                            gVar8.J0(29, H017);
                                        }
                                        C2914i0 c2914i09 = this.f23953f;
                                        kc.g gVar9 = (kc.g) c2914i09.f42131c;
                                        try {
                                            if (c1632k == null) {
                                                Parcel H018 = gVar9.H0();
                                                ec.r.d(H018, null);
                                                gVar9.J0(83, H018);
                                            } else {
                                                jc.i iVar8 = new jc.i(c2914i09, c1632k, 2);
                                                Parcel H019 = gVar9.H0();
                                                ec.r.d(H019, iVar8);
                                                gVar9.J0(83, H019);
                                            }
                                        } catch (RemoteException e10) {
                                            throw new lc.i((Throwable) e10);
                                        }
                                    } catch (RemoteException e11) {
                                        throw new lc.i((Throwable) e11);
                                    }
                                } catch (RemoteException e12) {
                                    throw new lc.i((Throwable) e12);
                                }
                            } catch (RemoteException e13) {
                                throw new lc.i((Throwable) e13);
                            }
                        } catch (RemoteException e14) {
                            throw new lc.i((Throwable) e14);
                        }
                    } catch (RemoteException e15) {
                        throw new lc.i((Throwable) e15);
                    }
                } catch (RemoteException e16) {
                    throw new lc.i((Throwable) e16);
                }
            } catch (RemoteException e17) {
                throw new lc.i((Throwable) e17);
            }
        } catch (RemoteException e18) {
            throw new lc.i((Throwable) e18);
        }
    }

    public final void w(List list, List list2, List list3) {
        C1618d c1618d = this.f23967w;
        c1618d.a(list);
        HashMap hashMap = c1618d.f23894a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C1625g0 c1625g0 = (C1625g0) it.next();
            C1614b c1614b = (C1614b) hashMap.get(c1625g0.f23923i);
            if (c1614b != null) {
                AbstractC1626h.f(c1625g0, c1614b);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            C1614b c1614b2 = (C1614b) hashMap.remove((String) it2.next());
            if (c1614b2 != null) {
                try {
                    ec.v vVar = (ec.v) c1614b2.f23888a.f51366a;
                    vVar.J0(1, vVar.H0());
                    c1618d.f23895b.remove(c1614b2.f23889b);
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
        }
    }

    public final void x(List list, List list2) {
        C1624g c1624g = this.f23965t;
        c1624g.a(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            We.c cVar = (We.c) c1624g.f23907b.remove((String) it.next());
            if (cVar != null) {
                C1624g.c(cVar, null, null, null);
                Xe.d dVar = cVar.f18009d;
                ((ReentrantReadWriteLock) dVar.f1059a).writeLock().lock();
                try {
                    dVar.b3();
                    dVar.J2();
                    cVar.a();
                } catch (Throwable th2) {
                    dVar.J2();
                    throw th2;
                }
            }
        }
    }

    public final void y(List list, List list2, List list3) {
        C1647s c1647s = this.f23970z;
        c1647s.a(list);
        HashMap hashMap = c1647s.f24016a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C1637m0 c1637m0 = (C1637m0) it.next();
            C1642p c1642p = (C1642p) hashMap.get(c1637m0.f23982a);
            if (c1642p != null) {
                AbstractC1626h.g(c1637m0, c1642p, c1647s.f24020e, c1647s.f24021f, c1647s.f24022g);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C1642p c1642p2 = (C1642p) hashMap.get(str);
            if (c1642p2 != null) {
                try {
                    ec.y yVar = (ec.y) c1642p2.f24004a.f51367a;
                    yVar.J0(1, yVar.H0());
                    hashMap.remove(str);
                    c1647s.f24017b.remove(c1642p2.f24005b);
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
        }
    }

    public final void z(List list, List list2, List list3) {
        Ze.b bVar = this.f23968x;
        bVar.f(list);
        HashMap hashMap = bVar.f19316a;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C1639n0 c1639n0 = (C1639n0) it.next();
            C1649t c1649t = (C1649t) hashMap.get(c1639n0.f23994a);
            if (c1649t != null) {
                AbstractC1626h.h(c1639n0, c1649t);
                lc.j jVar = c1649t.f24026b;
                jVar.getClass();
                try {
                    ec.m mVar = (ec.m) jVar.f51375a;
                    mVar.J0(2, mVar.H0());
                } catch (RemoteException e10) {
                    throw new lc.i((Throwable) e10);
                }
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C1649t c1649t2 = (C1649t) hashMap.remove(str);
            if (c1649t2 != null) {
                lc.j jVar2 = c1649t2.f24026b;
                jVar2.getClass();
                try {
                    ec.m mVar2 = (ec.m) jVar2.f51375a;
                    mVar2.J0(1, mVar2.H0());
                    hashMap.remove(str);
                } catch (RemoteException e11) {
                    throw new lc.i((Throwable) e11);
                }
            }
        }
    }
}
