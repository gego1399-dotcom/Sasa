package de;

import dc.C2912h0;
import fe.InterfaceC3305b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class M implements be.u {

    /* renamed from: d, reason: collision with root package name */
    public static final C2960k f42360d = new C2960k(1);

    /* renamed from: a, reason: collision with root package name */
    public Object f42361a;

    /* renamed from: b, reason: collision with root package name */
    public Object f42362b;

    /* renamed from: c, reason: collision with root package name */
    public Object f42363c;

    public /* synthetic */ M(p pVar, Object obj, Object obj2) {
        this.f42363c = pVar;
        this.f42361a = obj;
        this.f42362b = obj2;
    }

    public static C2951b b(ArrayList arrayList, ge.g gVar, C2957h c2957h) {
        C2951b c2951b = C2951b.f42369b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            I i10 = (I) it.next();
            if (gVar.h(i10)) {
                C2957h c2957h2 = i10.f42351b;
                if (i10.c()) {
                    if (c2957h.t(c2957h2)) {
                        c2951b = c2951b.f(C2957h.z(c2957h, c2957h2), i10.b());
                    } else if (c2957h2.t(c2957h)) {
                        c2951b = c2951b.f(C2957h.f42393d, i10.b().p0(C2957h.z(c2957h2, c2957h)));
                    }
                } else if (c2957h.t(c2957h2)) {
                    c2951b = c2951b.n(C2957h.z(c2957h, c2957h2), i10.a());
                } else if (c2957h2.t(c2957h)) {
                    C2957h z5 = C2957h.z(c2957h2, c2957h);
                    if (z5.isEmpty()) {
                        c2951b = c2951b.n(C2957h.f42393d, i10.a());
                    } else {
                        le.r y6 = i10.a().y(z5);
                        if (y6 != null) {
                            c2951b = c2951b.f(C2957h.f42393d, y6);
                        }
                    }
                }
            }
        }
        return c2951b;
    }

    public le.r a(C2957h c2957h, le.r rVar, List list, boolean z5) {
        if (!list.isEmpty() || z5) {
            C2951b t9 = ((C2951b) this.f42361a).t(c2957h);
            if (z5 || !t9.f42370a.isEmpty()) {
                if (!z5 && rVar == null && t9.y(C2957h.f42393d) == null) {
                    return null;
                }
                C2951b b7 = b((ArrayList) this.f42362b, new C2912h0(z5, list, c2957h), c2957h);
                if (rVar == null) {
                    rVar = le.j.f51404e;
                }
                return b7.r(rVar);
            }
        } else {
            le.r y6 = ((C2951b) this.f42361a).y(c2957h);
            if (y6 != null) {
                return y6;
            }
            C2951b t10 = ((C2951b) this.f42361a).t(c2957h);
            if (!t10.f42370a.isEmpty()) {
                if (rVar == null && t10.y(C2957h.f42393d) == null) {
                    return null;
                }
                if (rVar == null) {
                    rVar = le.j.f51404e;
                }
                return t10.r(rVar);
            }
        }
        return rVar;
    }

    public List c(Yd.c cVar) {
        ie.h hVar = (ie.h) this.f42361a;
        F f6 = (F) this.f42363c;
        InterfaceC3305b interfaceC3305b = f6.f42346g;
        if (cVar == null) {
            ie.g gVar = hVar.f47159a;
            G g8 = (G) this.f42362b;
            if (g8 != null) {
                return (List) interfaceC3305b.c(new y(2, f6, g8));
            }
            return (List) interfaceC3305b.c(new y(1, f6, gVar.f47157a));
        }
        f6.f42347h.x("Listen at " + hVar.f47159a.f47157a + " failed: " + cVar.toString());
        return f6.l(hVar.f47159a, null, cVar, false);
    }

    @Override // be.u
    public void p(String str, String str2) {
        C2957h c2957h = (C2957h) this.f42361a;
        p pVar = (p) this.f42363c;
        Yd.c c2 = p.c(str, str2);
        if (c2 == null) {
            pVar.f42431e.b(c2957h);
        }
        pVar.i((ge.j) this.f42362b, c2, c2957h);
    }

    public M(F f6, ie.h hVar) {
        this.f42363c = f6;
        this.f42361a = hVar;
        this.f42362b = f6.m(hVar.f47159a);
    }
}
