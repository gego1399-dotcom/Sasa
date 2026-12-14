package ak;

import dk.AbstractC3003C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: ak.G, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1163G implements InterfaceC1164H {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f20008a;

    public C1163G(ArrayList arrayList) {
        this.f20008a = arrayList;
    }

    @Override // ak.InterfaceC1164H
    public final void a(C5432c fqName, ArrayList arrayList) {
        Intrinsics.d(fqName, "fqName");
        for (Object obj : this.f20008a) {
            if (Intrinsics.areEqual(((AbstractC3003C) ((InterfaceC1160D) obj)).f42759e, fqName)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // ak.InterfaceC1164H
    public final boolean b(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        ArrayList arrayList = this.f20008a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((AbstractC3003C) ((InterfaceC1160D) it.next())).f42759e, fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // ak.InterfaceC1164H
    public final Collection e(C5432c fqName, Function1 nameFilter) {
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameFilter, "nameFilter");
        return al.m.p2(al.m.e2(al.m.n2(CollectionsKt.A(this.f20008a), C1161E.f20005c), new C1162F(fqName, 0)));
    }
}
