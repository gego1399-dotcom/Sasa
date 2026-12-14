package Qk;

import B.V0;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.C1540l;
import bk.InterfaceC1536h;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

/* renamed from: Qk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0722c {
    public static final F A(F f6, F abbreviatedType) {
        Intrinsics.d(f6, "<this>");
        Intrinsics.d(abbreviatedType, "abbreviatedType");
        return j(f6) ? f6 : new C0720a(f6, abbreviatedType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final e0 B(e0 e0Var, AbstractC0744z abstractC0744z) {
        Intrinsics.d(e0Var, "<this>");
        if (e0Var instanceof d0) {
            return B(((d0) e0Var).s(), abstractC0744z);
        }
        if (abstractC0744z == null || Intrinsics.areEqual(abstractC0744z, e0Var)) {
            return e0Var;
        }
        if (e0Var instanceof F) {
            return new I((F) e0Var, abstractC0744z);
        }
        if (e0Var instanceof AbstractC0738t) {
            return new C0740v((AbstractC0738t) e0Var, abstractC0744z);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String format = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(format);
        }
    }

    public static final F b(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        e0 A9 = abstractC0744z.A();
        F f6 = A9 instanceof F ? (F) A9 : null;
        if (f6 != null) {
            return f6;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC0744z).toString());
    }

    public static final AbstractC0744z c(ArrayList arrayList, List list, Xj.h hVar) {
        AbstractC0744z i10 = new a0(new L(0, arrayList)).i(3, (AbstractC0744z) CollectionsKt.J(list));
        return i10 == null ? hVar.n() : i10;
    }

    public static final Tk.c d(Tk.c receiver, HashSet hashSet) {
        Tk.c d7;
        Rk.m mVar = Rk.m.f14606a;
        Q g8 = mVar.g(receiver);
        if (!hashSet.add(g8)) {
            return null;
        }
        InterfaceC1173Q s6 = Rk.g.s(g8);
        if (s6 != null) {
            Tk.c I10 = Ol.l.I(s6);
            Tk.c d8 = d(I10, hashSet);
            if (d8 != null) {
                return ((d8 instanceof Tk.d) && Rk.g.I((Tk.d) d8) && Rk.g.H(receiver) && (Rk.g.C(mVar.g(I10)) || ((I10 instanceof Tk.d) && Rk.g.I((Tk.d) I10)))) ? mVar.a(I10) : (!Rk.g.H(d8) && (receiver instanceof Tk.d) && Rk.g.F((Tk.d) receiver)) ? mVar.a(d8) : d8;
            }
            return null;
        }
        if (Rk.g.C(g8)) {
            Intrinsics.d(receiver, "$receiver");
            if (!(receiver instanceof AbstractC0744z)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(AbstractC4307q.g(kotlin.jvm.internal.w.f50902a, receiver.getClass(), sb2).toString());
            }
            F f6 = Ck.h.f((AbstractC0744z) receiver);
            if (f6 == null || (d7 = d(f6, hashSet)) == null) {
                return null;
            }
            if (!Rk.g.H(receiver)) {
                return d7;
            }
            if (!Rk.g.H(d7) && (!(d7 instanceof Tk.d) || !Rk.g.I((Tk.d) d7))) {
                return mVar.a(d7);
            }
        }
        return receiver;
    }

    public static V0 e(V0 v02, Ok.t tVar, List arguments) {
        int collectionSizeOrDefault;
        Intrinsics.d(arguments, "arguments");
        List parameters = tVar.f11554g.getParameters();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1173Q) it.next()).c3());
        }
        return new V0(v02, tVar, arguments, kotlin.collections.y.x(CollectionsKt.O0(arrayList, arguments)), 15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC0744z f(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        if (abstractC0744z instanceof d0) {
            return ((d0) abstractC0744z).d();
        }
        return null;
    }

    public static boolean g(P p10, Tk.d type, AbstractC0722c abstractC0722c) {
        O o3 = O.f12998c;
        Intrinsics.d(type, "type");
        Rk.b bVar = p10.f13003c;
        if ((bVar.I(type) && !bVar.k0(type)) || bVar.w(type)) {
            return true;
        }
        p10.b();
        ArrayDeque arrayDeque = p10.f13007g;
        Intrinsics.checkNotNull(arrayDeque);
        Zk.n nVar = p10.f13008h;
        Intrinsics.checkNotNull(nVar);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            if (nVar.f19413b > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt.T(nVar, null, null, null, null, 63)).toString());
            }
            Tk.d current = (Tk.d) arrayDeque.pop();
            Intrinsics.c(current, "current");
            if (nVar.add(current)) {
                AbstractC0722c abstractC0722c2 = bVar.k0(current) ? o3 : abstractC0722c;
                if (Intrinsics.areEqual(abstractC0722c2, o3)) {
                    abstractC0722c2 = null;
                }
                if (abstractC0722c2 == null) {
                    continue;
                } else {
                    Iterator it = bVar.f0(bVar.a0(current)).iterator();
                    while (it.hasNext()) {
                        Tk.d y6 = abstractC0722c2.y(p10, (Tk.c) it.next());
                        if ((bVar.I(y6) && !bVar.k0(y6)) || bVar.w(y6)) {
                            p10.a();
                            return true;
                        }
                        arrayDeque.add(y6);
                    }
                }
            }
        }
        p10.a();
        return false;
    }

    public static final e0 h(e0 e0Var, AbstractC0744z origin) {
        Intrinsics.d(e0Var, "<this>");
        Intrinsics.d(origin, "origin");
        return B(e0Var, f(origin));
    }

    public static boolean i(P p10, Tk.d dVar, Tk.f fVar) {
        Rk.b bVar = p10.f13003c;
        if (bVar.E(dVar)) {
            return true;
        }
        if (bVar.k0(dVar)) {
            return false;
        }
        if (p10.f13002b) {
            bVar.G(dVar);
        }
        return bVar.q0(bVar.a0(dVar), fVar);
    }

    public static final boolean j(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        e0 A9 = abstractC0744z.A();
        if (A9 instanceof Sk.f) {
            return true;
        }
        return (A9 instanceof AbstractC0738t) && (((AbstractC0738t) A9).F() instanceof Sk.f);
    }

    public static final boolean k(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        return abstractC0744z.A() instanceof AbstractC0738t;
    }

    public static final F l(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        e0 A9 = abstractC0744z.A();
        if (A9 instanceof AbstractC0738t) {
            return ((AbstractC0738t) A9).f13054b;
        }
        if (A9 instanceof F) {
            return (F) A9;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final e0 m(e0 e0Var, boolean z5) {
        Intrinsics.d(e0Var, "<this>");
        C0735p o3 = C0725f.o(e0Var, z5);
        if (o3 != null) {
            return o3;
        }
        F n = n(e0Var);
        return n != null ? n : e0Var.B(false);
    }

    public static final F n(e0 e0Var) {
        int collectionSizeOrDefault;
        C0743y c0743y;
        Q x10 = e0Var.x();
        C0743y c0743y2 = x10 instanceof C0743y ? (C0743y) x10 : null;
        if (c0743y2 != null) {
            LinkedHashSet<AbstractC0744z> linkedHashSet = c0743y2.f13063b;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            boolean z5 = false;
            for (AbstractC0744z abstractC0744z : linkedHashSet) {
                if (c0.f(abstractC0744z)) {
                    abstractC0744z = m(abstractC0744z.A(), false);
                    z5 = true;
                }
                arrayList.add(abstractC0744z);
            }
            if (z5) {
                AbstractC0744z abstractC0744z2 = c0743y2.f13062a;
                if (abstractC0744z2 == null) {
                    abstractC0744z2 = null;
                } else if (c0.f(abstractC0744z2)) {
                    abstractC0744z2 = m(abstractC0744z2.A(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                c0743y = new C0743y(linkedHashSet2);
                c0743y.f13062a = abstractC0744z2;
            } else {
                c0743y = null;
            }
            if (c0743y != null) {
                return c0743y.a();
            }
        }
        return null;
    }

    public static final F o(F f6, List newArguments, M newAttributes) {
        Intrinsics.d(f6, "<this>");
        Intrinsics.d(newArguments, "newArguments");
        Intrinsics.d(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == f6.w()) {
            return f6;
        }
        if (newArguments.isEmpty()) {
            return f6.E(newAttributes);
        }
        if (!(f6 instanceof Sk.f)) {
            return C.c(newAttributes, f6.x(), newArguments, f6.y());
        }
        Sk.f fVar = (Sk.f) f6;
        Q q5 = fVar.f15114b;
        Sk.e eVar = fVar.f15115c;
        Sk.h hVar = fVar.f15116d;
        boolean z5 = fVar.f15118f;
        String[] strArr = fVar.f15119g;
        return new Sk.f(q5, eVar, hVar, newArguments, z5, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static AbstractC0744z p(AbstractC0744z abstractC0744z, List list, InterfaceC1536h interfaceC1536h, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC1536h = abstractC0744z.getAnnotations();
        }
        Intrinsics.d(abstractC0744z, "<this>");
        if ((list.isEmpty() || list == abstractC0744z.t()) && interfaceC1536h == abstractC0744z.getAnnotations()) {
            return abstractC0744z;
        }
        M w6 = abstractC0744z.w();
        if ((interfaceC1536h instanceof C1540l) && interfaceC1536h.isEmpty()) {
            interfaceC1536h = C1535g.f23178a;
        }
        M r5 = r(w6, interfaceC1536h);
        e0 A9 = abstractC0744z.A();
        if (A9 instanceof AbstractC0738t) {
            AbstractC0738t abstractC0738t = (AbstractC0738t) A9;
            return C.a(o(abstractC0738t.f13054b, list, r5), o(abstractC0738t.f13055c, list, r5));
        }
        if (A9 instanceof F) {
            return o((F) A9, list, r5);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ F q(F f6, List list, M m, int i10) {
        if ((i10 & 1) != 0) {
            list = f6.t();
        }
        if ((i10 & 2) != 0) {
            m = f6.w();
        }
        return o(f6, list, m);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final Qk.M r(Qk.M r5, bk.InterfaceC1536h r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r5, r0)
            bk.h r0 = Qk.AbstractC0731l.a(r5)
            if (r0 != r6) goto Lc
            return r5
        Lc:
            B.Z0 r0 = Qk.AbstractC0731l.f13044b
            Rj.x[] r1 = Qk.AbstractC0731l.f13043a
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r0 = r0.getValue(r5, r1)
            Qk.k r0 = (Qk.C0730k) r0
            if (r0 == 0) goto L5f
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L22
            goto L50
        L22:
            Wk.a r1 = r5.f18049a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r1.next()
            r4 = r3
            Qk.k r4 = (Qk.C0730k) r4
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 != 0) goto L2d
            r2.add(r3)
            goto L2d
        L44:
            int r0 = r2.size()
            Wk.a r1 = r5.f18049a
            int r1 = r1.f()
            if (r0 != r1) goto L52
        L50:
            r0 = r5
            goto L5b
        L52:
            io.sentry.internal.debugmeta.b r0 = Qk.M.f12994b
            r0.getClass()
            Qk.M r0 = io.sentry.internal.debugmeta.b.E(r2)
        L5b:
            if (r0 != 0) goto L5e
            goto L5f
        L5e:
            r5 = r0
        L5f:
            java.util.Iterator r0 = r6.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L70
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L70
            goto L8b
        L70:
            Qk.k r0 = new Qk.k
            r0.<init>(r6)
            io.sentry.internal.debugmeta.b r6 = Qk.M.f12994b
            java.lang.Class<Qk.k> r1 = Qk.C0730k.class
            kotlin.jvm.internal.x r2 = kotlin.jvm.internal.w.f50902a
            Rj.d r1 = r2.b(r1)
            int r6 = r6.H(r1)
            Wk.a r1 = r5.f18049a
            java.lang.Object r6 = r1.get(r6)
            if (r6 == 0) goto L8c
        L8b:
            return r5
        L8c:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L9c
            Qk.M r5 = new Qk.M
            java.util.List r6 = kotlin.collections.o.h(r0)
            r5.<init>(r6)
            return r5
        L9c:
            java.util.List r5 = kotlin.collections.CollectionsKt.G0(r5)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.List r5 = kotlin.collections.CollectionsKt.plus(r5, r0)
            Qk.M r5 = io.sentry.internal.debugmeta.b.E(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.AbstractC0722c.r(Qk.M, bk.h):Qk.M");
    }

    public static final AbstractC0744z s(InterfaceC1173Q interfaceC1173Q) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Intrinsics.d(interfaceC1173Q, "<this>");
        InterfaceC1191j j10 = interfaceC1173Q.j();
        Intrinsics.c(j10, "this.containingDeclaration");
        if (j10 instanceof InterfaceC1189h) {
            List parameters = ((InterfaceC1189h) j10).v().getParameters();
            Intrinsics.c(parameters, "descriptor.typeConstructor.parameters");
            List list = parameters;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Q v10 = ((InterfaceC1173Q) it.next()).v();
                Intrinsics.c(v10, "it.typeConstructor");
                arrayList.add(v10);
            }
            List upperBounds = interfaceC1173Q.getUpperBounds();
            Intrinsics.c(upperBounds, "upperBounds");
            return c(arrayList, upperBounds, Gk.e.e(interfaceC1173Q));
        }
        if (!(j10 instanceof InterfaceC1201t)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC1201t) j10).getTypeParameters();
        Intrinsics.c(typeParameters, "descriptor.typeParameters");
        List list2 = typeParameters;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Q v11 = ((InterfaceC1173Q) it2.next()).v();
            Intrinsics.c(v11, "it.typeConstructor");
            arrayList2.add(v11);
        }
        List upperBounds2 = interfaceC1173Q.getUpperBounds();
        Intrinsics.c(upperBounds2, "upperBounds");
        return c(arrayList2, upperBounds2, Gk.e.e(interfaceC1173Q));
    }

    public static boolean t(Rk.b bVar, Tk.d dVar, Tk.d dVar2) {
        int i10;
        if (bVar.Z(dVar) == bVar.Z(dVar2) && bVar.k0(dVar) == bVar.k0(dVar2)) {
            if ((bVar.K(dVar) == null) == (bVar.K(dVar2) == null) && bVar.q0(bVar.a0(dVar), bVar.a0(dVar2))) {
                if (!bVar.e0(dVar, dVar2)) {
                    int Z10 = bVar.Z(dVar);
                    for (0; i10 < Z10; i10 + 1) {
                        U f6 = bVar.f(dVar, i10);
                        U f10 = bVar.f(dVar2, i10);
                        i10 = (bVar.m(f6) == bVar.m(f10) && (bVar.m(f6) || (bVar.q(f6) == bVar.q(f10) && u(bVar, bVar.h0(f6), bVar.h0(f10))))) ? i10 + 1 : 0;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean u(Rk.b bVar, Tk.c cVar, Tk.c cVar2) {
        if (cVar == cVar2) {
            return true;
        }
        F u = bVar.u(cVar);
        F u6 = bVar.u(cVar2);
        if (u != null && u6 != null) {
            return t(bVar, u, u6);
        }
        AbstractC0738t l02 = bVar.l0(cVar);
        AbstractC0738t l03 = bVar.l0(cVar2);
        return l02 != null && l03 != null && t(bVar, bVar.n(l02), bVar.n(l03)) && t(bVar, bVar.r0(l02), bVar.r0(l03));
    }

    public static a0 v(List list, X x10, InterfaceC1191j interfaceC1191j, ArrayList arrayList) {
        if (x10 == null) {
            a(1);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        a0 w6 = w(list, x10, interfaceC1191j, arrayList, null);
        if (w6 != null) {
            return w6;
        }
        throw new AssertionError("Substitution failed");
    }

    public static a0 w(List list, X x10, InterfaceC1191j interfaceC1191j, List list2, boolean[] zArr) {
        if (x10 == null) {
            a(6);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(7);
            throw null;
        }
        if (list2 == null) {
            a(8);
            throw null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) it.next();
            dk.P g32 = dk.P.g3(interfaceC1191j, interfaceC1173Q.getAnnotations(), interfaceC1173Q.R(), interfaceC1173Q.X(), interfaceC1173Q.getName(), i10, interfaceC1173Q.y0());
            hashMap.put(interfaceC1173Q.v(), new V(1, g32.m()));
            hashMap2.put(interfaceC1173Q, g32);
            list2.add(g32);
            i10++;
        }
        L l10 = new L(1, hashMap);
        a0 e10 = a0.e(x10, l10);
        a0 e11 = a0.e(new Dk.d(x10, 1), l10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            InterfaceC1173Q interfaceC1173Q2 = (InterfaceC1173Q) it2.next();
            dk.P p10 = (dk.P) hashMap2.get(interfaceC1173Q2);
            for (AbstractC0744z abstractC0744z : interfaceC1173Q2.getUpperBounds()) {
                InterfaceC1188g j10 = abstractC0744z.x().j();
                AbstractC0744z i11 = (((j10 instanceof InterfaceC1173Q) && Ol.l.M((InterfaceC1173Q) j10, null, 6)) ? e10 : e11).i(3, abstractC0744z);
                if (i11 == null) {
                    return null;
                }
                if (i11 != abstractC0744z && zArr != null) {
                    zArr[0] = true;
                }
                if (p10.f42809l) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + p10.i3());
                }
                if (!j(i11)) {
                    p10.f42808k.add(i11);
                }
            }
            if (p10.f42809l) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + p10.i3());
            }
            p10.f42809l = true;
        }
        return e10;
    }

    public static final M x(InterfaceC1536h interfaceC1536h) {
        Intrinsics.d(interfaceC1536h, "<this>");
        if (interfaceC1536h.isEmpty()) {
            M.f12994b.getClass();
            return M.f12995c;
        }
        io.sentry.internal.debugmeta.b bVar = M.f12994b;
        List h6 = kotlin.collections.o.h(new C0730k(interfaceC1536h));
        bVar.getClass();
        return io.sentry.internal.debugmeta.b.E(h6);
    }

    public static final F z(AbstractC0744z abstractC0744z) {
        Intrinsics.d(abstractC0744z, "<this>");
        e0 A9 = abstractC0744z.A();
        if (A9 instanceof AbstractC0738t) {
            return ((AbstractC0738t) A9).f13055c;
        }
        if (A9 instanceof F) {
            return (F) A9;
        }
        throw new NoWhenBranchMatchedException();
    }

    public abstract Tk.d y(P p10, Tk.c cVar);
}
