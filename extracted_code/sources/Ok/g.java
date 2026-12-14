package Ok;

import B.V0;
import Qk.AbstractC0744z;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class g extends p {

    /* renamed from: g, reason: collision with root package name */
    public final Rk.f f11493g;

    /* renamed from: h, reason: collision with root package name */
    public final Pk.i f11494h;

    /* renamed from: i, reason: collision with root package name */
    public final Pk.i f11495i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f11496j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(Ok.j r8, Rk.f r9) {
        /*
            r7 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            r7.f11496j = r8
            B9.g r2 = r8.f11509l
            uk.j r0 = r8.f11502e
            java.util.List r3 = r0.f56319q
            java.lang.String r1 = "classProto.functionList"
            kotlin.jvm.internal.Intrinsics.c(r3, r1)
            java.util.List r4 = r0.f56320r
            java.lang.String r1 = "classProto.propertyList"
            kotlin.jvm.internal.Intrinsics.c(r4, r1)
            java.util.List r5 = r0.f56321s
            java.lang.String r1 = "classProto.typeAliasList"
            kotlin.jvm.internal.Intrinsics.c(r5, r1)
            java.util.List r0 = r0.f56315k
            java.lang.String r1 = "classProto.nestedClassNameList"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            B9.g r8 = r8.f11509l
            java.lang.Object r8 = r8.f1729c
            wk.e r8 = (wk.InterfaceC5126e) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            int r6 = kotlin.collections.CollectionsKt.C(r0)
            r1.<init>(r6)
            java.util.Iterator r0 = r0.iterator()
        L3c:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L54
            java.lang.Object r6 = r0.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            zk.f r6 = jc.g.y(r8, r6)
            r1.add(r6)
            goto L3c
        L54:
            Ok.d r6 = new Ok.d
            r8 = 0
            r6.<init>(r8, r1)
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r8 = r2.f1728b
            Mk.i r8 = (Mk.i) r8
            r1.f11493g = r9
            Pk.l r9 = r8.f10372a
            Ok.e r0 = new Ok.e
            r2 = 0
            r0.<init>(r7, r2)
            Pk.i r9 = r9.b(r0)
            r1.f11494h = r9
            Pk.l r8 = r8.f10372a
            Ok.e r9 = new Ok.e
            r0 = 1
            r9.<init>(r7, r0)
            Pk.i r8 = r8.b(r9)
            r1.f11495i = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.g.<init>(Ok.j, Rk.f):void");
    }

    @Override // Ok.p, Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        InterfaceC1186e interfaceC1186e;
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        s(name, location);
        V0 v02 = this.f11496j.f11511p;
        return (v02 == null || (interfaceC1186e = (InterfaceC1186e) ((Pk.j) v02.f1077b).invoke(name)) == null) ? super.b(name, location) : interfaceC1186e;
    }

    @Override // Ok.p, Jk.p, Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        s(name, bVar);
        return super.c(name, bVar);
    }

    @Override // Ok.p, Jk.p, Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        s(name, bVar);
        return super.d(name, bVar);
    }

    @Override // Jk.p, Jk.q
    public final Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        return (Collection) this.f11494h.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    @Override // Ok.p
    public final void h(ArrayList arrayList, Function1 nameFilter) {
        List list;
        Intrinsics.d(nameFilter, "nameFilter");
        V0 v02 = this.f11496j.f11511p;
        if (v02 != null) {
            Set<C5435f> keySet = ((LinkedHashMap) v02.f1080e).keySet();
            list = new ArrayList();
            for (C5435f name : keySet) {
                Intrinsics.d(name, "name");
                InterfaceC1186e interfaceC1186e = (InterfaceC1186e) ((Pk.j) v02.f1077b).invoke(name);
                if (interfaceC1186e != null) {
                    list.add(interfaceC1186e);
                }
            }
        } else {
            list = 0;
        }
        if (list == 0) {
            list = CollectionsKt.emptyList();
        }
        arrayList.addAll(list);
    }

    @Override // Ok.p
    public final void j(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f11495i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC0744z) it.next()).n0().d(name, ik.b.f47205c));
        }
        B9.g gVar = this.f11535b;
        arrayList.addAll(((Mk.i) gVar.f1728b).n.e(name, this.f11496j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((Rk.l) ((Mk.i) gVar.f1728b).f10386q).f14605d.h(name, arrayList2, arrayList3, this.f11496j, new f(arrayList, 0));
    }

    @Override // Ok.p
    public final void k(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f11495i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC0744z) it.next()).n0().c(name, ik.b.f47205c));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((Rk.l) ((Mk.i) this.f11535b.f1728b).f10386q).f14605d.h(name, arrayList2, arrayList3, this.f11496j, new f(arrayList, 0));
    }

    @Override // Ok.p
    public final C5431b l(C5435f name) {
        Intrinsics.d(name, "name");
        return this.f11496j.f11505h.d(name);
    }

    @Override // Ok.p
    public final Set n() {
        List k10 = this.f11496j.n.k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            Set f6 = ((AbstractC0744z) it.next()).n0().f();
            if (f6 == null) {
                return null;
            }
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, f6);
        }
        return linkedHashSet;
    }

    @Override // Ok.p
    public final Set o() {
        j jVar = this.f11496j;
        List k10 = jVar.n.k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, ((AbstractC0744z) it.next()).n0().a());
        }
        linkedHashSet.addAll(((Mk.i) this.f11535b.f1728b).n.a(jVar));
        return linkedHashSet;
    }

    @Override // Ok.p
    public final Set p() {
        List k10 = this.f11496j.n.k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, ((AbstractC0744z) it.next()).n0().g());
        }
        return linkedHashSet;
    }

    @Override // Ok.p
    public final boolean r(s sVar) {
        return ((Mk.i) this.f11535b.f1728b).f10384o.d(this.f11496j, sVar);
    }

    public final void s(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        Intrinsics.d(((Mk.i) this.f11535b.f1728b).f10380i, "<this>");
        j scopeOwner = this.f11496j;
        Intrinsics.d(scopeOwner, "scopeOwner");
    }
}
