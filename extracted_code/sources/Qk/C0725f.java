package Qk;

import B.V0;
import Rd.A0;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import bk.InterfaceC1529a;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import dk.C3008d;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0725f {

    /* renamed from: a, reason: collision with root package name */
    public static final C0725f f13034a = new C0725f();

    public static final boolean b(Rk.b bVar, Tk.d dVar) {
        if (bVar.A(dVar)) {
            return true;
        }
        if (!(dVar instanceof Tk.b)) {
            return false;
        }
        U X10 = bVar.X(bVar.O((Tk.b) dVar));
        return !bVar.m(X10) && bVar.A(bVar.H(bVar.h0(X10)));
    }

    public static final boolean c(Rk.b bVar, P p10, Tk.d dVar, Tk.d dVar2, boolean z5) {
        Collection<Tk.c> n02 = bVar.n0(dVar);
        if ((n02 instanceof Collection) && n02.isEmpty()) {
            return false;
        }
        for (Tk.c cVar : n02) {
            if (Intrinsics.areEqual(bVar.g(cVar), bVar.a0(dVar2))) {
                return true;
            }
            if (z5 && m(f13034a, p10, dVar2, cVar)) {
                return true;
            }
        }
        return false;
    }

    public static List d(P p10, Tk.d dVar, Tk.f fVar) {
        AbstractC0722c c2;
        O o3 = O.f12998c;
        Rk.b bVar = p10.f13003c;
        bVar.U(dVar, fVar);
        if (!bVar.F(fVar) && bVar.I(dVar)) {
            return CollectionsKt.emptyList();
        }
        if (bVar.W(fVar)) {
            if (!bVar.q0(bVar.a0(dVar), fVar)) {
                return CollectionsKt.emptyList();
            }
            F b0 = bVar.b0(dVar);
            if (b0 != null) {
                dVar = b0;
            }
            return kotlin.collections.o.h(dVar);
        }
        Zk.l lVar = new Zk.l();
        p10.b();
        ArrayDeque arrayDeque = p10.f13007g;
        Intrinsics.checkNotNull(arrayDeque);
        Zk.n nVar = p10.f13008h;
        Intrinsics.checkNotNull(nVar);
        arrayDeque.push(dVar);
        while (!arrayDeque.isEmpty()) {
            if (nVar.f19413b > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + dVar + ". Supertypes = " + CollectionsKt.T(nVar, null, null, null, null, 63)).toString());
            }
            Tk.d current = (Tk.d) arrayDeque.pop();
            Intrinsics.c(current, "current");
            if (nVar.add(current)) {
                F b02 = bVar.b0(current);
                if (b02 == null) {
                    b02 = current;
                }
                if (bVar.q0(bVar.a0(b02), fVar)) {
                    lVar.add(b02);
                    c2 = o3;
                } else {
                    c2 = bVar.Z(b02) == 0 ? O.f12997b : bVar.c(b02);
                }
                if (Intrinsics.areEqual(c2, o3)) {
                    c2 = null;
                }
                if (c2 != null) {
                    Iterator it = bVar.f0(bVar.a0(current)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(c2.y(p10, (Tk.c) it.next()));
                    }
                }
            }
        }
        p10.a();
        return lVar;
    }

    public static List e(P p10, Tk.d dVar, Tk.f fVar) {
        int i10;
        List d7 = d(p10, dVar, fVar);
        Rk.b bVar = p10.f13003c;
        if (d7.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : d7) {
                Tk.e d02 = bVar.d0((Tk.d) obj);
                int s6 = bVar.s(d02);
                while (true) {
                    if (i10 >= s6) {
                        arrayList.add(obj);
                        break;
                    }
                    i10 = bVar.l0(bVar.h0(bVar.l(d02, i10))) == null ? i10 + 1 : 0;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return d7;
    }

    public static boolean g(P p10, Tk.c a2, Tk.c b7) {
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        Rk.b bVar = p10.f13003c;
        if (a2 == b7) {
            return true;
        }
        if (k(bVar, a2) && k(bVar, b7)) {
            e0 c2 = p10.c(p10.d(a2));
            e0 c4 = p10.c(p10.d(b7));
            F R5 = bVar.R(c2);
            if (!bVar.q0(bVar.g(c2), bVar.g(c4))) {
                return false;
            }
            if (bVar.Z(R5) == 0) {
                return bVar.o0(c2) || bVar.o0(c4) || bVar.k0(R5) == bVar.k0(bVar.R(c4));
            }
        }
        C0725f c0725f = f13034a;
        return m(c0725f, p10, a2, b7) && m(c0725f, p10, b7, a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        return r6.v(r6.g(r7), r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ak.InterfaceC1173Q j(Rk.b r6, Tk.c r7, Tk.c r8) {
        /*
            int r0 = r6.Z(r7)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L66
            Qk.U r4 = r6.f(r7, r2)
            boolean r5 = r6.m(r4)
            if (r5 != 0) goto L14
            r3 = r4
        L14:
            if (r3 == 0) goto L63
            Qk.e0 r3 = r6.h0(r3)
            if (r3 != 0) goto L1d
            goto L63
        L1d:
            Qk.F r4 = r6.R(r3)
            Tk.d r4 = r6.o(r4)
            boolean r4 = r6.t0(r4)
            if (r4 == 0) goto L3b
            Qk.F r4 = r6.R(r8)
            Tk.d r4 = r6.o(r4)
            boolean r4 = r6.t0(r4)
            if (r4 == 0) goto L3b
            r4 = 1
            goto L3c
        L3b:
            r4 = r1
        L3c:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r8)
            if (r5 != 0) goto L5a
            if (r4 == 0) goto L53
            Qk.Q r4 = r6.g(r3)
            Qk.Q r5 = r6.g(r8)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L53
            goto L5a
        L53:
            ak.Q r3 = j(r6, r3, r8)
            if (r3 == 0) goto L63
            return r3
        L5a:
            Qk.Q r7 = r6.g(r7)
            ak.Q r6 = r6.v(r7, r2)
            return r6
        L63:
            int r2 = r2 + 1
            goto L6
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.C0725f.j(Rk.b, Tk.c, Tk.c):ak.Q");
    }

    public static boolean k(Rk.b bVar, Tk.c cVar) {
        if (!bVar.Q(bVar.g(cVar))) {
            return false;
        }
        bVar.B(cVar);
        return (bVar.w(cVar) || bVar.g0(cVar) || !Intrinsics.areEqual(bVar.a0(bVar.R(cVar)), bVar.a0(bVar.H(cVar)))) ? false : true;
    }

    public static boolean l(P p10, Tk.e capturedSubArguments, Tk.d dVar) {
        boolean m;
        Intrinsics.d(capturedSubArguments, "capturedSubArguments");
        Rk.b bVar = p10.f13003c;
        Q a02 = bVar.a0(dVar);
        int s6 = bVar.s(capturedSubArguments);
        int c0 = bVar.c0(a02);
        if (s6 == c0 && s6 == bVar.Z(dVar)) {
            for (int i10 = 0; i10 < c0; i10++) {
                U f6 = bVar.f(dVar, i10);
                if (!bVar.m(f6)) {
                    e0 h02 = bVar.h0(f6);
                    U l10 = bVar.l(capturedSubArguments, i10);
                    bVar.q(l10);
                    e0 h03 = bVar.h0(l10);
                    int y6 = bVar.y(bVar.v(a02, i10));
                    int q5 = bVar.q(f6);
                    AbstractC3533l.p(y6, "declared");
                    AbstractC3533l.p(q5, "useSite");
                    if (y6 == 3) {
                        y6 = q5;
                    } else if (q5 != 3 && y6 != q5) {
                        y6 = 0;
                    }
                    if (y6 == 0) {
                        return p10.f13001a;
                    }
                    if (y6 == 3) {
                        n(bVar, h03, h02);
                        n(bVar, h02, h03);
                    }
                    int i11 = p10.f13006f;
                    if (i11 > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + h03).toString());
                    }
                    p10.f13006f = i11 + 1;
                    int d7 = AbstractC3328c.d(y6);
                    C0725f c0725f = f13034a;
                    if (d7 == 0) {
                        m = m(c0725f, p10, h02, h03);
                    } else if (d7 == 1) {
                        m = m(c0725f, p10, h03, h02);
                    } else {
                        if (d7 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        m = g(p10, h03, h02);
                    }
                    p10.f13006f--;
                    if (!m) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:272:0x02d1, code lost:
    
        r5 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x02cf, code lost:
    
        if (c(r3, r26, r6, r5, true) != false) goto L169;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02da  */
    /* JADX WARN: Type inference failed for: r3v0, types: [Rk.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m(Qk.C0725f r25, Qk.P r26, Tk.c r27, Tk.c r28) {
        /*
            Method dump skipped, instructions count: 1429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.C0725f.m(Qk.f, Qk.P, Tk.c, Tk.c):boolean");
    }

    public static void n(Rk.b bVar, Tk.c cVar, Tk.c cVar2) {
        InterfaceC1529a u = bVar.u(cVar);
        if (u instanceof Tk.b) {
            Tk.b bVar2 = (Tk.b) u;
            if (!bVar.A0(bVar2) && bVar.m(bVar.X(bVar.O(bVar2))) && bVar.j(bVar2) == 1) {
                bVar.g(cVar2);
            }
        }
    }

    public static C0735p o(e0 type, boolean z5) {
        boolean z6;
        Intrinsics.d(type, "type");
        if (type instanceof C0735p) {
            return (C0735p) type;
        }
        type.x();
        if ((type.x().j() instanceof InterfaceC1173Q) || (type instanceof Rk.h)) {
            InterfaceC1188g j10 = type.x().j();
            dk.P p10 = j10 instanceof dk.P ? (dk.P) j10 : null;
            z6 = true;
            if (p10 == null || p10.f42809l) {
                z6 = (z5 && (type.x().j() instanceof InterfaceC1173Q)) ? c0.f(type) : true ^ AbstractC0722c.g(Rk.g.l(false, null, 24), AbstractC0722c.l(type), O.f12997b);
            }
        } else {
            z6 = false;
        }
        if (!z6) {
            return null;
        }
        if (type instanceof AbstractC0738t) {
            AbstractC0738t abstractC0738t = (AbstractC0738t) type;
            Intrinsics.areEqual(abstractC0738t.f13054b.x(), abstractC0738t.f13055c.x());
        }
        return new C0735p(AbstractC0722c.l(type).B(false), z5);
    }

    public void a(InterfaceC1536h interfaceC1536h, InterfaceC1536h interfaceC1536h2) {
        HashSet hashSet = new HashSet();
        Iterator it = interfaceC1536h.iterator();
        while (it.hasNext()) {
            hashSet.add(((InterfaceC1530b) it.next()).c());
        }
        Iterator it2 = interfaceC1536h2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((InterfaceC1530b) it2.next()).c());
        }
    }

    public X f(Q typeConstructor, List arguments) {
        int collectionSizeOrDefault;
        Intrinsics.d(typeConstructor, "typeConstructor");
        Intrinsics.d(arguments, "arguments");
        List parameters = typeConstructor.getParameters();
        Intrinsics.c(parameters, "typeConstructor.parameters");
        InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) CollectionsKt.W(parameters);
        if (interfaceC1173Q == null || !interfaceC1173Q.E0()) {
            return new C0741w((InterfaceC1173Q[]) parameters.toArray(new InterfaceC1173Q[0]), (U[]) arguments.toArray(new U[0]), false);
        }
        List parameters2 = typeConstructor.getParameters();
        Intrinsics.c(parameters2, "typeConstructor.parameters");
        List list = parameters2;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1173Q) it.next()).v());
        }
        return new L(1, kotlin.collections.y.x(CollectionsKt.O0(arrayList, arguments)));
    }

    public F h(V0 v02, M m, boolean z5, int i10, boolean z6) {
        M E10;
        Ok.t tVar = (Ok.t) v02.f1077b;
        U i11 = i(new V(1, tVar.f3()), v02, null, i10);
        AbstractC0744z b7 = i11.b();
        Intrinsics.c(b7, "expandedProjection.type");
        F b8 = AbstractC0722c.b(b7);
        if (AbstractC0722c.j(b8)) {
            return b8;
        }
        i11.a();
        a(b8.getAnnotations(), AbstractC0731l.a(m));
        if (!AbstractC0722c.j(b8)) {
            if (AbstractC0722c.j(b8)) {
                E10 = b8.w();
            } else {
                M other = b8.w();
                io.sentry.internal.debugmeta.b bVar = M.f12994b;
                Intrinsics.d(other, "other");
                if (m.isEmpty() && other.isEmpty()) {
                    E10 = m;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection values = ((ConcurrentHashMap) bVar.f49152b).values();
                    Intrinsics.c(values, "idPerType.values");
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        C0730k c0730k = (C0730k) m.f18049a.get(intValue);
                        C0730k c0730k2 = (C0730k) other.f18049a.get(intValue);
                        if (c0730k != null) {
                            if (c0730k2 != null) {
                                c0730k = new C0730k(Hf.c.v(c0730k.f13042a, c0730k2.f13042a));
                            }
                            c0730k2 = c0730k;
                        } else if (c0730k2 == null) {
                            c0730k2 = null;
                        } else if (c0730k != null) {
                            c0730k2 = new C0730k(Hf.c.v(c0730k2.f13042a, c0730k.f13042a));
                        }
                        A0.c(arrayList, c0730k2);
                    }
                    E10 = io.sentry.internal.debugmeta.b.E(arrayList);
                }
            }
            b8 = AbstractC0722c.q(b8, null, E10, 1);
        }
        F j10 = c0.j(b8, z5);
        if (!z6) {
            return j10;
        }
        C3008d c3008d = tVar.f11554g;
        Intrinsics.c(c3008d, "descriptor.typeConstructor");
        return AbstractC0722c.A(j10, C.d(Jk.n.f8587b, m, c3008d, (List) v02.f1078c, z5));
    }

    public U i(U u, V0 v02, InterfaceC1173Q interfaceC1173Q, int i10) {
        int i11;
        int collectionSizeOrDefault;
        Ok.t tVar = (Ok.t) v02.f1077b;
        if (i10 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + tVar.getName());
        }
        if (u.c()) {
            Intrinsics.checkNotNull(interfaceC1173Q);
            return c0.k(interfaceC1173Q);
        }
        AbstractC0744z b7 = u.b();
        Intrinsics.c(b7, "underlyingProjection.type");
        Q constructor = b7.x();
        Intrinsics.d(constructor, "constructor");
        InterfaceC1188g j10 = constructor.j();
        U u6 = j10 instanceof InterfaceC1173Q ? (U) ((Map) v02.f1079d).get(j10) : null;
        if (u6 == null) {
            F b8 = AbstractC0722c.b(u.b().A());
            if (!AbstractC0722c.j(b8)) {
                Uk.b predicate = Uk.b.f16409c;
                Intrinsics.d(predicate, "predicate");
                if (c0.d(b8, predicate, null)) {
                    Q x10 = b8.x();
                    InterfaceC1188g j11 = x10.j();
                    x10.getParameters().size();
                    b8.t().size();
                    if (!(j11 instanceof InterfaceC1173Q)) {
                        int i12 = 0;
                        if (j11 instanceof Ok.t) {
                            Ok.t tVar2 = (Ok.t) j11;
                            if (v02.F(tVar2)) {
                                String str = tVar2.getName().f59215a;
                                Intrinsics.c(str, "typeDescriptor.name.toString()");
                                return new V(1, Sk.i.c(Sk.h.RECURSIVE_TYPE_ALIAS, str));
                            }
                            List t9 = b8.t();
                            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(t9, 10);
                            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                            for (Object obj : t9) {
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                arrayList.add(i((U) obj, v02, (InterfaceC1173Q) x10.getParameters().get(i12), i10 + 1));
                                i12 = i13;
                            }
                            return new V(u.a(), AbstractC0722c.A(h(AbstractC0722c.e(v02, tVar2, arrayList), b8.w(), b8.y(), i10 + 1, false), p(b8, v02, i10)));
                        }
                        F p10 = p(b8, v02, i10);
                        a0.d(p10);
                        for (Object obj2 : p10.t()) {
                            int i14 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            U u10 = (U) obj2;
                            if (!u10.c()) {
                                AbstractC0744z b10 = u10.b();
                                Intrinsics.c(b10, "substitutedArgument.type");
                                Uk.a predicate2 = Uk.a.f16408c;
                                Intrinsics.d(predicate2, "predicate");
                                if (!c0.d(b10, predicate2, null)) {
                                }
                            }
                            i12 = i14;
                        }
                        return new V(u.a(), p10);
                    }
                }
            }
            return u;
        }
        if (u6.c()) {
            Intrinsics.checkNotNull(interfaceC1173Q);
            return c0.k(interfaceC1173Q);
        }
        e0 A9 = u6.b().A();
        int a2 = u6.a();
        AbstractC3533l.z(a2, "argument.projectionKind");
        int a10 = u.a();
        AbstractC3533l.z(a10, "underlyingProjection.projectionKind");
        if (a10 != a2 && a10 != 1 && a2 == 1) {
            a2 = a10;
        }
        if (interfaceC1173Q == null || (i11 = interfaceC1173Q.X()) == 0) {
            i11 = 1;
        }
        if (i11 != a2 && i11 != 1 && a2 == 1) {
            a2 = 1;
        }
        a(b7.getAnnotations(), A9.getAnnotations());
        F j12 = c0.j(AbstractC0722c.b(A9), b7.y());
        M w6 = b7.w();
        if (!AbstractC0722c.j(j12)) {
            if (AbstractC0722c.j(j12)) {
                w6 = j12.w();
            } else {
                M other = j12.w();
                w6.getClass();
                io.sentry.internal.debugmeta.b bVar = M.f12994b;
                Intrinsics.d(other, "other");
                if (!w6.isEmpty() || !other.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Collection values = ((ConcurrentHashMap) bVar.f49152b).values();
                    Intrinsics.c(values, "idPerType.values");
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        C0730k c0730k = (C0730k) w6.f18049a.get(intValue);
                        C0730k c0730k2 = (C0730k) other.f18049a.get(intValue);
                        if (c0730k != null) {
                            if (c0730k2 != null) {
                                c0730k = new C0730k(Hf.c.v(c0730k.f13042a, c0730k2.f13042a));
                            }
                            c0730k2 = c0730k;
                        } else if (c0730k2 == null) {
                            c0730k2 = null;
                        } else if (c0730k != null) {
                            c0730k2 = new C0730k(Hf.c.v(c0730k2.f13042a, c0730k.f13042a));
                        }
                        A0.c(arrayList2, c0730k2);
                    }
                    w6 = io.sentry.internal.debugmeta.b.E(arrayList2);
                }
            }
            j12 = AbstractC0722c.q(j12, null, w6, 1);
        }
        return new V(a2, j12);
    }

    public F p(F f6, V0 v02, int i10) {
        int collectionSizeOrDefault;
        Q x10 = f6.x();
        List t9 = f6.t();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(t9, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        int i11 = 0;
        for (Object obj : t9) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            U u = (U) obj;
            U i13 = i(u, v02, (InterfaceC1173Q) x10.getParameters().get(i11), i10 + 1);
            if (!i13.c()) {
                i13 = new V(i13.a(), c0.i(i13.b(), u.b().y()));
            }
            arrayList.add(i13);
            i11 = i12;
        }
        return AbstractC0722c.q(f6, arrayList, null, 2);
    }
}
