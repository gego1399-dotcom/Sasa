package nk;

import C2.C0216i;
import Qk.AbstractC0744z;
import Qk.c0;
import Qk.e0;
import ak.AbstractC1196o;
import ak.InterfaceC1168L;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1200s;
import ak.InterfaceC1201t;
import bk.C1535g;
import dc.C2914i0;
import dk.J;
import dk.K;
import dk.L;
import dk.S;
import gk.AbstractC3410e;
import gk.C3401A;
import gk.C3404D;
import gk.C3413h;
import h1.AbstractC3533l;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jk.AbstractC3959A;
import jk.AbstractC3971M;
import jk.AbstractC3976e;
import jk.AbstractC3980i;
import jk.C3979h;
import jk.C3981j;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import mk.C4329c;
import qd.AbstractC4660e;
import qk.InterfaceC4668a;
import x8.AbstractC5192a;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class o extends AbstractC4436A {
    public final InterfaceC1186e n;

    /* renamed from: o, reason: collision with root package name */
    public final gk.r f53260o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f53261p;

    /* renamed from: q, reason: collision with root package name */
    public final Pk.i f53262q;

    /* renamed from: r, reason: collision with root package name */
    public final Pk.i f53263r;

    /* renamed from: s, reason: collision with root package name */
    public final Pk.i f53264s;

    /* renamed from: t, reason: collision with root package name */
    public final Pk.i f53265t;
    public final Pk.j u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Km.f c2, InterfaceC1186e interfaceC1186e, gk.r jClass, boolean z5, o oVar) {
        super(c2, oVar);
        Intrinsics.d(c2, "c");
        Intrinsics.d(jClass, "jClass");
        this.n = interfaceC1186e;
        this.f53260o = jClass;
        this.f53261p = z5;
        Pk.o oVar2 = ((C4327a) c2.f9360b).f52081a;
        this.f53262q = ((Pk.l) oVar2).b(new m(this, c2));
        this.f53263r = ((Pk.l) oVar2).b(new n(this, 1));
        this.f53264s = ((Pk.l) oVar2).b(new m(c2, this));
        this.f53265t = ((Pk.l) oVar2).b(new n(this, 0));
        this.u = ((Pk.l) oVar2).d(new io.sentry.android.replay.capture.f(3, this, c2));
    }

    public static L C(L l10, InterfaceC1201t interfaceC1201t, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return l10;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            L l11 = (L) it.next();
            if (!Intrinsics.areEqual(l10, l11) && l11.f42884B == null && F(l11, interfaceC1201t)) {
                InterfaceC1201t build = l10.j2().q().build();
                Intrinsics.checkNotNull(build);
                return (L) build;
            }
        }
        return l10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static dk.L D(dk.L r5) {
        /*
            java.util.List r0 = r5.o0()
            java.lang.String r1 = "valueParameters"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.W(r0)
            dk.S r0 = (dk.S) r0
            r2 = 0
            if (r0 == 0) goto L7d
            r3 = r0
            dk.T r3 = (dk.T) r3
            Qk.z r3 = r3.getType()
            Qk.Q r3 = r3.x()
            ak.g r3 = r3.j()
            if (r3 == 0) goto L36
            zk.e r3 = Gk.e.h(r3)
            boolean r4 = r3.d()
            if (r4 == 0) goto L2e
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 == 0) goto L36
            zk.c r3 = r3.g()
            goto L37
        L36:
            r3 = r2
        L37:
            zk.c r4 = Xj.n.f18480f
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L40
            goto L41
        L40:
            r0 = r2
        L41:
            if (r0 != 0) goto L44
            goto L7d
        L44:
            ak.s r2 = r5.j2()
            java.util.List r5 = r5.o0()
            kotlin.jvm.internal.Intrinsics.c(r5, r1)
            java.util.List r5 = kotlin.collections.CollectionsKt.F(r5)
            ak.s r5 = r2.g(r5)
            dk.T r0 = (dk.T) r0
            Qk.z r0 = r0.getType()
            java.util.List r0 = r0.t()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            Qk.U r0 = (Qk.U) r0
            Qk.z r0 = r0.b()
            ak.s r5 = r5.F(r0)
            ak.t r5 = r5.build()
            dk.L r5 = (dk.L) r5
            if (r5 != 0) goto L79
            return r5
        L79:
            r0 = 1
            r5.u = r0
            return r5
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nk.o.D(dk.L):dk.L");
    }

    public static boolean F(InterfaceC1201t interfaceC1201t, InterfaceC1201t interfaceC1201t2) {
        int c2 = Ck.m.f2781c.n(interfaceC1201t2, interfaceC1201t, true).c();
        AbstractC3533l.z(c2, "DEFAULT.isOverridableByW…iptor, this, true).result");
        return c2 == 1 && !Mj.a.x(interfaceC1201t2, interfaceC1201t);
    }

    public static boolean G(L l10, L l11) {
        int i10 = AbstractC3976e.f50234l;
        Intrinsics.d(l10, "<this>");
        if (Intrinsics.areEqual(l10.getName().b(), "removeAt") && Intrinsics.areEqual(AbstractC4660e.e(l10), AbstractC3971M.f50211g.f50198b)) {
            l11 = l11.c3();
        }
        Intrinsics.c(l11, "if (superDescriptor.isRe…iginal else subDescriptor");
        return F(l11, l10);
    }

    public static L H(InterfaceC1168L interfaceC1168L, String str, Function1 function1) {
        L l10;
        Iterator it = ((Iterable) function1.invoke(C5435f.e(str))).iterator();
        do {
            l10 = null;
            if (!it.hasNext()) {
                break;
            }
            L l11 = (L) it.next();
            if (l11.o0().size() == 0) {
                Rk.l lVar = Rk.d.f14586a;
                AbstractC0744z abstractC0744z = l11.f42888g;
                if (abstractC0744z == null ? false : lVar.b(abstractC0744z, interfaceC1168L.getType())) {
                    l10 = l11;
                }
            }
        } while (l10 == null);
        return l10;
    }

    public static L J(InterfaceC1168L interfaceC1168L, Function1 function1) {
        L l10;
        AbstractC0744z abstractC0744z;
        String b7 = interfaceC1168L.getName().b();
        Intrinsics.c(b7, "name.asString()");
        Iterator it = ((Iterable) function1.invoke(C5435f.e(AbstractC3959A.b(b7)))).iterator();
        do {
            l10 = null;
            if (!it.hasNext()) {
                break;
            }
            L l11 = (L) it.next();
            if (l11.o0().size() == 1 && (abstractC0744z = l11.f42888g) != null) {
                C5435f c5435f = Xj.h.f18399e;
                if (Xj.h.C(abstractC0744z, Xj.m.f18455d)) {
                    Rk.l lVar = Rk.d.f14586a;
                    List o02 = l11.o0();
                    Intrinsics.c(o02, "descriptor.valueParameters");
                    if (lVar.a(((S) CollectionsKt.r0(o02)).getType(), interfaceC1168L.getType())) {
                        l10 = l11;
                    }
                }
            }
        } while (l10 == null);
        return l10;
    }

    public static boolean M(L l10, InterfaceC1201t interfaceC1201t) {
        String d7 = AbstractC4660e.d(l10, 2);
        InterfaceC1201t c32 = interfaceC1201t.c3();
        Intrinsics.c(c32, "builtinWithErasedParameters.original");
        return Intrinsics.areEqual(d7, AbstractC4660e.d(c32, 2)) && !F(l10, interfaceC1201t);
    }

    public static final ArrayList v(o oVar, C5435f c5435f) {
        int collectionSizeOrDefault;
        Collection b7 = ((InterfaceC4443c) oVar.f53194e.invoke()).b(c5435f);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(b7, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = b7.iterator();
        while (it.hasNext()) {
            arrayList.add(oVar.t((C3401A) it.next()));
        }
        return arrayList;
    }

    public static final ArrayList w(o oVar, C5435f c5435f) {
        LinkedHashSet K5 = oVar.K(c5435f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : K5) {
            L l10 = (L) obj;
            Intrinsics.d(l10, "<this>");
            if (Ol.l.G(l10) == null && C3979h.a(l10) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void A(Set set, AbstractCollection abstractCollection, Zk.n nVar, Function1 function1) {
        L l10;
        K k10;
        lk.d dVar;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC1168L interfaceC1168L = (InterfaceC1168L) it.next();
            if (E(interfaceC1168L, function1)) {
                L getterMethod = I(interfaceC1168L, function1);
                Intrinsics.checkNotNull(getterMethod);
                if (interfaceC1168L.z0()) {
                    l10 = J(interfaceC1168L, function1);
                    Intrinsics.checkNotNull(l10);
                } else {
                    l10 = null;
                }
                if (l10 != null) {
                    l10.p();
                    getterMethod.p();
                }
                InterfaceC1186e ownerDescriptor = this.n;
                Intrinsics.d(ownerDescriptor, "ownerDescriptor");
                Intrinsics.d(getterMethod, "getterMethod");
                lk.d dVar2 = new lk.d(ownerDescriptor, C1535g.f23178a, getterMethod.p(), getterMethod.getVisibility(), l10 != null, interfaceC1168L.getName(), getterMethod.b(), null, 1, false, null);
                AbstractC0744z abstractC0744z = getterMethod.f42888g;
                Intrinsics.checkNotNull(abstractC0744z);
                dVar2.k3(abstractC0744z, CollectionsKt.emptyList(), p(), null, CollectionsKt.emptyList());
                J l11 = Ck.n.l(dVar2, getterMethod.getAnnotations(), false, getterMethod.b());
                l11.f42772l = getterMethod;
                l11.g3(dVar2.getType());
                if (l10 != null) {
                    List o02 = l10.o0();
                    Intrinsics.c(o02, "setterMethod.valueParameters");
                    S s6 = (S) CollectionsKt.L(o02);
                    if (s6 == null) {
                        throw new AssertionError("No parameter found for " + l10);
                    }
                    k10 = Ck.n.m(dVar2, l10.getAnnotations(), s6.getAnnotations(), false, l10.getVisibility(), l10.b());
                    k10.f42772l = l10;
                } else {
                    k10 = null;
                }
                dVar2.h3(l11, k10, null, null);
                dVar = dVar2;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                abstractCollection.add(dVar);
                if (nVar != null) {
                    nVar.add(interfaceC1168L);
                    return;
                }
                return;
            }
        }
    }

    public final Collection B() {
        boolean z5 = this.f53261p;
        InterfaceC1186e classDescriptor = this.n;
        if (z5) {
            Collection k10 = classDescriptor.v().k();
            Intrinsics.c(k10, "ownerDescriptor.typeConstructor.supertypes");
            return k10;
        }
        ((Rk.l) ((C4327a) this.f53191b.f9360b).u).getClass();
        Intrinsics.d(classDescriptor, "classDescriptor");
        Collection k11 = classDescriptor.v().k();
        Intrinsics.c(k11, "classDescriptor.typeConstructor.supertypes");
        return k11;
    }

    public final boolean E(InterfaceC1168L interfaceC1168L, Function1 function1) {
        if (AbstractC5192a.F(interfaceC1168L)) {
            return false;
        }
        L I10 = I(interfaceC1168L, function1);
        L J10 = J(interfaceC1168L, function1);
        if (I10 == null) {
            return false;
        }
        if (interfaceC1168L.z0()) {
            return J10 != null && J10.p() == I10.p();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final L I(InterfaceC1168L interfaceC1168L, Function1 function1) {
        C5435f c5435f;
        J g8 = interfaceC1168L.g();
        String str = null;
        J j10 = g8 != null ? (J) Ol.l.G(g8) : null;
        if (j10 != null) {
            Xj.h.y(j10);
            InterfaceC1184c b7 = Gk.e.b(Gk.e.k(j10), C3981j.f50242c);
            if (b7 != null && (c5435f = (C5435f) AbstractC3980i.f50238a.get(Gk.e.g(b7))) != null) {
                str = c5435f.b();
            }
        }
        if (str != null && !Ol.l.K(this.n, j10)) {
            return H(interfaceC1168L, str, function1);
        }
        String b8 = interfaceC1168L.getName().b();
        Intrinsics.c(b8, "name.asString()");
        return H(interfaceC1168L, AbstractC3959A.a(b8), function1);
    }

    public final LinkedHashSet K(C5435f c5435f) {
        Collection B10 = B();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = B10.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, ((AbstractC0744z) it.next()).n0().d(c5435f, ik.b.f47207e));
        }
        return linkedHashSet;
    }

    public final Set L(C5435f c5435f) {
        int collectionSizeOrDefault;
        Collection B10 = B();
        ArrayList arrayList = new ArrayList();
        Iterator it = B10.iterator();
        while (it.hasNext()) {
            Collection c2 = ((AbstractC0744z) it.next()).n0().c(c5435f, ik.b.f47207e);
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(c2, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            Iterator it2 = c2.iterator();
            while (it2.hasNext()) {
                arrayList2.add((InterfaceC1168L) it2.next());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        return CollectionsKt.K0(arrayList);
    }

    public final boolean N(L l10) {
        List X10;
        C5435f name = l10.getName();
        Intrinsics.c(name, "function.name");
        String b7 = name.b();
        Intrinsics.c(b7, "name.asString()");
        C5432c c5432c = AbstractC3959A.f50155a;
        if (kotlin.text.p.m1(b7, "get", false) || kotlin.text.p.m1(b7, "is", false)) {
            C5435f I10 = Ol.d.I(name, "get", null, 12);
            if (I10 == null) {
                I10 = Ol.d.I(name, "is", null, 8);
            }
            X10 = CollectionsKt.X(I10);
        } else if (kotlin.text.p.m1(b7, "set", false)) {
            X10 = CollectionsKt.Y(Ol.d.I(name, "set", null, 4), Ol.d.I(name, "set", "is", 4));
        } else {
            X10 = (List) AbstractC3980i.f50239b.get(name);
            if (X10 == null) {
                X10 = CollectionsKt.emptyList();
            }
        }
        List list = X10;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            loop5: while (it.hasNext()) {
                Set<InterfaceC1168L> L10 = L((C5435f) it.next());
                if (!(L10 instanceof Collection) || !L10.isEmpty()) {
                    for (InterfaceC1168L interfaceC1168L : L10) {
                        if (E(interfaceC1168L, new io.sentry.android.replay.capture.f(2, l10, this))) {
                            if (interfaceC1168L.z0()) {
                                break loop5;
                            }
                            String b8 = l10.getName().b();
                            Intrinsics.c(b8, "function.name.asString()");
                            if (!kotlin.text.p.m1(b8, "set", false)) {
                                break loop5;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = AbstractC3971M.f50205a;
        C5435f name2 = l10.getName();
        Intrinsics.c(name2, "name");
        C5435f c5435f = (C5435f) AbstractC3971M.f50215k.get(name2);
        if (c5435f != null) {
            LinkedHashSet K5 = K(c5435f);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : K5) {
                L l11 = (L) obj;
                Intrinsics.d(l11, "<this>");
                if (Ol.l.G(l11) != null) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC1200s j22 = l10.j2();
                j22.z(c5435f);
                j22.J();
                j22.B();
                InterfaceC1201t build = j22.build();
                Intrinsics.checkNotNull(build);
                L l12 = (L) build;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (G((L) it2.next(), l12)) {
                            break;
                        }
                    }
                }
            }
        }
        int i10 = C3979h.f50237l;
        C5435f name3 = l10.getName();
        Intrinsics.c(name3, "name");
        if (C3979h.b(name3)) {
            C5435f name4 = l10.getName();
            Intrinsics.c(name4, "name");
            LinkedHashSet K9 = K(name4);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = K9.iterator();
            while (it3.hasNext()) {
                InterfaceC1201t a2 = C3979h.a((L) it3.next());
                if (a2 != null) {
                    arrayList3.add(a2);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (M(l10, (InterfaceC1201t) it4.next())) {
                        break;
                    }
                }
            }
        }
        L D10 = D(l10);
        if (D10 == null) {
            return true;
        }
        C5435f name5 = l10.getName();
        Intrinsics.c(name5, "name");
        LinkedHashSet<L> K10 = K(name5);
        if (K10.isEmpty()) {
            return true;
        }
        for (L l13 : K10) {
            if (l13.isSuspend() && F(D10, l13)) {
                return false;
            }
        }
        return true;
    }

    public final void O(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        Intrinsics.d(((C4327a) this.f53191b.f9360b).n, "<this>");
        InterfaceC1186e scopeOwner = this.n;
        Intrinsics.d(scopeOwner, "scopeOwner");
    }

    @Override // Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Pk.j jVar;
        InterfaceC1186e interfaceC1186e;
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        O(name, location);
        o oVar = (o) this.f53192c;
        return (oVar == null || (jVar = oVar.u) == null || (interfaceC1186e = (InterfaceC1186e) jVar.invoke(name)) == null) ? (InterfaceC1188g) this.u.invoke(name) : interfaceC1186e;
    }

    @Override // nk.AbstractC4436A, Jk.p, Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        O(name, bVar);
        return super.c(name, bVar);
    }

    @Override // nk.AbstractC4436A, Jk.p, Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        O(name, bVar);
        return super.d(name, bVar);
    }

    @Override // nk.AbstractC4436A
    public final Set h(Jk.f kindFilter, Function1 function1) {
        Intrinsics.d(kindFilter, "kindFilter");
        return kotlin.collections.G.q((Set) this.f53263r.invoke(), ((Map) this.f53265t.invoke()).keySet());
    }

    @Override // nk.AbstractC4436A
    public final Set i(Jk.f kindFilter, Function1 function1) {
        Intrinsics.d(kindFilter, "kindFilter");
        InterfaceC1186e interfaceC1186e = this.n;
        Collection k10 = interfaceC1186e.v().k();
        Intrinsics.c(k10, "ownerDescriptor.typeConstructor.supertypes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, ((AbstractC0744z) it.next()).n0().a());
        }
        Pk.i iVar = this.f53194e;
        linkedHashSet.addAll(((InterfaceC4443c) iVar.invoke()).a());
        linkedHashSet.addAll(((InterfaceC4443c) iVar.invoke()).d());
        linkedHashSet.addAll(h(kindFilter, function1));
        Km.f fVar = this.f53191b;
        linkedHashSet.addAll(((Hk.a) ((C4327a) fVar.f9360b).f52101x).e(fVar, interfaceC1186e));
        return linkedHashSet;
    }

    @Override // nk.AbstractC4436A
    public final void j(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
        boolean h6 = this.f53260o.h();
        InterfaceC1186e interfaceC1186e = this.n;
        Km.f fVar = this.f53191b;
        if (h6) {
            Pk.i iVar = this.f53194e;
            if (((InterfaceC4443c) iVar.invoke()).f(name) != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((L) it.next()).o0().isEmpty()) {
                            break;
                        }
                    }
                }
                C3404D f6 = ((InterfaceC4443c) iVar.invoke()).f(name);
                Intrinsics.checkNotNull(f6);
                C4329c E10 = android.support.v4.media.session.a.E(fVar, f6);
                C4327a c4327a = (C4327a) fVar.f9360b;
                lk.e s32 = lk.e.s3(interfaceC1186e, E10, f6.c(), c4327a.f52090j.c(f6), true);
                s32.r3(null, p(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), ((C2914i0) fVar.f9364f).v(f6.f(), com.bumptech.glide.c.M(2, false, null, 6)), 3, AbstractC1196o.f20042e, null);
                s32.f51530D = 1;
                c4327a.f52087g.getClass();
                arrayList.add(s32);
            }
        }
        ((Hk.a) ((C4327a) fVar.f9360b).f52101x).b(fVar, interfaceC1186e, name, arrayList);
    }

    @Override // nk.AbstractC4436A
    public final InterfaceC4443c k() {
        return new C4441a(this.f53260o, k.f53252c);
    }

    @Override // nk.AbstractC4436A
    public final void m(LinkedHashSet linkedHashSet, C5435f name) {
        Intrinsics.d(name, "name");
        LinkedHashSet K5 = K(name);
        ArrayList arrayList = AbstractC3971M.f50205a;
        if (!AbstractC3971M.f50214j.contains(name)) {
            int i10 = C3979h.f50237l;
            if (!C3979h.b(name)) {
                if (!K5.isEmpty()) {
                    Iterator it = K5.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC1201t) it.next()).isSuspend()) {
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : K5) {
                    if (N((L) obj)) {
                        arrayList2.add(obj);
                    }
                }
                y(linkedHashSet, name, arrayList2, false);
                return;
            }
        }
        Zk.n nVar = new Zk.n();
        LinkedHashSet e02 = kotlin.jvm.internal.j.e0(name, K5, CollectionsKt.emptyList(), this.n, Mk.l.f10394a, ((Rk.l) ((C4327a) this.f53191b.f9360b).u).f14605d);
        int i11 = 1;
        z(name, linkedHashSet, e02, linkedHashSet, new Nk.b(i11, 5, this));
        z(name, linkedHashSet, e02, nVar, new Nk.b(i11, 6, this));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : K5) {
            if (N((L) obj2)) {
                arrayList3.add(obj2);
            }
        }
        y(linkedHashSet, name, CollectionsKt.h0(arrayList3, nVar), true);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // nk.AbstractC4436A
    public final void n(ArrayList arrayList, C5435f name) {
        C3401A c3401a;
        Intrinsics.d(name, "name");
        boolean isAnnotation = this.f53260o.f45513a.isAnnotation();
        Km.f fVar = this.f53191b;
        if (isAnnotation && (c3401a = (C3401A) CollectionsKt.s0(((InterfaceC4443c) this.f53194e.invoke()).b(name))) != null) {
            lk.f l32 = lk.f.l3(this.n, android.support.v4.media.session.a.E(fVar, c3401a), Qb.a.E(c3401a.e()), false, c3401a.c(), ((C4327a) fVar.f9360b).f52090j.c(c3401a), false);
            J f6 = Ck.n.f(l32, C1535g.f23178a);
            l32.h3(f6, null, null, null);
            Intrinsics.d(fVar, "<this>");
            AbstractC0744z l10 = AbstractC4436A.l(c3401a, new Km.f((C4327a) fVar.f9360b, new C0216i(fVar, l32, c3401a, 0), (Lazy) fVar.f9362d));
            l32.k3(l10, CollectionsKt.emptyList(), p(), null, CollectionsKt.emptyList());
            f6.m = l10;
            arrayList.add(l32);
        }
        Set L10 = L(name);
        if (L10.isEmpty()) {
            return;
        }
        Zk.n nVar = new Zk.n();
        Zk.n nVar2 = new Zk.n();
        A(L10, arrayList, nVar, new l(this, 0));
        A(kotlin.collections.G.o(L10, nVar), nVar2, null, new l(this, 1));
        LinkedHashSet q5 = kotlin.collections.G.q(L10, nVar2);
        C4327a c4327a = (C4327a) fVar.f9360b;
        arrayList.addAll(kotlin.jvm.internal.j.e0(name, q5, arrayList, this.n, c4327a.f52086f, ((Rk.l) c4327a.u).f14605d));
    }

    @Override // nk.AbstractC4436A
    public final Set o(Jk.f kindFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        if (this.f53260o.f45513a.isAnnotation()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((InterfaceC4443c) this.f53194e.invoke()).e());
        Collection k10 = this.n.v().k();
        Intrinsics.c(k10, "ownerDescriptor.typeConstructor.supertypes");
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, ((AbstractC0744z) it.next()).n0().g());
        }
        return linkedHashSet;
    }

    @Override // nk.AbstractC4436A
    public final dk.u p() {
        InterfaceC1186e interfaceC1186e = this.n;
        if (interfaceC1186e != null) {
            int i10 = Ck.f.f2771a;
            return interfaceC1186e.s2();
        }
        Ck.f.a(0);
        throw null;
    }

    @Override // nk.AbstractC4436A
    public final InterfaceC1191j q() {
        return this.n;
    }

    @Override // nk.AbstractC4436A
    public final boolean r(lk.e eVar) {
        if (this.f53260o.f45513a.isAnnotation()) {
            return false;
        }
        return N(eVar);
    }

    @Override // nk.AbstractC4436A
    public final w s(C3401A method, ArrayList arrayList, AbstractC0744z abstractC0744z, List valueParameters) {
        Intrinsics.d(method, "method");
        Intrinsics.d(valueParameters, "valueParameters");
        ((C4327a) this.f53191b.f9360b).f52085e.getClass();
        if (this.n == null) {
            kk.i.a(1);
            throw null;
        }
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return new w(abstractC0744z, valueParameters, arrayList, list);
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
    }

    @Override // nk.AbstractC4436A
    public final String toString() {
        return "Lazy Java member scope for " + this.f53260o.d();
    }

    public final void x(ArrayList arrayList, lk.b bVar, int i10, C3401A c3401a, AbstractC0744z abstractC0744z, AbstractC0744z abstractC0744z2) {
        InterfaceC4668a interfaceC4668a;
        C5435f c2 = c3401a.c();
        if (abstractC0744z == null) {
            c0.a(2);
            throw null;
        }
        e0 h6 = c0.h(abstractC0744z, false);
        Object defaultValue = c3401a.f45477a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = AbstractC3410e.f45495a;
            interfaceC4668a = Enum.class.isAssignableFrom(cls) ? new gk.w(null, (Enum) defaultValue) : defaultValue instanceof Annotation ? new C3413h(null, (Annotation) defaultValue) : defaultValue instanceof Object[] ? new gk.i(null, (Object[]) defaultValue) : defaultValue instanceof Class ? new gk.s(null, (Class) defaultValue) : new gk.y(null, defaultValue);
        } else {
            interfaceC4668a = null;
        }
        arrayList.add(new S(bVar, null, i10, C1535g.f23178a, c2, h6, interfaceC4668a != null, false, false, abstractC0744z2 != null ? c0.h(abstractC0744z2, false) : null, ((C4327a) this.f53191b.f9360b).f52090j.c(c3401a)));
    }

    public final void y(LinkedHashSet linkedHashSet, C5435f c5435f, ArrayList arrayList, boolean z5) {
        int collectionSizeOrDefault;
        C4327a c4327a = (C4327a) this.f53191b.f9360b;
        LinkedHashSet<L> e02 = kotlin.jvm.internal.j.e0(c5435f, arrayList, linkedHashSet, this.n, c4327a.f52086f, ((Rk.l) c4327a.u).f14605d);
        if (!z5) {
            linkedHashSet.addAll(e02);
            return;
        }
        ArrayList h02 = CollectionsKt.h0(linkedHashSet, e02);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(e02, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        for (L l10 : e02) {
            L l11 = (L) Ol.l.H(l10);
            if (l11 != null) {
                l10 = C(l10, l11, h02);
            }
            arrayList2.add(l10);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0136 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(zk.C5435f r9, java.util.LinkedHashSet r10, java.util.LinkedHashSet r11, java.util.AbstractSet r12, kotlin.jvm.functions.Function1 r13) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nk.o.z(zk.f, java.util.LinkedHashSet, java.util.LinkedHashSet, java.util.AbstractSet, kotlin.jvm.functions.Function1):void");
    }
}
