package Zj;

import M0.C0585d;
import Ok.s;
import Qk.D;
import Qk.F;
import Qk.X;
import Qk.a0;
import Rj.x;
import Uj.o0;
import ak.AbstractC1204w;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import bk.InterfaceC1536h;
import ck.AbstractC1666e;
import ck.InterfaceC1663b;
import ck.InterfaceC1665d;
import dk.AbstractC3023t;
import dk.C3001A;
import dk.C3013i;
import dk.C3015k;
import dk.C3022s;
import dk.L;
import dk.S;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import qd.AbstractC4660e;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class o implements InterfaceC1663b, InterfaceC1665d {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ x[] f19374g;

    /* renamed from: a, reason: collision with root package name */
    public final C3001A f19375a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk.i f19376b;

    /* renamed from: c, reason: collision with root package name */
    public final F f19377c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f19378d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.e f19379e;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.i f19380f;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f19374g = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(o.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(o.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(o.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
    }

    public o(C3001A c3001a, Pk.l lVar, o0 o0Var) {
        this.f19375a = c3001a;
        this.f19376b = lVar.b(o0Var);
        C3015k c3015k = new C3015k(new k(c3001a, new C5432c("java.io"), 0), C5435f.e("Serializable"), 4, 2, kotlin.collections.o.h(new D(lVar, new l(this, 0))), lVar);
        c3015k.t(Jk.n.f8587b, u.f50854a, null);
        this.f19377c = c3015k.m();
        this.f19378d = lVar.b(new C0585d(18, this, lVar));
        this.f19379e = new Pk.e(lVar, new ConcurrentHashMap(3, 1.0f, 2), new Pk.f(), 0);
        this.f19380f = lVar.b(new l(this, 1));
    }

    @Override // ck.InterfaceC1663b
    public final Collection a(InterfaceC1186e classDescriptor) {
        Set set;
        Intrinsics.d(classDescriptor, "classDescriptor");
        g().getClass();
        nk.j f6 = f(classDescriptor);
        if (f6 == null || (set = f6.t().a()) == null) {
            set = u.f50854a;
        }
        return set;
    }

    @Override // ck.InterfaceC1663b
    public final Collection b(InterfaceC1186e interfaceC1186e) {
        C5434e h6 = Gk.e.h(interfaceC1186e);
        LinkedHashSet linkedHashSet = q.f19385a;
        C5434e c5434e = Xj.m.f18458g;
        boolean areEqual = Intrinsics.areEqual(h6, c5434e);
        boolean z5 = false;
        F f6 = this.f19377c;
        if (!areEqual) {
            HashMap hashMap = Xj.m.c0;
            if (hashMap.get(h6) == null) {
                if (Intrinsics.areEqual(h6, c5434e) || hashMap.get(h6) != null) {
                    z5 = true;
                } else {
                    String str = d.f19336a;
                    C5431b f10 = d.f(h6);
                    if (f10 != null) {
                        try {
                            z5 = Serializable.class.isAssignableFrom(Class.forName(f10.b().b()));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return z5 ? kotlin.collections.o.h(f6) : CollectionsKt.emptyList();
            }
        }
        F cloneableType = (F) io.sentry.config.a.M(this.f19378d, f19374g[1]);
        Intrinsics.c(cloneableType, "cloneableType");
        return CollectionsKt.listOf(cloneableType, f6);
    }

    @Override // ck.InterfaceC1663b
    public final Collection c(InterfaceC1186e interfaceC1186e) {
        InterfaceC1186e b7;
        int collectionSizeOrDefault;
        if (interfaceC1186e.P1() != 1) {
            return CollectionsKt.emptyList();
        }
        g().getClass();
        nk.j f6 = f(interfaceC1186e);
        if (f6 != null && (b7 = e.b(Gk.e.g(f6), b.f19332f)) != null) {
            a0 a0Var = new a0(za.i.o(b7, f6));
            List list = (List) f6.f53247q.f53262q.invoke();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C3013i c3013i = (C3013i) next;
                C3013i c3013i2 = c3013i;
                if (c3013i2.getVisibility().f20036a.f20035b) {
                    Collection C9 = b7.C();
                    Intrinsics.c(C9, "defaultKotlinVersion.constructors");
                    Collection<C3013i> collection = C9;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        for (C3013i it2 : collection) {
                            Intrinsics.c(it2, "it");
                            if (Ck.m.j(it2, c3013i.c(a0Var)) == 1) {
                                break;
                            }
                        }
                    }
                    if (c3013i2.o0().size() == 1) {
                        List valueParameters = c3013i2.o0();
                        Intrinsics.c(valueParameters, "valueParameters");
                        InterfaceC1188g j10 = ((S) CollectionsKt.r0(valueParameters)).getType().x().j();
                        if (Intrinsics.areEqual(j10 != null ? Gk.e.h(j10) : null, Gk.e.h(interfaceC1186e))) {
                        }
                    }
                    if (!Xj.h.B(c3013i) && !q.f19389e.contains(q8.c.d(f6, AbstractC4660e.d(c3013i, 3)))) {
                        arrayList.add(next);
                    }
                }
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C3013i c3013i3 = (C3013i) it3.next();
                C3013i c3013i4 = c3013i3;
                c3013i4.getClass();
                C3022s j32 = c3013i4.j3(a0.f13017b);
                j32.f42863b = interfaceC1186e;
                j32.F(interfaceC1186e.m());
                j32.f42874o = true;
                X f10 = a0Var.f();
                if (f10 == null) {
                    C3022s.a(37);
                    throw null;
                }
                j32.f42862a = f10;
                if (!q.f19390f.contains(q8.c.d(f6, AbstractC4660e.d(c3013i3, 3)))) {
                    j32.x((InterfaceC1536h) io.sentry.config.a.M(this.f19380f, f19374g[2]));
                }
                AbstractC3023t g32 = j32.f42882x.g3(j32);
                Intrinsics.b(g32, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                arrayList2.add((C3013i) g32);
            }
            return arrayList2;
        }
        return CollectionsKt.emptyList();
    }

    @Override // ck.InterfaceC1665d
    public final boolean d(InterfaceC1186e classDescriptor, s sVar) {
        Intrinsics.d(classDescriptor, "classDescriptor");
        nk.j f6 = f(classDescriptor);
        if (f6 == null || !sVar.getAnnotations().y0(AbstractC1666e.f24111a)) {
            return true;
        }
        g().getClass();
        String d7 = AbstractC4660e.d(sVar, 3);
        nk.o t9 = f6.t();
        C5435f name = sVar.getName();
        Intrinsics.c(name, "functionDescriptor.name");
        Collection d8 = t9.d(name, ik.b.f47203a);
        if ((d8 instanceof Collection) && d8.isEmpty()) {
            return false;
        }
        Iterator it = d8.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(AbstractC4660e.d((L) it.next(), 3), d7)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x02ef, code lost:
    
        if (r6 != 3) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x026b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ca A[SYNTHETIC] */
    @Override // ck.InterfaceC1663b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection e(zk.C5435f r17, ak.InterfaceC1186e r18) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Zj.o.e(zk.f, ak.e):java.util.Collection");
    }

    public final nk.j f(InterfaceC1186e interfaceC1186e) {
        if (interfaceC1186e == null) {
            Xj.h.a(108);
            throw null;
        }
        C5435f c5435f = Xj.h.f18399e;
        if (!Xj.h.b(interfaceC1186e, Xj.m.f18451a) && Xj.h.I(interfaceC1186e)) {
            C5434e h6 = Gk.e.h(interfaceC1186e);
            if (h6.d()) {
                String str = d.f19336a;
                C5431b f6 = d.f(h6);
                if (f6 != null) {
                    InterfaceC1186e j10 = AbstractC1204w.j(g().f19358a, f6.b());
                    if (j10 instanceof nk.j) {
                        return (nk.j) j10;
                    }
                }
            }
        }
        return null;
    }

    public final h g() {
        return (h) io.sentry.config.a.M(this.f19376b, f19374g[0]);
    }
}
