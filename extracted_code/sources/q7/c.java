package q7;

import Gk.e;
import Kj.n;
import Ok.t;
import Ol.l;
import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.C0743y;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.U;
import Rk.g;
import Xj.h;
import Xj.j;
import Xj.m;
import Xj.o;
import Zj.d;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import android.view.DragEvent;
import bk.InterfaceC1536h;
import dk.C3002B;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import jk.AbstractC3960B;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import mi.AbstractC4307q;
import nc.C4417u;
import nf.C4430a;
import o2.C4479d;
import qj.AbstractC4667a;
import rh.InterfaceC4723b;
import sk.C4810f;
import sk.C4813i;
import sk.C4814j;
import sk.r;
import ug.C4953z;
import xl.AbstractC5236d;
import xl.C5235c;
import xl.C5241i;
import xl.EnumC5233a;
import xl.k;
import xl.s;
import za.i;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zl.AbstractC5440a;

/* loaded from: classes3.dex */
public abstract class c implements InterfaceC4723b {
    public static s a(Function1 builderAction) {
        C5235c from = AbstractC5236d.f57785d;
        Intrinsics.d(from, "from");
        Intrinsics.d(builderAction, "builderAction");
        C5241i c5241i = new C5241i();
        k kVar = from.f57786a;
        c5241i.f57795a = kVar.f57802a;
        c5241i.f57796b = kVar.f57806e;
        c5241i.f57797c = kVar.f57803b;
        c5241i.f57798d = kVar.f57804c;
        String str = kVar.f57807f;
        c5241i.f57799e = kVar.f57808g;
        String str2 = kVar.f57809h;
        EnumC5233a enumC5233a = kVar.f57812k;
        boolean z5 = kVar.f57811j;
        c5241i.f57800f = kVar.f57810i;
        c5241i.f57801g = kVar.f57805d;
        C4417u module = from.f57787b;
        builderAction.invoke(c5241i);
        if (!Intrinsics.areEqual(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        k kVar2 = new k(c5241i.f57795a, c5241i.f57797c, c5241i.f57798d, c5241i.f57801g, c5241i.f57796b, str, c5241i.f57799e, str2, c5241i.f57800f, z5, enumC5233a);
        Intrinsics.d(module, "module");
        s sVar = new s(kVar2, module);
        if (Intrinsics.areEqual(module, AbstractC5440a.f59243a)) {
            return sVar;
        }
        EnumC5233a enumC5233a2 = EnumC5233a.f57779a;
        return sVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (r1.f59216b == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String b(ak.InterfaceC1186e r3, sk.C4810f r4) {
        /*
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            java.lang.String r0 = "typeMappingConfiguration"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            ak.j r0 = r3.j()
            java.lang.String r1 = "klass.containingDeclaration"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            zk.f r1 = r3.getName()
            if (r1 == 0) goto L20
            zk.f r2 = zk.AbstractC5437h.f59218a
            boolean r2 = r1.f59216b
            if (r2 != 0) goto L20
            goto L22
        L20:
            zk.f r1 = zk.AbstractC5437h.f59220c
        L22:
            java.lang.String r1 = r1.c()
            boolean r2 = r0 instanceof ak.InterfaceC1160D
            if (r2 == 0) goto L56
            ak.D r0 = (ak.InterfaceC1160D) r0
            dk.C r0 = (dk.AbstractC3003C) r0
            zk.c r3 = r0.f42759e
            boolean r4 = r3.d()
            if (r4 == 0) goto L37
            return r1
        L37:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r3 = r3.b()
            r0 = 46
            r2 = 47
            java.lang.String r3 = kotlin.text.p.j1(r3, r0, r2)
            r4.append(r3)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            return r3
        L56:
            boolean r2 = r0 instanceof ak.InterfaceC1186e
            if (r2 == 0) goto L5e
            r2 = r0
            ak.e r2 = (ak.InterfaceC1186e) r2
            goto L5f
        L5e:
            r2 = 0
        L5f:
            if (r2 == 0) goto L7a
            java.lang.String r3 = b(r2, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r3 = 36
            r4.append(r3)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            return r3
        L7a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected container: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " for "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: q7.c.b(ak.e, sk.f):java.lang.String");
    }

    public static C4953z c(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new C4953z((String) obj, (byte[]) list.get(1), (List) list.get(2));
    }

    public static final long d(C4479d c4479d) {
        DragEvent dragEvent = (DragEvent) c4479d.f53358b;
        float x10 = dragEvent.getX();
        float y6 = dragEvent.getY();
        return (Float.floatToRawIntBits(x10) << 32) | (Float.floatToRawIntBits(y6) & 4294967295L);
    }

    public static final Object e(AbstractC0744z kotlinType, r rVar, n writeGenericType) {
        C4813i d7;
        AbstractC0744z abstractC0744z;
        r rVar2;
        Object e10;
        int d8;
        C4814j c4814j;
        boolean z5;
        AbstractC0738t g8;
        int collectionSizeOrDefault;
        C4810f c4810f = C4810f.f54921d;
        Intrinsics.d(kotlinType, "kotlinType");
        boolean z6 = rVar.f54942c;
        Intrinsics.d(writeGenericType, "writeGenericType");
        if (i.Y(kotlinType)) {
            C3002B c3002b = o.f18488a;
            i.Y(kotlinType);
            h D10 = l.D(kotlinType);
            InterfaceC1536h annotations = kotlinType.getAnnotations();
            AbstractC0744z P5 = i.P(kotlinType);
            List A9 = i.A(kotlinType);
            List S6 = i.S(kotlinType);
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(S6, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = S6.iterator();
            while (it.hasNext()) {
                arrayList.add(((U) it.next()).b());
            }
            M.f12994b.getClass();
            M m = M.f12995c;
            Q v10 = o.f18488a.v();
            i.U(kotlinType);
            AbstractC0744z b7 = ((U) CollectionsKt.V(kotlinType.t())).b();
            Intrinsics.c(b7, "arguments.last().type");
            return e(i.n(D10, annotations, P5, A9, CollectionsKt.plus(arrayList, C.c(m, v10, kotlin.collections.o.h(l.m(b7)), false)), l.D(kotlinType).n(), false).B(kotlinType.y()), rVar, writeGenericType);
        }
        F h6 = g.h(kotlinType);
        if (h6 == null && ((g8 = g.g(kotlinType)) == null || (h6 = g.N(g8)) == null)) {
            h6 = g.h(kotlinType);
            Intrinsics.checkNotNull(h6);
        }
        Q receiver = g.W(h6);
        Object obj = null;
        if (g.y(receiver)) {
            Intrinsics.d(receiver, "$receiver");
            if (!(receiver instanceof Q)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb2).toString());
            }
            InterfaceC1188g j10 = receiver.j();
            Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            j s6 = h.s((InterfaceC1186e) j10);
            if (s6 != null) {
                switch (s6) {
                    case BOOLEAN:
                        c4814j = sk.k.f54928a;
                        break;
                    case CHAR:
                        c4814j = sk.k.f54929b;
                        break;
                    case BYTE:
                        c4814j = sk.k.f54930c;
                        break;
                    case SHORT:
                        c4814j = sk.k.f54931d;
                        break;
                    case INT:
                        c4814j = sk.k.f54932e;
                        break;
                    case FLOAT:
                        c4814j = sk.k.f54933f;
                        break;
                    case LONG:
                        c4814j = sk.k.f54934g;
                        break;
                    case DOUBLE:
                        c4814j = sk.k.f54935h;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (!g.H(kotlinType)) {
                    C5432c ENHANCED_NULLABILITY_ANNOTATION = AbstractC3960B.f50170p;
                    Intrinsics.c(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (!g.u(kotlinType, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z5 = false;
                        obj = AbstractC4667a.a(c4814j, z5);
                    }
                }
                z5 = true;
                obj = AbstractC4667a.a(c4814j, z5);
            } else {
                Intrinsics.d(receiver, "$receiver");
                if (!(receiver instanceof Q)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(", ");
                    throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb3).toString());
                }
                InterfaceC1188g j11 = receiver.j();
                Intrinsics.b(j11, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                j q5 = h.q((InterfaceC1186e) j11);
                if (q5 != null) {
                    StringBuilder sb4 = new StringBuilder("[");
                    Hk.c cVar = (Hk.c) Hk.c.f6691o.get(q5);
                    if (cVar == null) {
                        Hk.c.a(4);
                        throw null;
                    }
                    sb4.append(cVar.c());
                    obj = C4810f.b(sb4.toString());
                } else {
                    Intrinsics.d(receiver, "$receiver");
                    if (!(receiver instanceof Q)) {
                        StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb5.append(receiver);
                        sb5.append(", ");
                        throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb5).toString());
                    }
                    InterfaceC1188g j12 = receiver.j();
                    if (j12 != null && h.I(j12)) {
                        Intrinsics.d(receiver, "$receiver");
                        if (!(receiver instanceof Q)) {
                            StringBuilder sb6 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb6.append(receiver);
                            sb6.append(", ");
                            throw new IllegalArgumentException(AbstractC4307q.g(w.f50902a, receiver.getClass(), sb6).toString());
                        }
                        InterfaceC1188g j13 = receiver.j();
                        Intrinsics.b(j13, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        C5434e h10 = e.h((InterfaceC1186e) j13);
                        String str = d.f19336a;
                        C5431b f6 = d.f(h10);
                        if (f6 != null) {
                            if (!rVar.f54946g) {
                                List list = d.n;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (Intrinsics.areEqual(((Zj.c) it2.next()).f19333a, f6)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            String e11 = Hk.b.b(f6).e();
                            Intrinsics.c(e11, "byClassId(classId).internalName");
                            obj = C4810f.d(e11);
                        }
                    }
                }
            }
        }
        if (obj != null) {
            Object a2 = AbstractC4667a.a(obj, rVar.f54940a);
            writeGenericType.invoke(kotlinType, a2, rVar);
            return a2;
        }
        Q x10 = kotlinType.x();
        if (x10 instanceof C0743y) {
            C0743y c0743y = (C0743y) x10;
            AbstractC0744z abstractC0744z2 = c0743y.f13062a;
            if (abstractC0744z2 != null) {
                return e(l.b0(abstractC0744z2), rVar, writeGenericType);
            }
            LinkedHashSet types = c0743y.f13063b;
            Intrinsics.d(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + CollectionsKt.T(types, null, null, null, null, 63));
        }
        InterfaceC1188g j14 = x10.j();
        if (j14 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (Sk.i.f(j14)) {
            return C4810f.d("error/NonExistentClass");
        }
        boolean z10 = j14 instanceof InterfaceC1186e;
        if (z10 && h.x(kotlinType)) {
            if (kotlinType.t().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            U u = (U) kotlinType.t().get(0);
            AbstractC0744z b8 = u.b();
            Intrinsics.c(b8, "memberProjection.type");
            if (u.a() == 2) {
                e10 = C4810f.d("java/lang/Object");
            } else {
                int a10 = u.a();
                AbstractC3533l.z(a10, "memberProjection.projectionKind");
                if (z6 || ((d8 = AbstractC3328c.d(a10)) == 0 ? (rVar2 = rVar.f54948i) == null : !(d8 == 1 ? (rVar2 = rVar.f54947h) != null : (rVar2 = rVar.f54945f) != null))) {
                    rVar2 = rVar;
                }
                e10 = e(b8, rVar2, writeGenericType);
            }
            return C4810f.b("[" + C4810f.h((sk.k) e10));
        }
        if (!z10) {
            if (j14 instanceof InterfaceC1173Q) {
                AbstractC0744z I10 = l.I((InterfaceC1173Q) j14);
                if (kotlinType.y()) {
                    I10 = l.S(I10);
                }
                return e(I10, rVar, Zk.i.f19400b);
            }
            if ((j14 instanceof t) && rVar.f54949j) {
                return e(((t) j14).e3(), rVar, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (Ck.h.b(j14) && !rVar.f54941b && (abstractC0744z = (AbstractC0744z) AbstractC0722c.d(kotlinType, new HashSet())) != null) {
            return e(abstractC0744z, new r(rVar.f54940a, true, rVar.f54942c, rVar.f54943d, rVar.f54944e, rVar.f54945f, rVar.f54946g, rVar.f54947h, rVar.f54948i, 512), writeGenericType);
        }
        if (z6 && h.b((InterfaceC1186e) j14, m.f18440P)) {
            d7 = C4810f.d("java/lang/Class");
        } else {
            InterfaceC1186e interfaceC1186e = (InterfaceC1186e) j14;
            Intrinsics.c(interfaceC1186e.c3(), "descriptor.original");
            if (interfaceC1186e.P1() == 4) {
                InterfaceC1191j j15 = interfaceC1186e.j();
                Intrinsics.b(j15, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                interfaceC1186e = (InterfaceC1186e) j15;
            }
            InterfaceC1186e c32 = interfaceC1186e.c3();
            Intrinsics.c(c32, "enumClassIfEnumEntry.original");
            d7 = C4810f.d(b(c32, c4810f));
        }
        writeGenericType.invoke(kotlinType, d7, rVar);
        return d7;
    }

    public static V9.g f(C4430a c4430a, L8.a textLabelStyleMapper) {
        Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
        return new V9.g(textLabelStyleMapper);
    }
}
