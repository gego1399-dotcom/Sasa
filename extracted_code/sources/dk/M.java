package dk;

import Rd.A0;
import ak.InterfaceC1206y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class M extends Jk.p {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1206y f42802b;

    /* renamed from: c, reason: collision with root package name */
    public final C5432c f42803c;

    public M(InterfaceC1206y moduleDescriptor, C5432c fqName) {
        Intrinsics.d(moduleDescriptor, "moduleDescriptor");
        Intrinsics.d(fqName, "fqName");
        this.f42802b = moduleDescriptor;
        this.f42803c = fqName;
    }

    @Override // Jk.p, Jk.q
    public final Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        if (!kindFilter.a(Jk.f.f8562h)) {
            return CollectionsKt.emptyList();
        }
        C5432c c5432c = this.f42803c;
        if (c5432c.d() && kindFilter.f8572a.contains(Jk.c.f8554a)) {
            return CollectionsKt.emptyList();
        }
        InterfaceC1206y interfaceC1206y = this.f42802b;
        Collection e10 = interfaceC1206y.e(c5432c, nameFilter);
        ArrayList arrayList = new ArrayList(e10.size());
        Iterator it = e10.iterator();
        while (it.hasNext()) {
            C5435f f6 = ((C5432c) it.next()).f();
            Intrinsics.c(f6, "subFqName.shortName()");
            if (((Boolean) nameFilter.invoke(f6)).booleanValue()) {
                w wVar = null;
                if (!f6.f59216b) {
                    w wVar2 = (w) interfaceC1206y.Q1(c5432c.c(f6));
                    if (!((Boolean) io.sentry.config.a.M(wVar2.f42914f, w.f42910h[1])).booleanValue()) {
                        wVar = wVar2;
                    }
                }
                A0.c(arrayList, wVar);
            }
        }
        return arrayList;
    }

    @Override // Jk.p, Jk.o
    public final Set f() {
        return kotlin.collections.u.f50854a;
    }

    public final String toString() {
        return "subpackages of " + this.f42803c + " from " + this.f42802b;
    }
}
