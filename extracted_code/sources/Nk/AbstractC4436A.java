package nk;

import C2.C0216i;
import Qk.AbstractC0744z;
import Qk.e0;
import ak.InterfaceC1173Q;
import ak.InterfaceC1191j;
import ak.InterfaceC1206y;
import dc.C2914i0;
import dk.AbstractC3023t;
import dk.S;
import gk.AbstractC3405E;
import gk.C3401A;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import mk.C4329c;
import mk.InterfaceC4331e;
import ok.C4536a;
import zk.C5435f;

/* renamed from: nk.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4436A extends Jk.p {
    public static final /* synthetic */ Rj.x[] m;

    /* renamed from: b, reason: collision with root package name */
    public final Km.f f53191b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC4436A f53192c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.c f53193d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.i f53194e;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.e f53195f;

    /* renamed from: g, reason: collision with root package name */
    public final Pk.j f53196g;

    /* renamed from: h, reason: collision with root package name */
    public final Pk.e f53197h;

    /* renamed from: i, reason: collision with root package name */
    public final Pk.i f53198i;

    /* renamed from: j, reason: collision with root package name */
    public final Pk.i f53199j;

    /* renamed from: k, reason: collision with root package name */
    public final Pk.i f53200k;

    /* renamed from: l, reason: collision with root package name */
    public final Pk.e f53201l;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        m = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(AbstractC4436A.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(AbstractC4436A.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(AbstractC4436A.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    }

    public AbstractC4436A(Km.f c2, o oVar) {
        Intrinsics.d(c2, "c");
        this.f53191b = c2;
        this.f53192c = oVar;
        Pk.o oVar2 = ((C4327a) c2.f9360b).f52081a;
        x xVar = new x(this, 0);
        Pk.l lVar = (Pk.l) oVar2;
        List emptyList = CollectionsKt.emptyList();
        lVar.getClass();
        if (emptyList == null) {
            Pk.l.a(27);
            throw null;
        }
        this.f53193d = new Pk.c(lVar, xVar, emptyList);
        this.f53194e = ((Pk.l) oVar2).b(new x(this, 2));
        this.f53195f = ((Pk.l) oVar2).c(new y(this, 1));
        this.f53196g = ((Pk.l) oVar2).d(new y(this, 0));
        this.f53197h = ((Pk.l) oVar2).c(new y(this, 2));
        this.f53198i = ((Pk.l) oVar2).b(new x(this, 3));
        this.f53199j = ((Pk.l) oVar2).b(new x(this, 4));
        this.f53200k = ((Pk.l) oVar2).b(new x(this, 1));
        this.f53201l = ((Pk.l) oVar2).c(new y(this, 3));
    }

    public static AbstractC0744z l(C3401A method, Km.f fVar) {
        Intrinsics.d(method, "method");
        Class<?> declaringClass = ((Method) method.b()).getDeclaringClass();
        Intrinsics.c(declaringClass, "member.declaringClass");
        return ((C2914i0) fVar.f9364f).v(method.g(), com.bumptech.glide.c.M(2, declaringClass.isAnnotation(), null, 6));
    }

    public static Dc.c u(Km.f fVar, AbstractC3023t abstractC3023t, List jValueParameters) {
        int collectionSizeOrDefault;
        Pair pair;
        AbstractC0744z abstractC0744z;
        C5435f c5435f;
        C5435f e10;
        C2914i0 c2914i0 = (C2914i0) fVar.f9364f;
        C4327a c4327a = (C4327a) fVar.f9360b;
        InterfaceC1206y interfaceC1206y = c4327a.f52093o;
        Intrinsics.d(jValueParameters, "jValueParameters");
        al.t N02 = CollectionsKt.N0(jValueParameters);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(N02, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = N02.iterator();
        boolean z5 = false;
        boolean z6 = false;
        while (true) {
            kotlin.collections.w wVar = (kotlin.collections.w) it;
            if (!wVar.f50857a.hasNext()) {
                return new Dc.c(CollectionsKt.G0(arrayList), z6);
            }
            kotlin.collections.v vVar = (kotlin.collections.v) wVar.next();
            int i10 = vVar.f50855a;
            gk.G g8 = (gk.G) vVar.f50856b;
            C4329c E10 = android.support.v4.media.session.a.E(fVar, g8);
            C4536a M8 = com.bumptech.glide.c.M(2, z5, null, 7);
            boolean z10 = g8.f45486d;
            AbstractC3405E abstractC3405E = g8.f45483a;
            if (z10) {
                gk.j jVar = abstractC3405E instanceof gk.j ? (gk.j) abstractC3405E : null;
                if (jVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + g8);
                }
                e0 u = c2914i0.u(jVar, M8, true);
                pair = new Pair(u, interfaceC1206y.i().f(u));
            } else {
                pair = new Pair(c2914i0.v(abstractC3405E, M8), null);
            }
            AbstractC0744z abstractC0744z2 = (AbstractC0744z) pair.f50799a;
            AbstractC0744z abstractC0744z3 = (AbstractC0744z) pair.f50800b;
            if (Intrinsics.areEqual(abstractC3023t.getName().b(), "equals") && jValueParameters.size() == 1 && Intrinsics.areEqual(interfaceC1206y.i().n(), abstractC0744z2)) {
                e10 = C5435f.e("other");
            } else {
                String str = g8.f45485c;
                C5435f d7 = str != null ? C5435f.d(str) : null;
                if (d7 == null) {
                    z6 = true;
                }
                if (d7 == null) {
                    e10 = C5435f.e("p" + i10);
                } else {
                    abstractC0744z = abstractC0744z2;
                    c5435f = d7;
                    arrayList.add(new S(abstractC3023t, null, i10, E10, c5435f, abstractC0744z, false, false, false, abstractC0744z3, c4327a.f52090j.c(g8)));
                    z5 = false;
                }
            }
            c5435f = e10;
            abstractC0744z = abstractC0744z2;
            arrayList.add(new S(abstractC3023t, null, i10, E10, c5435f, abstractC0744z, false, false, false, abstractC0744z3, c4327a.f52090j.c(g8)));
            z5 = false;
        }
    }

    @Override // Jk.p, Jk.o
    public final Set a() {
        return (Set) io.sentry.config.a.M(this.f53198i, m[0]);
    }

    @Override // Jk.p, Jk.o
    public Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return !g().contains(name) ? CollectionsKt.emptyList() : (Collection) this.f53201l.invoke(name);
    }

    @Override // Jk.p, Jk.o
    public Collection d(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return !a().contains(name) ? CollectionsKt.emptyList() : (Collection) this.f53197h.invoke(name);
    }

    @Override // Jk.p, Jk.q
    public Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        return (Collection) this.f53193d.invoke();
    }

    @Override // Jk.p, Jk.o
    public final Set f() {
        return (Set) io.sentry.config.a.M(this.f53200k, m[2]);
    }

    @Override // Jk.p, Jk.o
    public final Set g() {
        return (Set) io.sentry.config.a.M(this.f53199j, m[1]);
    }

    public abstract Set h(Jk.f fVar, Function1 function1);

    public abstract Set i(Jk.f fVar, Function1 function1);

    public void j(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
    }

    public abstract InterfaceC4443c k();

    public abstract void m(LinkedHashSet linkedHashSet, C5435f c5435f);

    public abstract void n(ArrayList arrayList, C5435f c5435f);

    public abstract Set o(Jk.f fVar);

    public abstract dk.u p();

    public abstract InterfaceC1191j q();

    public boolean r(lk.e eVar) {
        return true;
    }

    public abstract w s(C3401A c3401a, ArrayList arrayList, AbstractC0744z abstractC0744z, List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.Lazy] */
    public final lk.e t(C3401A method) {
        int collectionSizeOrDefault;
        Intrinsics.d(method, "method");
        Km.f fVar = this.f53191b;
        int i10 = 1;
        lk.e s32 = lk.e.s3(q(), android.support.v4.media.session.a.E(fVar, method), method.c(), ((C4327a) fVar.f9360b).f52090j.c(method), ((InterfaceC4443c) this.f53194e.invoke()).f(method.c()) != null && ((ArrayList) method.h()).isEmpty());
        Intrinsics.d(fVar, "<this>");
        Km.f fVar2 = new Km.f((C4327a) fVar.f9360b, new C0216i(fVar, s32, method, 0), (Lazy) fVar.f9362d);
        ArrayList typeParameters = method.getTypeParameters();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(typeParameters, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC1173Q c2 = ((InterfaceC4331e) fVar2.f9361c).c((gk.F) it.next());
            Intrinsics.checkNotNull(c2);
            arrayList.add(c2);
        }
        Dc.c u = u(fVar2, s32, method.h());
        w s6 = s(method, arrayList, l(method, fVar2), (List) u.f3498c);
        List list = s6.f53285d;
        dk.u p10 = p();
        List emptyList = CollectionsKt.emptyList();
        ArrayList arrayList2 = s6.f53284c;
        List list2 = s6.f53283b;
        AbstractC0744z abstractC0744z = s6.f53282a;
        boolean isAbstract = Modifier.isAbstract(((Method) method.b()).getModifiers());
        boolean isFinal = Modifier.isFinal(((Method) method.b()).getModifiers());
        if (isAbstract) {
            i10 = 4;
        } else if (!isFinal) {
            i10 = 3;
        }
        s32.r3(null, p10, emptyList, arrayList2, list2, abstractC0744z, i10, Qb.a.E(method.e()), kotlin.collections.t.f50853a);
        s32.t3(false, u.f3497b);
        if (list.isEmpty()) {
            return s32;
        }
        ((C4327a) fVar2.f9360b).f52085e.getClass();
        if (list != null) {
            throw new UnsupportedOperationException("Should not be called");
        }
        kk.i.a(6);
        throw null;
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
