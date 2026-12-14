package Xj;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5432c;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f18393a;

    static {
        int collectionSizeOrDefault;
        Set<j> set = j.f18406e;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (j primitiveType : set) {
            Intrinsics.d(primitiveType, "primitiveType");
            arrayList.add(n.f18484j.c(primitiveType.f18414a));
        }
        List plus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(arrayList, m.f18457f.g()), m.f18459h.g()), m.f18461j.g());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = plus.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(C5431b.j((C5432c) it.next()));
        }
        f18393a = linkedHashSet;
    }
}
