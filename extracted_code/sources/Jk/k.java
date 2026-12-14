package Jk;

import ak.InterfaceC1183b;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class k implements o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8582b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8583c;

    public k(o oVar) {
        this.f8583c = oVar;
    }

    @Override // Jk.o
    public final Set a() {
        return l().a();
    }

    @Override // Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return l().b(name, location);
    }

    @Override // Jk.o
    public Collection c(C5435f name, ik.b bVar) {
        switch (this.f8582b) {
            case 1:
                Intrinsics.d(name, "name");
                return Ck.n.q(k(name, bVar), w.f8602c);
            default:
                return k(name, bVar);
        }
    }

    @Override // Jk.o
    public Collection d(C5435f name, ik.b bVar) {
        switch (this.f8582b) {
            case 1:
                Intrinsics.d(name, "name");
                return Ck.n.q(j(name, bVar), v.f8601c);
            default:
                return j(name, bVar);
        }
    }

    @Override // Jk.q
    public Collection e(f kindFilter, Function1 nameFilter) {
        switch (this.f8582b) {
            case 1:
                Intrinsics.d(kindFilter, "kindFilter");
                Intrinsics.d(nameFilter, "nameFilter");
                Collection i10 = i(kindFilter, nameFilter);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : i10) {
                    if (((InterfaceC1191j) obj) instanceof InterfaceC1183b) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                return CollectionsKt.h0(Ck.n.q(arrayList, u.f8600c), arrayList2);
            default:
                return i(kindFilter, nameFilter);
        }
    }

    @Override // Jk.o
    public final Set f() {
        return l().f();
    }

    @Override // Jk.o
    public final Set g() {
        return l().g();
    }

    public final o h() {
        if (!(l() instanceof k)) {
            return l();
        }
        o l10 = l();
        Intrinsics.b(l10, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((k) l10).h();
    }

    public final Collection i(f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        return l().e(kindFilter, nameFilter);
    }

    public final Collection j(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return l().d(name, bVar);
    }

    public final Collection k(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return l().c(name, bVar);
    }

    public final o l() {
        switch (this.f8582b) {
            case 0:
                return (o) ((Pk.i) this.f8583c).invoke();
            default:
                return (o) this.f8583c;
        }
    }

    public k(Pk.o storageManager, Function0 function0) {
        Intrinsics.d(storageManager, "storageManager");
        this.f8583c = ((Pk.l) storageManager).b(new j(0, function0));
    }
}
