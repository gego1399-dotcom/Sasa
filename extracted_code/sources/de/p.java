package de;

import android.os.Handler;
import com.google.android.gms.internal.identity.C2111q;
import com.google.firebase.messaging.C2637g;
import dc.C2912h0;
import dc.C2914i0;
import dc.RunnableC2926o0;
import fe.C3304a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final q f42427a;

    /* renamed from: b, reason: collision with root package name */
    public final C3304a f42428b;

    /* renamed from: c, reason: collision with root package name */
    public be.s f42429c;

    /* renamed from: d, reason: collision with root package name */
    public C2111q f42430d;

    /* renamed from: e, reason: collision with root package name */
    public u f42431e;

    /* renamed from: f, reason: collision with root package name */
    public C2637g f42432f;

    /* renamed from: g, reason: collision with root package name */
    public final C2912h0 f42433g;

    /* renamed from: h, reason: collision with root package name */
    public final C2954e f42434h;

    /* renamed from: i, reason: collision with root package name */
    public final C2914i0 f42435i;

    /* renamed from: j, reason: collision with root package name */
    public final C2914i0 f42436j;

    /* renamed from: k, reason: collision with root package name */
    public final C2914i0 f42437k;

    /* renamed from: l, reason: collision with root package name */
    public long f42438l;
    public F m;
    public F n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f42439o;

    /* renamed from: p, reason: collision with root package name */
    public long f42440p;

    public p(C2954e c2954e, q qVar) {
        new C2960k(18);
        C3304a c3304a = new C3304a();
        c3304a.f44676a = 0L;
        this.f42428b = c3304a;
        this.f42438l = 1L;
        this.f42439o = false;
        this.f42440p = 0L;
        this.f42427a = qVar;
        this.f42434h = c2954e;
        this.f42435i = c2954e.b("RepoOperation");
        this.f42436j = c2954e.b("Transaction");
        this.f42437k = c2954e.b("DataOperation");
        this.f42433g = new C2912h0(c2954e);
        q(new RunnableC2962m(this, 0));
    }

    public static Yd.c c(String str, String str2) {
        if (str != null) {
            return Yd.c.b(str, str2);
        }
        return null;
    }

    public static void d(p pVar, String str, C2957h c2957h, Yd.c cVar) {
        int i10;
        pVar.getClass();
        if (cVar == null || (i10 = cVar.f18720a) == -1 || i10 == -25) {
            return;
        }
        C2914i0 c2914i0 = pVar.f42435i;
        StringBuilder o3 = j0.f.o(str, " at ");
        o3.append(c2957h.toString());
        o3.append(" failed: ");
        o3.append(cVar.toString());
        c2914i0.x(o3.toString());
    }

    public static void e(p pVar, long j10, C2957h c2957h, Yd.c cVar) {
        pVar.getClass();
        if (cVar == null || cVar.f18720a != -25) {
            List c2 = pVar.n.c(j10, !(cVar == null), true, pVar.f42428b);
            if (c2.size() > 0) {
                pVar.p(c2957h);
            }
            pVar.m(c2);
        }
    }

    public static void g(ArrayList arrayList, C2637g c2637g) {
        List list = (List) ((ge.i) c2637g.f33120d).f45329b;
        if (list != null) {
            arrayList.addAll(list);
        }
        for (Object obj : ((ge.i) c2637g.f33120d).f45328a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            g(arrayList, new C2637g((le.c) entry.getKey(), c2637g, (ge.i) entry.getValue(), 5));
        }
    }

    public static ArrayList h(C2637g c2637g) {
        ArrayList arrayList = new ArrayList();
        g(arrayList, c2637g);
        Collections.sort(arrayList);
        return arrayList;
    }

    public final C2957h a(C2957h c2957h, int i10) {
        C2957h l10 = j(c2957h).l();
        if (this.f42436j.p()) {
            this.f42435i.i("Aborting transactions for path: " + c2957h + ". Affected: " + l10, null, new Object[0]);
        }
        C2637g s6 = this.f42432f.s(c2957h);
        for (C2637g c2637g = (C2637g) s6.f33119c; c2637g != null; c2637g = (C2637g) c2637g.f33119c) {
            b(c2637g, i10);
        }
        b(s6, i10);
        C3.h hVar = new C3.h(i10, 8, this);
        for (Object obj : ((ge.i) s6.f33120d).f45328a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            new C2637g((le.c) entry.getKey(), s6, (ge.i) entry.getValue(), 5).i(hVar, true);
        }
        return l10;
    }

    public final void b(C2637g c2637g, int i10) {
        Yd.c cVar;
        ge.i iVar = (ge.i) c2637g.f33120d;
        List list = (List) iVar.f45329b;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            int i11 = -9;
            if (i10 == -9) {
                cVar = Yd.c.b("overriddenBySet", null);
            } else {
                ge.k.b("Unknown transaction abort reason: " + i10, i10 == -25);
                HashMap hashMap = Yd.c.f18718d;
                if (!hashMap.containsKey(-25)) {
                    throw new IllegalArgumentException("Invalid Firebase Database error code: -25");
                }
                cVar = new Yd.c(-25, (String) hashMap.get(-25));
            }
            int i12 = -1;
            int i13 = 0;
            while (i13 < list.size()) {
                o oVar = (o) list.get(i13);
                int i14 = oVar.f42419d;
                if (i14 != 5) {
                    if (i14 == 3) {
                        ge.k.c(i12 == i13 + (-1));
                        oVar.f42419d = 5;
                        oVar.f42422g = cVar;
                        i12 = i13;
                    } else {
                        ge.k.c(i14 == 2);
                        o(new J(this, oVar.f42418c, ie.g.a(oVar.f42416a)));
                        if (i10 == i11) {
                            arrayList.addAll(this.n.c(oVar.f42423h, true, false, this.f42428b));
                        } else {
                            ge.k.b("Unknown transaction abort reason: " + i10, i10 == -25);
                        }
                        arrayList2.add(new RunnableC2926o0(4, oVar, cVar, false));
                    }
                }
                i13++;
                i11 = -9;
            }
            if (i12 == -1) {
                iVar.f45329b = null;
                c2637g.t();
            } else {
                iVar.f45329b = list.subList(0, i12 + 1);
                c2637g.t();
            }
            m(arrayList);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                l((Runnable) it.next());
            }
        }
    }

    public final void f(AbstractC2955f abstractC2955f) {
        le.c x10 = abstractC2955f.e().f47157a.x();
        m((x10 == null || !x10.equals(AbstractC2952c.f42371a)) ? this.n.d(abstractC2955f, false) : this.m.d(abstractC2955f, false));
    }

    public final void i(ge.j jVar, Yd.c cVar, C2957h c2957h) {
        if (jVar != null) {
            le.c w6 = c2957h.w();
            l(new RunnableC2926o0(jVar, cVar, (w6 == null || !w6.equals(le.c.f51391d)) ? new Yd.f(this, c2957h) : new Yd.f(this, c2957h.y())));
        }
    }

    public final C2637g j(C2957h c2957h) {
        C2637g c2637g = this.f42432f;
        while (!c2957h.isEmpty() && ((ge.i) c2637g.f33120d).f45329b == null) {
            c2637g = c2637g.s(new C2957h(c2957h.x()));
            c2957h = c2957h.A();
        }
        return c2637g;
    }

    public final void k(ie.g gVar, boolean z5, boolean z6) {
        C2957h c2957h = gVar.f47157a;
        ge.k.c(c2957h.isEmpty() || !c2957h.x().equals(AbstractC2952c.f42371a));
        F f6 = this.n;
        HashSet hashSet = f6.f42344e;
        if (z5 && !hashSet.contains(gVar)) {
            f6.d(new E(gVar), z6);
            hashSet.add(gVar);
        } else {
            if (z5 || !hashSet.contains(gVar)) {
                return;
            }
            E e10 = new E(gVar);
            f6.l(e10.f42339d, e10, null, z6);
            hashSet.remove(gVar);
        }
    }

    public final void l(Runnable runnable) {
        ((Handler) this.f42434h.f42379b.f17407b).post(runnable);
    }

    public final void m(List list) {
        if (list.isEmpty()) {
            return;
        }
        C2912h0 c2912h0 = this.f42433g;
        C2914i0 c2914i0 = (C2914i0) c2912h0.f42120c;
        if (c2914i0.p()) {
            c2914i0.i("Raising " + list.size() + " event(s)", null, new Object[0]);
        }
        ArrayList arrayList = new ArrayList(list);
        ((Handler) ((W2.o) c2912h0.f42119b).f17407b).post(new RunnableC2926o0(8, c2912h0, arrayList));
    }

    public final void n(C2637g c2637g) {
        ge.i iVar = (ge.i) c2637g.f33120d;
        ge.i iVar2 = (ge.i) c2637g.f33120d;
        List list = (List) iVar.f45329b;
        if (list != null) {
            int i10 = 0;
            while (i10 < list.size()) {
                if (((o) list.get(i10)).f42419d == 4) {
                    list.remove(i10);
                } else {
                    i10++;
                }
            }
            if (list.size() > 0) {
                iVar2.f45329b = list;
                c2637g.t();
            } else {
                iVar2.f45329b = null;
                c2637g.t();
            }
        }
        for (Object obj : iVar2.f45328a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            n(new C2637g((le.c) entry.getKey(), c2637g, (ge.i) entry.getValue(), 5));
        }
    }

    public final void o(AbstractC2955f abstractC2955f) {
        List l10;
        if (AbstractC2952c.f42371a.equals(abstractC2955f.e().f47157a.x())) {
            F f6 = this.m;
            f6.getClass();
            l10 = f6.l(abstractC2955f.e(), abstractC2955f, null, false);
        } else {
            F f10 = this.n;
            f10.getClass();
            l10 = f10.l(abstractC2955f.e(), abstractC2955f, null, false);
        }
        m(l10);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x016d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final de.C2957h p(de.C2957h r27) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: de.p.p(de.h):de.h");
    }

    public final void q(Runnable runnable) {
        ((ge.b) this.f42434h.f42382e.f56856b).execute(runnable);
    }

    public final void r(C2637g c2637g) {
        ge.i iVar = (ge.i) c2637g.f33120d;
        if (((List) iVar.f45329b) == null) {
            if (iVar.f45328a.isEmpty()) {
                return;
            }
            for (Object obj : ((ge.i) c2637g.f33120d).f45328a.entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                r(new C2637g((le.c) entry.getKey(), c2637g, (ge.i) entry.getValue(), 5));
            }
            return;
        }
        ArrayList h6 = h(c2637g);
        ge.k.c(h6.size() > 0);
        Boolean bool = Boolean.TRUE;
        Iterator it = h6.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((o) it.next()).f42419d != 2) {
                    bool = Boolean.FALSE;
                    break;
                }
            } else {
                break;
            }
        }
        if (bool.booleanValue()) {
            C2957h l10 = c2637g.l();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = h6.iterator();
            while (it2.hasNext()) {
                arrayList.add(Long.valueOf(((o) it2.next()).f42423h));
            }
            le.r i10 = this.n.i(l10, arrayList);
            if (i10 == null) {
                i10 = le.j.f51404e;
            }
            String g02 = i10.g0();
            Iterator it3 = h6.iterator();
            while (it3.hasNext()) {
                o oVar = (o) it3.next();
                ge.k.c(oVar.f42419d == 2);
                oVar.f42419d = 3;
                oVar.f42421f++;
                i10 = i10.o(C2957h.z(l10, oVar.f42416a), oVar.f42425j);
            }
            this.f42429c.e("p", l10.f(), i10.e0(true), g02, new C2959j(this, l10, h6, this));
        }
    }

    public final void s(C2957h c2957h, le.r rVar, ge.j jVar) {
        C2914i0 c2914i0 = this.f42435i;
        if (c2914i0.p()) {
            c2914i0.i("set: " + c2957h, null, new Object[0]);
        }
        C2914i0 c2914i02 = this.f42437k;
        if (c2914i02.p()) {
            c2914i02.i("set: " + c2957h + " " + rVar, null, new Object[0]);
        }
        le.r L10 = im.c.L(rVar, new L(this.n.i(c2957h, new ArrayList())), im.c.v(this.f42428b));
        long j10 = this.f42438l;
        this.f42438l = 1 + j10;
        m(this.n.h(c2957h, rVar, L10, j10, true));
        this.f42429c.e("p", c2957h.f(), rVar.e0(true), null, new C2958i(this, c2957h, j10, jVar, 1));
        p(a(c2957h, -9));
    }

    public final void t(le.c cVar, Object obj) {
        if (cVar.equals(AbstractC2952c.f42372b)) {
            this.f42428b.f44676a = ((Long) obj).longValue();
        }
        C2957h c2957h = new C2957h(AbstractC2952c.f42371a, cVar);
        try {
            le.r f6 = kotlin.jvm.internal.k.f(obj, le.j.f51404e);
            C2111q c2111q = this.f42430d;
            c2111q.f29522b = ((le.r) c2111q.f29522b).o(c2957h, f6);
            m(this.m.g(c2957h, f6));
        } catch (Yd.d e10) {
            this.f42435i.j("Failed to parse info update", e10);
        }
    }

    public final String toString() {
        return this.f42427a.toString();
    }
}
