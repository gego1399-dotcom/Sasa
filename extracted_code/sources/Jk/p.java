package Jk;

import ak.InterfaceC1188g;
import dk.L;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class p implements o {
    @Override // Jk.o
    public Set a() {
        Collection e10 = e(f.f8568p, Zk.i.f19399a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : e10) {
            if (obj instanceof L) {
                C5435f name = ((L) obj).getName();
                Intrinsics.c(name, "it.name");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Jk.q
    public InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        return null;
    }

    @Override // Jk.o
    public Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return CollectionsKt.emptyList();
    }

    @Override // Jk.o
    public Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return CollectionsKt.emptyList();
    }

    @Override // Jk.q
    public Collection e(f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        return CollectionsKt.emptyList();
    }

    @Override // Jk.o
    public Set f() {
        return null;
    }

    @Override // Jk.o
    public Set g() {
        Collection e10 = e(f.f8569q, Zk.i.f19399a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : e10) {
            if (obj instanceof L) {
                C5435f name = ((L) obj).getName();
                Intrinsics.c(name, "it.name");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
