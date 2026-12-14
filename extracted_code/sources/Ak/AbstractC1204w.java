package ak;

import B.V0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: ak.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1204w {

    /* renamed from: a, reason: collision with root package name */
    public static final D2.a f20056a = new D2.a("InvalidModuleNotifier", 5, false);

    public static final C5066c a(Qk.F f6, InterfaceC1189h interfaceC1189h, int i10) {
        if (interfaceC1189h == null || Sk.i.f(interfaceC1189h)) {
            return null;
        }
        int size = interfaceC1189h.o().size() + i10;
        if (interfaceC1189h.f()) {
            List subList = f6.t().subList(i10, size);
            InterfaceC1191j j10 = interfaceC1189h.j();
            return new C5066c(interfaceC1189h, subList, a(f6, j10 instanceof InterfaceC1189h ? (InterfaceC1189h) j10 : null, size));
        }
        if (size != f6.t().size()) {
            Ck.f.o(interfaceC1189h);
        }
        return new C5066c(interfaceC1189h, f6.t().subList(i10, f6.t().size()), (C5066c) null);
    }

    public static final void b(InterfaceC1164H interfaceC1164H, C5432c fqName, ArrayList arrayList) {
        Intrinsics.d(interfaceC1164H, "<this>");
        Intrinsics.d(fqName, "fqName");
        interfaceC1164H.a(fqName, arrayList);
    }

    public static final List c(InterfaceC1189h interfaceC1189h) {
        List list;
        Object obj;
        int collectionSizeOrDefault;
        Qk.Q v10;
        List declaredTypeParameters = interfaceC1189h.o();
        Intrinsics.c(declaredTypeParameters, "declaredTypeParameters");
        if (!interfaceC1189h.f() && !(interfaceC1189h.j() instanceof InterfaceC1183b)) {
            return declaredTypeParameters;
        }
        int i10 = Gk.e.f5788a;
        Gk.d dVar = Gk.d.f5787c;
        al.k d22 = al.m.d2(al.m.k2(dVar, interfaceC1189h), 1);
        C1174S predicate = C1174S.f20018c;
        Intrinsics.d(predicate, "predicate");
        List p22 = al.m.p2(al.m.h2(al.m.e2(new al.v(d22, predicate), C1175T.f20019c), C1176U.f20020c));
        Iterator it = al.m.d2(al.m.k2(dVar, interfaceC1189h), 1).iterator();
        while (true) {
            list = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (obj instanceof InterfaceC1186e) {
                break;
            }
        }
        InterfaceC1186e interfaceC1186e = (InterfaceC1186e) obj;
        if (interfaceC1186e != null && (v10 = interfaceC1186e.v()) != null) {
            list = v10.getParameters();
        }
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        if (p22.isEmpty() && list.isEmpty()) {
            List declaredTypeParameters2 = interfaceC1189h.o();
            Intrinsics.c(declaredTypeParameters2, "declaredTypeParameters");
            return declaredTypeParameters2;
        }
        ArrayList h02 = CollectionsKt.h0(p22, list);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(h02, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = h02.iterator();
        while (it2.hasNext()) {
            InterfaceC1173Q it3 = (InterfaceC1173Q) it2.next();
            Intrinsics.c(it3, "it");
            arrayList.add(new C1185d(it3, interfaceC1189h, declaredTypeParameters.size()));
        }
        return CollectionsKt.h0(declaredTypeParameters, arrayList);
    }

    public static final InterfaceC1186e d(InterfaceC1206y interfaceC1206y, C5431b classId) {
        Intrinsics.d(interfaceC1206y, "<this>");
        Intrinsics.d(classId, "classId");
        InterfaceC1188g e10 = e(interfaceC1206y, classId);
        if (e10 instanceof InterfaceC1186e) {
            return (InterfaceC1186e) e10;
        }
        return null;
    }

    public static final InterfaceC1188g e(InterfaceC1206y interfaceC1206y, C5431b classId) {
        Intrinsics.d(interfaceC1206y, "<this>");
        Intrinsics.d(classId, "classId");
        if (interfaceC1206y.e2(Ck.n.f2784a) != null) {
            throw new ClassCastException();
        }
        C5432c g8 = classId.g();
        Intrinsics.c(g8, "classId.packageFqName");
        InterfaceC1165I Q12 = interfaceC1206y.Q1(g8);
        List e10 = classId.h().f59206a.e();
        Jk.k kVar = ((dk.w) Q12).f42915g;
        Object J10 = CollectionsKt.J(e10);
        Intrinsics.c(J10, "segments.first()");
        ik.b bVar = ik.b.f47209g;
        InterfaceC1188g b7 = kVar.b((C5435f) J10, bVar);
        if (b7 != null) {
            for (C5435f name : e10.subList(1, e10.size())) {
                if (b7 instanceof InterfaceC1186e) {
                    Jk.o L02 = ((InterfaceC1186e) b7).L0();
                    Intrinsics.c(name, "name");
                    InterfaceC1188g b8 = L02.b(name, bVar);
                    b7 = b8 instanceof InterfaceC1186e ? (InterfaceC1186e) b8 : null;
                    if (b7 != null) {
                    }
                }
            }
            return b7;
        }
        return null;
    }

    public static final InterfaceC1186e f(InterfaceC1206y interfaceC1206y, C5431b classId, V0 notFoundClasses) {
        Intrinsics.d(interfaceC1206y, "<this>");
        Intrinsics.d(classId, "classId");
        Intrinsics.d(notFoundClasses, "notFoundClasses");
        InterfaceC1186e d7 = d(interfaceC1206y, classId);
        return d7 != null ? d7 : notFoundClasses.t(classId, al.m.p2(al.m.n2(al.m.k2(C1198q.f20052a, classId), C1199r.f20053c)));
    }

    public static final InterfaceC1188g g(InterfaceC1191j interfaceC1191j) {
        InterfaceC1191j j10 = interfaceC1191j.j();
        if (j10 == null || (interfaceC1191j instanceof InterfaceC1160D)) {
            return null;
        }
        if (!(j10.j() instanceof InterfaceC1160D)) {
            return g(j10);
        }
        if (j10 instanceof InterfaceC1188g) {
            return (InterfaceC1188g) j10;
        }
        return null;
    }

    public static final boolean h(InterfaceC1164H interfaceC1164H, C5432c fqName) {
        Intrinsics.d(interfaceC1164H, "<this>");
        Intrinsics.d(fqName, "fqName");
        return interfaceC1164H.b(fqName);
    }

    public static final ArrayList i(InterfaceC1164H interfaceC1164H, C5432c fqName) {
        Intrinsics.d(interfaceC1164H, "<this>");
        Intrinsics.d(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        b(interfaceC1164H, fqName, arrayList);
        return arrayList;
    }

    public static final InterfaceC1186e j(InterfaceC1206y interfaceC1206y, C5432c fqName) {
        InterfaceC1188g interfaceC1188g;
        Jk.o L02;
        Intrinsics.d(interfaceC1206y, "<this>");
        Intrinsics.d(fqName, "fqName");
        if (!fqName.d()) {
            Jk.k kVar = ((dk.w) interfaceC1206y.Q1(fqName.e())).f42915g;
            C5435f f6 = fqName.f();
            Intrinsics.c(f6, "fqName.shortName()");
            ik.b bVar = ik.b.f47203a;
            InterfaceC1188g b7 = kVar.b(f6, bVar);
            InterfaceC1186e interfaceC1186e = b7 instanceof InterfaceC1186e ? (InterfaceC1186e) b7 : null;
            if (interfaceC1186e != null) {
                return interfaceC1186e;
            }
            InterfaceC1186e j10 = j(interfaceC1206y, fqName.e());
            if (j10 == null || (L02 = j10.L0()) == null) {
                interfaceC1188g = null;
            } else {
                C5435f f10 = fqName.f();
                Intrinsics.c(f10, "fqName.shortName()");
                interfaceC1188g = L02.b(f10, bVar);
            }
            if (interfaceC1188g instanceof InterfaceC1186e) {
                return (InterfaceC1186e) interfaceC1188g;
            }
        }
        return null;
    }
}
