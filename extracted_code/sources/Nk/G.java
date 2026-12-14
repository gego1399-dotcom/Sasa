package nk;

import Rd.A0;
import ak.InterfaceC1168L;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class G extends H {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f53209p = 0;
    public final gk.r n;

    /* renamed from: o, reason: collision with root package name */
    public final j f53210o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Km.f fVar, gk.r jClass, j jVar) {
        super(fVar, null);
        Intrinsics.d(jClass, "jClass");
        this.n = jClass;
        this.f53210o = jVar;
    }

    public static InterfaceC1168L v(InterfaceC1168L interfaceC1168L) {
        int collectionSizeOrDefault;
        if (interfaceC1168L.l() != 2) {
            return interfaceC1168L;
        }
        Collection k10 = interfaceC1168L.k();
        Intrinsics.c(k10, "this.overriddenDescriptors");
        Collection<InterfaceC1168L> collection = k10;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (InterfaceC1168L it : collection) {
            Intrinsics.c(it, "it");
            arrayList.add(v(it));
        }
        return (InterfaceC1168L) CollectionsKt.r0(CollectionsKt.G0(CollectionsKt.J0(arrayList)));
    }

    @Override // Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return null;
    }

    @Override // nk.AbstractC4436A
    public final Set h(Jk.f kindFilter, Function1 function1) {
        Intrinsics.d(kindFilter, "kindFilter");
        return kotlin.collections.u.f50854a;
    }

    @Override // nk.AbstractC4436A
    public final Set i(Jk.f kindFilter, Function1 function1) {
        Intrinsics.d(kindFilter, "kindFilter");
        LinkedHashSet J02 = CollectionsKt.J0(((InterfaceC4443c) this.f53194e.invoke()).a());
        j jVar = this.f53210o;
        G O6 = za.i.O(jVar);
        Set a2 = O6 != null ? O6.a() : null;
        if (a2 == null) {
            a2 = kotlin.collections.u.f50854a;
        }
        J02.addAll(a2);
        if (this.n.f45513a.isEnum()) {
            J02.addAll(CollectionsKt.listOf(Xj.n.f18477c, Xj.n.f18475a));
        }
        Km.f fVar = this.f53191b;
        J02.addAll(((Hk.a) ((C4327a) fVar.f9360b).f52101x).g(fVar, jVar));
        return J02;
    }

    @Override // nk.AbstractC4436A
    public final void j(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
        Km.f fVar = this.f53191b;
        ((Hk.a) ((C4327a) fVar.f9360b).f52101x).d(fVar, this.f53210o, name, arrayList);
    }

    @Override // nk.AbstractC4436A
    public final InterfaceC4443c k() {
        return new C4441a(this.n, C4438C.f53203c);
    }

    @Override // nk.AbstractC4436A
    public final void m(LinkedHashSet linkedHashSet, C5435f name) {
        Intrinsics.d(name, "name");
        j jVar = this.f53210o;
        G O6 = za.i.O(jVar);
        Collection K02 = O6 == null ? kotlin.collections.u.f50854a : CollectionsKt.K0(O6.d(name, ik.b.f47207e));
        C4327a c4327a = (C4327a) this.f53191b.f9360b;
        linkedHashSet.addAll(kotlin.jvm.internal.j.f0(name, K02, linkedHashSet, this.f53210o, c4327a.f52086f, ((Rk.l) c4327a.u).f14605d));
        if (this.n.f45513a.isEnum()) {
            if (Intrinsics.areEqual(name, Xj.n.f18477c)) {
                linkedHashSet.add(Ck.n.i(jVar));
            } else if (Intrinsics.areEqual(name, Xj.n.f18475a)) {
                linkedHashSet.add(Ck.n.j(jVar));
            }
        }
    }

    @Override // nk.H, nk.AbstractC4436A
    public final void n(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Zj.m mVar = new Zj.m(name, 1);
        j jVar = this.f53210o;
        Zk.q.c(kotlin.collections.o.h(jVar), C4437B.f53202a, new F(jVar, linkedHashSet, mVar));
        boolean isEmpty = arrayList.isEmpty();
        Km.f fVar = this.f53191b;
        if (isEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                InterfaceC1168L v10 = v((InterfaceC1168L) obj);
                Object obj2 = linkedHashMap.get(v10);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(v10, obj2);
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                C4327a c4327a = (C4327a) fVar.f9360b;
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, kotlin.jvm.internal.j.f0(name, collection, arrayList, this.f53210o, c4327a.f52086f, ((Rk.l) c4327a.u).f14605d));
            }
            arrayList.addAll(arrayList2);
        } else {
            C4327a c4327a2 = (C4327a) fVar.f9360b;
            arrayList.addAll(kotlin.jvm.internal.j.f0(name, linkedHashSet, arrayList, this.f53210o, c4327a2.f52086f, ((Rk.l) c4327a2.u).f14605d));
        }
        if (this.n.f45513a.isEnum() && Intrinsics.areEqual(name, Xj.n.f18476b)) {
            A0.c(arrayList, Ck.n.h(jVar));
        }
    }

    @Override // nk.AbstractC4436A
    public final Set o(Jk.f kindFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        LinkedHashSet J02 = CollectionsKt.J0(((InterfaceC4443c) this.f53194e.invoke()).e());
        C4439D c4439d = C4439D.f53204c;
        j jVar = this.f53210o;
        Zk.q.c(kotlin.collections.o.h(jVar), C4437B.f53202a, new F(jVar, J02, c4439d));
        if (this.n.f45513a.isEnum()) {
            J02.add(Xj.n.f18476b);
        }
        return J02;
    }

    @Override // nk.AbstractC4436A
    public final InterfaceC1191j q() {
        return this.f53210o;
    }
}
