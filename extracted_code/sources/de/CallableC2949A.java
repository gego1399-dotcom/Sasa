package de;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: de.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC2949A implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ie.g f42320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2955f f42321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Yd.c f42322c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f42323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f42324e;

    public CallableC2949A(F f6, ie.g gVar, AbstractC2955f abstractC2955f, Yd.c cVar, boolean z5) {
        this.f42324e = f6;
        this.f42320a = gVar;
        this.f42321b = abstractC2955f;
        this.f42322c = cVar;
        this.f42323d = z5;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z5;
        Object obj;
        ie.g gVar = this.f42320a;
        C2957h c2957h = gVar.f47157a;
        F f6 = this.f42324e;
        ge.d dVar = f6.f42340a;
        C2963n c2963n = f6.f42345f;
        v vVar = (v) dVar.s(c2957h);
        ArrayList arrayList = new ArrayList();
        if (vVar == null) {
            return arrayList;
        }
        HashMap hashMap = vVar.f42453a;
        if (!gVar.c() && vVar.h(gVar) == null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean g8 = vVar.g();
        boolean c2 = gVar.c();
        ie.f fVar = gVar.f47158b;
        Yd.c cVar = this.f42322c;
        AbstractC2955f abstractC2955f = this.f42321b;
        if (c2) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                ie.h hVar = (ie.h) ((Map.Entry) it.next()).getValue();
                List b7 = hVar.b(abstractC2955f, cVar);
                ie.g gVar2 = hVar.f47159a;
                arrayList3.addAll(b7);
                if (hVar.f47162d.isEmpty()) {
                    it.remove();
                    if (!gVar2.f47158b.h()) {
                        arrayList2.add(gVar2);
                    }
                }
            }
        } else {
            ie.h hVar2 = (ie.h) hashMap.get(fVar);
            if (hVar2 != null) {
                ie.g gVar3 = hVar2.f47159a;
                arrayList3.addAll(hVar2.b(abstractC2955f, cVar));
                if (hVar2.f47162d.isEmpty()) {
                    hashMap.remove(fVar);
                    if (!gVar3.f47158b.h()) {
                        arrayList2.add(gVar3);
                    }
                }
            }
        }
        if (g8 && !vVar.g()) {
            arrayList2.add(ie.g.a(gVar.f47157a));
        }
        if (hashMap.isEmpty()) {
            f6.f42340a = f6.f42340a.x(c2957h);
        }
        Iterator it2 = arrayList2.iterator();
        loop1: while (true) {
            z5 = false;
            while (it2.hasNext()) {
                ie.g gVar4 = (ie.g) it2.next();
                f6.f42346g.l(gVar);
                if (z5 || gVar4.f47158b.h()) {
                    z5 = true;
                }
            }
        }
        if (this.f42323d) {
            return null;
        }
        ge.d dVar2 = f6.f42340a;
        Object obj2 = dVar2.f45321a;
        boolean z6 = obj2 != null && ((v) obj2).g();
        ae.j jVar = new ae.j(c2957h);
        while (jVar.hasNext()) {
            dVar2 = dVar2.t((le.c) jVar.next());
            z6 = z6 || ((obj = dVar2.f45321a) != null && ((v) obj).g());
            if (z6 || dVar2.isEmpty()) {
                break;
            }
        }
        if (z5 && !z6) {
            ge.d B10 = f6.f42340a.B(c2957h);
            if (!B10.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                F.j(B10, arrayList4);
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    ie.h hVar3 = (ie.h) it3.next();
                    M m = new M(f6, hVar3);
                    c2963n.a(F.k(hVar3.f47159a), (G) m.f42362b, m, m);
                }
            }
        }
        if (!z6 && !arrayList2.isEmpty() && cVar == null) {
            if (z5) {
                c2963n.b(F.k(gVar));
            } else {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    ie.g gVar5 = (ie.g) it4.next();
                    ge.k.c(f6.m(gVar5) != null);
                    c2963n.b(F.k(gVar5));
                }
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ie.g gVar6 = (ie.g) it5.next();
            if (!gVar6.f47158b.h()) {
                G m6 = f6.m(gVar6);
                ge.k.c(m6 != null);
                f6.f42343d.remove(gVar6);
                f6.f42342c.remove(m6);
            }
        }
        return arrayList3;
    }
}
