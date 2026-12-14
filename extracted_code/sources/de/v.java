package de;

import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import ee.AbstractC3206d;
import ee.C3203a;
import ee.C3205c;
import ee.C3207e;
import ee.C3208f;
import fe.InterfaceC3305b;
import g0.AbstractC3328c;
import ie.C3759b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import je.InterfaceC3941b;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f42453a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3305b f42454b;

    public v(InterfaceC3305b interfaceC3305b) {
        this.f42454b = interfaceC3305b;
    }

    public final ArrayList a(AbstractC3206d abstractC3206d, I7 i72, le.r rVar) {
        ie.f fVar = abstractC3206d.f44070b.f44075b;
        HashMap hashMap = this.f42453a;
        if (fVar != null) {
            ie.h hVar = (ie.h) hashMap.get(fVar);
            ge.k.c(hVar != null);
            return b(hVar, abstractC3206d, i72, rVar);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(b((ie.h) ((Map.Entry) it.next()).getValue(), abstractC3206d, i72, rVar));
        }
        return arrayList;
    }

    public final ArrayList b(ie.h hVar, AbstractC3206d abstractC3206d, I7 i72, le.r rVar) {
        I7 i73;
        I7 b7;
        I7 i74;
        Ih.g gVar;
        Ih.g gVar2;
        I7 M8;
        I7 i75;
        I7 i76 = i72;
        C2957h c2957h = (C2957h) i76.f31782a;
        M m = (M) i76.f31783b;
        hVar.getClass();
        ie.g gVar3 = hVar.f47159a;
        int i10 = abstractC3206d.f44069a;
        if (i10 == 2 && abstractC3206d.f44070b.f44075b != null) {
            ge.k.b("We should always have a full cache before handling merges", hVar.f47161c.A() != null);
            ge.k.b("Missing event cache, even though we have a server cache", hVar.f47161c.z() != null);
        }
        I7 i77 = hVar.f47161c;
        ie.j jVar = hVar.f47160b;
        jVar.getClass();
        InterfaceC3941b interfaceC3941b = jVar.f47166a;
        Ih.g gVar4 = new Ih.g(7);
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            i73 = i77;
            C3208f c3208f = (C3208f) abstractC3206d;
            C3207e c3207e = c3208f.f44070b;
            int i11 = c3207e.f44074a;
            if (i11 == 1) {
                b7 = jVar.c(i73, c3208f.f44071c, c3208f.f44077d, i72, rVar, gVar4);
            } else {
                ge.k.c(i11 == 2);
                b7 = jVar.b(i73, c3208f.f44071c, c3208f.f44077d, i72, rVar, c3207e.f44076c || (((N1.b) i73.f31783b).f10484b && !c3208f.f44071c.isEmpty()), gVar4);
            }
        } else if (d7 == 1) {
            i74 = i77;
            le.r rVar2 = rVar;
            C3205c c3205c = (C3205c) abstractC3206d;
            C3207e c3207e2 = c3205c.f44070b;
            int i12 = c3207e2.f44074a;
            if (i12 == 1) {
                C2957h c2957h2 = c3205c.f44071c;
                ge.d dVar = c3205c.f44068d.f42370a;
                ge.k.b("Can't have a merge that is an overwrite", ((le.r) dVar.f45321a) == null);
                Iterator it = dVar.iterator();
                gVar = gVar4;
                I7 i78 = i74;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    C2957h n = c2957h2.n((C2957h) entry.getKey());
                    if (((N1.b) i74.f31782a).b(n.x())) {
                        i78 = jVar.c(i78, n, (le.r) entry.getValue(), i76, rVar2, gVar);
                    }
                    i76 = i72;
                    rVar2 = rVar;
                }
                Iterator it2 = dVar.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    C2957h n3 = c2957h2.n((C2957h) entry2.getKey());
                    if (!((N1.b) i74.f31782a).b(n3.x())) {
                        i78 = jVar.c(i78, n3, (le.r) entry2.getValue(), i72, rVar, gVar);
                    }
                }
                b7 = i78;
                i73 = i74;
                gVar4 = gVar;
            } else {
                ge.k.c(i12 == 2);
                boolean z5 = c3207e2.f44076c || ((N1.b) i74.f31783b).f10484b;
                i73 = i74;
                gVar4 = gVar4;
                b7 = jVar.a(i73, c3205c.f44071c, c3205c.f44068d, i72, rVar, z5, gVar4);
            }
        } else if (d7 == 2) {
            C3203a c3203a = (C3203a) abstractC3206d;
            C2957h c2957h3 = c3203a.f44071c;
            if (c3203a.f44066d) {
                if (i76.K(c2957h3) != null) {
                    M8 = i77;
                    gVar2 = gVar4;
                } else {
                    C2914i0 c2914i0 = new C2914i0(i76, i77, rVar, 7);
                    N1.b bVar = (N1.b) i77.f31782a;
                    N1.b bVar2 = (N1.b) i77.f31783b;
                    boolean z6 = bVar2.f10483a;
                    le.l lVar = (le.l) bVar.f10485c;
                    if (c2957h3.isEmpty() || c2957h3.x().equals(le.c.f51391d)) {
                        gVar2 = gVar4;
                        lVar = interfaceC3941b.i(lVar, new le.l(z6 ? m.a(c2957h, i77.A(), Collections.EMPTY_LIST, false) : i76.s(((le.l) bVar2.f10485c).f51406a), interfaceC3941b.getIndex()), gVar2);
                    } else {
                        le.c x10 = c2957h3.x();
                        le.r r5 = i76.r(x10, bVar2);
                        if (r5 == null && bVar2.b(x10)) {
                            r5 = lVar.f51406a.B0(x10);
                        }
                        le.r rVar3 = r5;
                        if (rVar3 != null) {
                            lVar = interfaceC3941b.h(lVar, x10, rVar3, c2957h3.A(), c2914i0, gVar4);
                        } else if (rVar3 == null && ((le.l) ((N1.b) i77.f31782a).f10485c).f51406a.n0(x10)) {
                            lVar = interfaceC3941b.h(lVar, x10, le.j.f51404e, c2957h3.A(), c2914i0, gVar4);
                        }
                        gVar2 = gVar4;
                        if (lVar.f51406a.isEmpty() && z6) {
                            le.r a2 = m.a(c2957h, i77.A(), Collections.EMPTY_LIST, false);
                            if (a2.F0()) {
                                lVar = interfaceC3941b.i(lVar, new le.l(a2, interfaceC3941b.getIndex()), gVar2);
                            }
                        }
                    }
                    M8 = i77.M(lVar, z6 || i76.K(C2957h.f42393d) != null, interfaceC3941b.q());
                }
                i73 = i77;
                gVar4 = gVar2;
                b7 = M8;
            } else {
                ge.d dVar2 = c3203a.f44067e;
                if (i76.K(c2957h3) == null) {
                    N1.b bVar3 = (N1.b) i77.f31783b;
                    boolean z10 = bVar3.f10484b;
                    le.l lVar2 = (le.l) bVar3.f10485c;
                    if (dVar2.f45321a == null) {
                        C2951b c2951b = C2951b.f42369b;
                        Iterator it3 = dVar2.iterator();
                        while (it3.hasNext()) {
                            C2957h c2957h4 = (C2957h) ((Map.Entry) it3.next()).getKey();
                            C2957h n10 = c2957h3.n(c2957h4);
                            if (bVar3.c(n10)) {
                                c2951b = c2951b.f(c2957h4, lVar2.f51406a.p0(n10));
                            }
                        }
                        i75 = i77;
                        i77 = jVar.a(i75, c2957h3, c2951b, i72, rVar, z10, gVar4);
                    } else if ((c2957h3.isEmpty() && bVar3.f10483a) || bVar3.c(c2957h3)) {
                        i75 = i77;
                        i77 = jVar.b(i75, c2957h3, lVar2.f51406a.p0(c2957h3), i76, rVar, z10, gVar4);
                    } else {
                        i75 = i77;
                        if (c2957h3.isEmpty()) {
                            C2951b c2951b2 = C2951b.f42369b;
                            for (le.p pVar : lVar2.f51406a) {
                                le.c cVar = pVar.f51415a;
                                le.r rVar4 = pVar.f51416b;
                                c2951b2.getClass();
                                c2951b2 = c2951b2.f(new C2957h(cVar), rVar4);
                            }
                            i77 = jVar.a(i75, c2957h3, c2951b2, i72, rVar, z10, gVar4);
                        } else {
                            i77 = i75;
                        }
                    }
                    gVar = gVar4;
                    i74 = i75;
                    b7 = i77;
                    i73 = i74;
                    gVar4 = gVar;
                }
                gVar = gVar4;
                i74 = i77;
                b7 = i77;
                i73 = i74;
                gVar4 = gVar;
            }
        } else {
            if (d7 != 3) {
                throw new AssertionError("Unknown operation: ".concat(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "ListenComplete" : "AckUserWrite" : "Merge" : "Overwrite"));
            }
            C2957h c2957h5 = abstractC3206d.f44071c;
            N1.b bVar4 = (N1.b) i77.f31783b;
            b7 = jVar.d(new I7((N1.b) i77.f31782a, new N1.b((le.l) bVar4.f10485c, bVar4.f10483a || c2957h5.isEmpty(), bVar4.f10484b)), c2957h5, i72, ie.j.f47165b, gVar4);
            i73 = i77;
        }
        ArrayList arrayList = new ArrayList(new ArrayList(gVar4.f8121b.values()));
        N1.b bVar5 = (N1.b) b7.f31782a;
        boolean z11 = bVar5.f10483a;
        le.l lVar3 = (le.l) bVar5.f10485c;
        if (z11) {
            le.r rVar5 = lVar3.f51406a;
            boolean z12 = rVar5.F0() || rVar5.isEmpty();
            if (!arrayList.isEmpty() || !((N1.b) i73.f31782a).f10483a || ((z12 && !rVar5.equals(i73.z())) || !rVar5.j0().equals(i73.z().j0()))) {
                arrayList.add(new C3759b(5, lVar3, null, null, null));
            }
        }
        ge.k.b("Once a server snap is complete, it should never go back", ((N1.b) b7.f31783b).f10483a || !((N1.b) i73.f31783b).f10483a);
        hVar.f47161c = b7;
        ArrayList a10 = hVar.a(arrayList, (le.l) ((N1.b) b7.f31782a).f10485c, null);
        if (!gVar3.f47158b.h()) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C3759b c3759b = (C3759b) it4.next();
                int i13 = c3759b.f47138a;
                le.c cVar2 = c3759b.f47141d;
                if (i13 == 2) {
                    hashSet2.add(cVar2);
                } else if (i13 == 1) {
                    hashSet.add(cVar2);
                }
            }
            if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                this.f42454b.e(gVar3, hashSet2, hashSet);
                return a10;
            }
        }
        return a10;
    }

    public final le.r c(C2957h c2957h) {
        le.r rVar;
        Iterator it = this.f42453a.values().iterator();
        do {
            rVar = null;
            if (!it.hasNext()) {
                break;
            }
            ie.h hVar = (ie.h) it.next();
            le.r A9 = hVar.f47161c.A();
            if (A9 != null && (hVar.f47159a.f47158b.h() || (!c2957h.isEmpty() && !A9.B0(c2957h.x()).isEmpty()))) {
                rVar = A9.p0(c2957h);
            }
        } while (rVar == null);
        return rVar;
    }

    public final ie.h d() {
        Iterator it = this.f42453a.entrySet().iterator();
        while (it.hasNext()) {
            ie.h hVar = (ie.h) ((Map.Entry) it.next()).getValue();
            if (hVar.f47159a.f47158b.h()) {
                return hVar;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f42453a.entrySet().iterator();
        while (it.hasNext()) {
            ie.h hVar = (ie.h) ((Map.Entry) it.next()).getValue();
            if (!hVar.f47159a.f47158b.h()) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    public final ie.h f(ie.g gVar, I7 i72, N1.b bVar) {
        boolean z5;
        ie.h hVar = (ie.h) this.f42453a.get(gVar.f47158b);
        if (hVar != null) {
            return hVar;
        }
        boolean z6 = bVar.f10483a;
        le.l lVar = (le.l) bVar.f10485c;
        le.r a2 = ((M) i72.f31783b).a((C2957h) i72.f31782a, z6 ? lVar.f51406a : null, Collections.EMPTY_LIST, false);
        if (a2 != null) {
            z5 = true;
        } else {
            le.r rVar = lVar.f51406a;
            if (rVar == null) {
                rVar = le.j.f51404e;
            }
            a2 = i72.s(rVar);
            z5 = false;
        }
        return new ie.h(gVar, new I7(new N1.b(new le.l(a2, gVar.f47158b.f47155g), z5, false), bVar));
    }

    public final boolean g() {
        return d() != null;
    }

    public final ie.h h(ie.g gVar) {
        return gVar.f47158b.h() ? d() : (ie.h) this.f42453a.get(gVar.f47158b);
    }
}
