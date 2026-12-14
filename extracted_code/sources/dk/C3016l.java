package dk;

import ak.AbstractC1204w;
import ak.InterfaceC1164H;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: dk.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3016l implements InterfaceC1164H {

    /* renamed from: a, reason: collision with root package name */
    public final List f42847a;

    /* renamed from: b, reason: collision with root package name */
    public final String f42848b;

    public C3016l(List providers, String debugName) {
        Intrinsics.d(providers, "providers");
        Intrinsics.d(debugName, "debugName");
        this.f42847a = providers;
        this.f42848b = debugName;
        providers.size();
        CollectionsKt.K0(providers).size();
    }

    @Override // ak.InterfaceC1164H
    public final void a(C5432c fqName, ArrayList arrayList) {
        Intrinsics.d(fqName, "fqName");
        Iterator it = this.f42847a.iterator();
        while (it.hasNext()) {
            AbstractC1204w.b((InterfaceC1164H) it.next(), fqName, arrayList);
        }
    }

    @Override // ak.InterfaceC1164H
    public final boolean b(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        List list = this.f42847a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC1204w.h((InterfaceC1164H) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // ak.InterfaceC1164H
    public final Collection e(C5432c fqName, Function1 nameFilter) {
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f42847a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((InterfaceC1164H) it.next()).e(fqName, nameFilter));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f42848b;
    }
}
