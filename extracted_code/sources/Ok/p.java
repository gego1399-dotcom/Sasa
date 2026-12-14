package Ok;

import A.D;
import Rd.A0;
import Rj.x;
import ak.InterfaceC1188g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class p extends Jk.p {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x[] f11534f;

    /* renamed from: b, reason: collision with root package name */
    public final B9.g f11535b;

    /* renamed from: c, reason: collision with root package name */
    public final o f11536c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f11537d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.h f11538e;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f11534f = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(p.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(p.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};
    }

    public p(B9.g c2, List functionList, List propertyList, List typeAliasList, Function0 classNames) {
        Intrinsics.d(c2, "c");
        Intrinsics.d(functionList, "functionList");
        Intrinsics.d(propertyList, "propertyList");
        Intrinsics.d(typeAliasList, "typeAliasList");
        Intrinsics.d(classNames, "classNames");
        this.f11535b = c2;
        Mk.i iVar = (Mk.i) c2.f1728b;
        iVar.f10374c.getClass();
        this.f11536c = new o(this, functionList, propertyList, typeAliasList);
        Pk.l lVar = iVar.f10372a;
        this.f11537d = lVar.b(new Jk.j(1, classNames));
        D d7 = new D(12, this);
        lVar.getClass();
        this.f11538e = new Pk.h(lVar, d7);
    }

    @Override // Jk.p, Jk.o
    public final Set a() {
        return (Set) io.sentry.config.a.M(this.f11536c.f11531g, o.f11524j[0]);
    }

    @Override // Jk.p, Jk.q
    public InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        if (q(name)) {
            return ((Mk.i) this.f11535b.f1728b).b(l(name));
        }
        o oVar = this.f11536c;
        if (!oVar.f11527c.keySet().contains(name)) {
            return null;
        }
        oVar.getClass();
        return (t) oVar.f11530f.invoke(name);
    }

    @Override // Jk.p, Jk.o
    public Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return this.f11536c.b(name, bVar);
    }

    @Override // Jk.p, Jk.o
    public Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return this.f11536c.a(name, bVar);
    }

    @Override // Jk.p, Jk.o
    public final Set f() {
        x p10 = f11534f[1];
        Pk.h hVar = this.f11538e;
        Intrinsics.d(hVar, "<this>");
        Intrinsics.d(p10, "p");
        return (Set) hVar.invoke();
    }

    @Override // Jk.p, Jk.o
    public final Set g() {
        return (Set) io.sentry.config.a.M(this.f11536c.f11532h, o.f11524j[1]);
    }

    public abstract void h(ArrayList arrayList, Function1 function1);

    public final Collection i(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.a(Jk.f.f8560f)) {
            h(arrayList, nameFilter);
        }
        o oVar = this.f11536c;
        oVar.getClass();
        boolean a2 = kindFilter.a(Jk.f.f8564j);
        ik.b bVar = ik.b.f47206d;
        Ck.i iVar = Ck.i.f2772b;
        if (a2) {
            Set<C5435f> set = (Set) io.sentry.config.a.M(oVar.f11532h, o.f11524j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (C5435f c5435f : set) {
                if (((Boolean) nameFilter.invoke(c5435f)).booleanValue()) {
                    arrayList2.addAll(oVar.b(c5435f, bVar));
                }
            }
            kotlin.collections.p.n(iVar, arrayList2);
            arrayList.addAll(arrayList2);
        }
        if (kindFilter.a(Jk.f.f8563i)) {
            Set<C5435f> set2 = (Set) io.sentry.config.a.M(oVar.f11531g, o.f11524j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (C5435f c5435f2 : set2) {
                if (((Boolean) nameFilter.invoke(c5435f2)).booleanValue()) {
                    arrayList3.addAll(oVar.a(c5435f2, bVar));
                }
            }
            kotlin.collections.p.n(iVar, arrayList3);
            arrayList.addAll(arrayList3);
        }
        if (kindFilter.a(Jk.f.f8566l)) {
            for (C5435f c5435f3 : m()) {
                if (((Boolean) nameFilter.invoke(c5435f3)).booleanValue()) {
                    A0.c(arrayList, ((Mk.i) this.f11535b.f1728b).b(l(c5435f3)));
                }
            }
        }
        if (kindFilter.a(Jk.f.f8561g)) {
            for (C5435f name : oVar.f11527c.keySet()) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    oVar.getClass();
                    Intrinsics.d(name, "name");
                    A0.c(arrayList, (t) oVar.f11530f.invoke(name));
                }
            }
        }
        return A0.o(arrayList);
    }

    public void j(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
    }

    public void k(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
    }

    public abstract C5431b l(C5435f c5435f);

    public final Set m() {
        return (Set) io.sentry.config.a.M(this.f11537d, f11534f[0]);
    }

    public abstract Set n();

    public abstract Set o();

    public abstract Set p();

    public boolean q(C5435f name) {
        Intrinsics.d(name, "name");
        return m().contains(name);
    }

    public boolean r(s sVar) {
        return true;
    }
}
