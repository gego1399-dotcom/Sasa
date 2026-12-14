package de;

import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import ee.AbstractC3206d;
import fe.InterfaceC3305b;
import ge.InterfaceC3372a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class F {

    /* renamed from: b, reason: collision with root package name */
    public final M f42341b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f42342c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f42343d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f42344e;

    /* renamed from: f, reason: collision with root package name */
    public final C2963n f42345f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3305b f42346g;

    /* renamed from: h, reason: collision with root package name */
    public final C2914i0 f42347h;

    /* renamed from: i, reason: collision with root package name */
    public long f42348i = 1;

    /* renamed from: a, reason: collision with root package name */
    public ge.d f42340a = ge.d.f45320d;

    public F(C2954e c2954e, InterfaceC3305b interfaceC3305b, C2963n c2963n) {
        M m = new M();
        m.f42361a = C2951b.f42369b;
        m.f42362b = new ArrayList();
        m.f42363c = -1L;
        this.f42341b = m;
        this.f42342c = new HashMap();
        this.f42343d = new HashMap();
        this.f42344e = new HashSet();
        this.f42345f = c2963n;
        this.f42346g = interfaceC3305b;
        this.f42347h = c2954e.b("SyncTree");
    }

    public static ArrayList a(F f6, AbstractC3206d abstractC3206d) {
        ge.d dVar = f6.f42340a;
        M m = f6.f42341b;
        C2957h c2957h = C2957h.f42393d;
        m.getClass();
        return f6.f(abstractC3206d, dVar, null, new I7(c2957h, m));
    }

    public static ArrayList b(F f6, ie.g gVar, AbstractC3206d abstractC3206d) {
        f6.getClass();
        C2957h c2957h = gVar.f47157a;
        v vVar = (v) f6.f42340a.s(c2957h);
        ge.k.b("Missing sync point for query tag that we're tracking", vVar != null);
        M m = f6.f42341b;
        m.getClass();
        return vVar.a(abstractC3206d, new I7(c2957h, m), null);
    }

    public static void j(ge.d dVar, ArrayList arrayList) {
        v vVar = (v) dVar.f45321a;
        if (vVar != null && vVar.g()) {
            arrayList.add(vVar.d());
            return;
        }
        if (vVar != null) {
            arrayList.addAll(vVar.e());
        }
        Iterator it = dVar.f45322b.iterator();
        while (it.hasNext()) {
            j((ge.d) ((Map.Entry) it.next()).getValue(), arrayList);
        }
    }

    public static ie.g k(ie.g gVar) {
        return (!gVar.f47158b.h() || gVar.c()) ? gVar : ie.g.a(gVar.f47157a);
    }

    public final List c(long j10, boolean z5, boolean z6, InterfaceC3372a interfaceC3372a) {
        return (List) this.f42346g.c(new C(this, z6, j10, z5, interfaceC3372a));
    }

    public final List d(AbstractC2955f abstractC2955f, boolean z5) {
        return (List) this.f42346g.c(new z(this, abstractC2955f, z5));
    }

    public final ArrayList e(AbstractC3206d abstractC3206d, ge.d dVar, le.r rVar, I7 i72) {
        v vVar = (v) dVar.f45321a;
        if (rVar == null && vVar != null) {
            rVar = vVar.c(C2957h.f42393d);
        }
        le.r rVar2 = rVar;
        ArrayList arrayList = new ArrayList();
        dVar.f45322b.x(new B(this, rVar2, i72, abstractC3206d, arrayList));
        if (vVar != null) {
            arrayList.addAll(vVar.a(abstractC3206d, i72, rVar2));
        }
        return arrayList;
    }

    public final ArrayList f(AbstractC3206d abstractC3206d, ge.d dVar, le.r rVar, I7 i72) {
        C2957h c2957h = abstractC3206d.f44071c;
        if (c2957h.isEmpty()) {
            return e(abstractC3206d, dVar, rVar, i72);
        }
        v vVar = (v) dVar.f45321a;
        if (rVar == null && vVar != null) {
            rVar = vVar.c(C2957h.f42393d);
        }
        ArrayList arrayList = new ArrayList();
        le.c x10 = c2957h.x();
        AbstractC3206d a2 = abstractC3206d.a(x10);
        ge.d dVar2 = (ge.d) dVar.f45322b.n(x10);
        if (dVar2 != null && a2 != null) {
            arrayList.addAll(f(a2, dVar2, rVar != null ? rVar.B0(x10) : null, new I7(((C2957h) i72.f31782a).r(x10), (M) i72.f31783b)));
        }
        if (vVar != null) {
            arrayList.addAll(vVar.a(abstractC3206d, i72, rVar));
        }
        return arrayList;
    }

    public final List g(C2957h c2957h, le.r rVar) {
        return (List) this.f42346g.c(new D(this, c2957h, rVar));
    }

    public final List h(C2957h c2957h, le.r rVar, le.r rVar2, long j10, boolean z5) {
        ge.k.b("We shouldn't be persisting non-visible writes.", true);
        return (List) this.f42346g.c(new Od.j(this, z5, c2957h, rVar, j10, rVar2, 1));
    }

    public final le.r i(C2957h c2957h, ArrayList arrayList) {
        ge.d dVar = this.f42340a;
        C2957h c2957h2 = C2957h.f42393d;
        le.r rVar = null;
        C2957h c2957h3 = c2957h;
        do {
            le.c x10 = c2957h3.x();
            c2957h3 = c2957h3.A();
            c2957h2 = c2957h2.r(x10);
            C2957h z5 = C2957h.z(c2957h2, c2957h);
            dVar = x10 != null ? dVar.t(x10) : ge.d.f45320d;
            v vVar = (v) dVar.f45321a;
            if (vVar != null) {
                rVar = vVar.c(z5);
            }
            if (c2957h3.isEmpty()) {
                break;
            }
        } while (rVar == null);
        return this.f42341b.a(c2957h, rVar, arrayList, true);
    }

    public final List l(ie.g gVar, AbstractC2955f abstractC2955f, Yd.c cVar, boolean z5) {
        return (List) this.f42346g.c(new CallableC2949A(this, gVar, abstractC2955f, cVar, z5));
    }

    public final G m(ie.g gVar) {
        return (G) this.f42343d.get(gVar);
    }
}
