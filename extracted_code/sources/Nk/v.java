package nk;

import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import gk.C3402B;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kk.C4053b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import zk.AbstractC5437h;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class v extends H {
    public final C3402B n;

    /* renamed from: o, reason: collision with root package name */
    public final q f53279o;

    /* renamed from: p, reason: collision with root package name */
    public final Pk.h f53280p;

    /* renamed from: q, reason: collision with root package name */
    public final Pk.j f53281q;

    public v(Km.f fVar, C3402B c3402b, q qVar) {
        super(fVar, null);
        this.n = c3402b;
        this.f53279o = qVar;
        Pk.o oVar = ((C4327a) fVar.f9360b).f52081a;
        C4053b c4053b = new C4053b(4, fVar, this);
        Pk.l lVar = (Pk.l) oVar;
        lVar.getClass();
        this.f53280p = new Pk.h(lVar, c4053b);
        this.f53281q = ((Pk.l) oVar).d(new io.sentry.android.replay.capture.f(4, this, fVar));
    }

    @Override // Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return v(name, null);
    }

    @Override // nk.AbstractC4436A, Jk.p, Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return CollectionsKt.emptyList();
    }

    @Override // nk.AbstractC4436A, Jk.p, Jk.q
    public final Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        if (!kindFilter.a(Jk.f.f8566l | Jk.f.f8559e)) {
            return CollectionsKt.emptyList();
        }
        Iterable iterable = (Iterable) this.f53193d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC1191j interfaceC1191j = (InterfaceC1191j) obj;
            if (interfaceC1191j instanceof InterfaceC1186e) {
                C5435f name = ((InterfaceC1186e) interfaceC1191j).getName();
                Intrinsics.c(name, "it.name");
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // nk.AbstractC4436A
    public final Set h(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        if (!kindFilter.a(Jk.f.f8559e)) {
            return kotlin.collections.u.f50854a;
        }
        Set set = (Set) this.f53280p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(C5435f.e((String) it.next()));
            }
            return hashSet;
        }
        if (nameFilter == null) {
            nameFilter = Zk.i.f19399a;
        }
        this.n.getClass();
        Intrinsics.d(nameFilter, "nameFilter");
        List<gk.r> emptyList = CollectionsKt.emptyList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (gk.r rVar : emptyList) {
            rVar.getClass();
            linkedHashSet.add(C5435f.e(rVar.f45513a.getSimpleName()));
        }
        return linkedHashSet;
    }

    @Override // nk.AbstractC4436A
    public final Set i(Jk.f kindFilter, Function1 function1) {
        Intrinsics.d(kindFilter, "kindFilter");
        return kotlin.collections.u.f50854a;
    }

    @Override // nk.AbstractC4436A
    public final InterfaceC4443c k() {
        return C4442b.f53219a;
    }

    @Override // nk.AbstractC4436A
    public final void m(LinkedHashSet linkedHashSet, C5435f name) {
        Intrinsics.d(name, "name");
    }

    @Override // nk.AbstractC4436A
    public final Set o(Jk.f kindFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        return kotlin.collections.u.f50854a;
    }

    @Override // nk.AbstractC4436A
    public final InterfaceC1191j q() {
        return this.f53279o;
    }

    public final InterfaceC1186e v(C5435f name, gk.r rVar) {
        C5435f c5435f = AbstractC5437h.f59218a;
        Intrinsics.d(name, "name");
        String b7 = name.b();
        Intrinsics.c(b7, "name.asString()");
        if (b7.length() <= 0 || name.f59216b) {
            return null;
        }
        Set set = (Set) this.f53280p.invoke();
        if (rVar == null && set != null && !set.contains(name.b())) {
            return null;
        }
        return (InterfaceC1186e) this.f53281q.invoke(new r(name, rVar));
    }
}
