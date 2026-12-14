package Jk;

import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class i extends p {

    /* renamed from: b, reason: collision with root package name */
    public final o f8579b;

    public i(o workerScope) {
        Intrinsics.d(workerScope, "workerScope");
        this.f8579b = workerScope;
    }

    @Override // Jk.p, Jk.o
    public final Set a() {
        return this.f8579b.a();
    }

    @Override // Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        InterfaceC1188g b7 = this.f8579b.b(name, location);
        if (b7 != null) {
            InterfaceC1186e interfaceC1186e = b7 instanceof InterfaceC1186e ? (InterfaceC1186e) b7 : null;
            if (interfaceC1186e != null) {
                return interfaceC1186e;
            }
            if (b7 instanceof Ok.t) {
                return (Ok.t) b7;
            }
        }
        return null;
    }

    @Override // Jk.p, Jk.q
    public final Collection e(f kindFilter, Function1 nameFilter) {
        List list;
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        int i10 = f.f8566l & kindFilter.f8573b;
        f fVar = i10 == 0 ? null : new f(i10, kindFilter.f8572a);
        if (fVar == null) {
            list = CollectionsKt.emptyList();
        } else {
            Collection e10 = this.f8579b.e(fVar, nameFilter);
            ArrayList arrayList = new ArrayList();
            for (Object obj : e10) {
                if (obj instanceof InterfaceC1189h) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        return list;
    }

    @Override // Jk.p, Jk.o
    public final Set f() {
        return this.f8579b.f();
    }

    @Override // Jk.p, Jk.o
    public final Set g() {
        return this.f8579b.g();
    }

    public final String toString() {
        return "Classes from " + this.f8579b;
    }
}
