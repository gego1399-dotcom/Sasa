package mk;

import Km.f;
import Pk.g;
import Pk.l;
import ak.InterfaceC1164H;
import gk.C3402B;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kk.C4053b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nk.q;
import zk.C5432c;

/* renamed from: mk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4330d implements InterfaceC1164H {

    /* renamed from: a, reason: collision with root package name */
    public final f f52108a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk.e f52109b;

    public C4330d(C4327a c4327a) {
        this.f52108a = new f(c4327a, C4328b.f52103b, new kotlin.f(null));
        l lVar = (l) c4327a.f52081a;
        lVar.getClass();
        this.f52109b = new Pk.e(lVar, new ConcurrentHashMap(3, 1.0f, 2), new Pk.f(), 0);
    }

    @Override // ak.InterfaceC1164H
    public final void a(C5432c fqName, ArrayList arrayList) {
        Intrinsics.d(fqName, "fqName");
        arrayList.add(c(fqName));
    }

    @Override // ak.InterfaceC1164H
    public final boolean b(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        ((C4327a) this.f52108a.f9360b).f52082b.getClass();
        return false;
    }

    public final q c(C5432c fqName) {
        ((C4327a) this.f52108a.f9360b).f52082b.getClass();
        Intrinsics.d(fqName, "fqName");
        C4053b c4053b = new C4053b(3, this, new C3402B(fqName));
        Pk.e eVar = this.f52109b;
        eVar.getClass();
        Object invoke = eVar.invoke(new g(fqName, c4053b));
        if (invoke != null) {
            return (q) invoke;
        }
        Pk.e.a(3);
        throw null;
    }

    @Override // ak.InterfaceC1164H
    public final Collection e(C5432c fqName, Function1 nameFilter) {
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameFilter, "nameFilter");
        List list = (List) c(fqName).f53273l.invoke();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((C4327a) this.f52108a.f9360b).f52093o;
    }
}
