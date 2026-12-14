package kotlin.collections;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class G extends o {
    public static HashSet l(Object... objArr) {
        HashSet hashSet = new HashSet(z.l(objArr.length));
        ArraysKt___ArraysKt.m(objArr, hashSet);
        return hashSet;
    }

    public static LinkedHashSet m(Object... elements) {
        Intrinsics.d(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(elements.length));
        ArraysKt___ArraysKt.m(elements, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet n(Set set, Object obj) {
        Intrinsics.d(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(set.size()));
        boolean z5 = false;
        for (Object obj2 : set) {
            boolean z6 = true;
            if (!z5 && Intrinsics.areEqual(obj2, obj)) {
                z5 = true;
                z6 = false;
            }
            if (z6) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set o(Set set, Zk.n nVar) {
        Collection<?> o3 = CollectionsKt__MutableCollectionsKt.o(nVar);
        if (o3.isEmpty()) {
            return CollectionsKt.K0(set);
        }
        if (!(o3 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(o3);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) o3).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set p(Object... elements) {
        Intrinsics.d(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(elements.length));
        ArraysKt___ArraysKt.m(elements, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet q(Set set, Iterable elements) {
        Intrinsics.d(set, "<this>");
        Intrinsics.d(elements, "elements");
        Integer valueOf = elements instanceof Collection ? Integer.valueOf(((Collection) elements).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(valueOf != null ? set.size() + valueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, elements);
        return linkedHashSet;
    }

    public static LinkedHashSet r(Set set, Object obj) {
        Intrinsics.d(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(z.l(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
