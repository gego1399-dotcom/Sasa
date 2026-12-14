package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class y extends z {
    public static LinkedHashMap A(Map map) {
        Intrinsics.d(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static Object o(Object obj, Map map) {
        Intrinsics.d(map, "<this>");
        if (map instanceof A) {
            A a2 = (A) map;
            LinkedHashMap linkedHashMap = a2.f50811a;
            Object obj2 = linkedHashMap.get(obj);
            return (obj2 != null || linkedHashMap.containsKey(obj)) ? obj2 : a2.f50812b.invoke(obj);
        }
        Object obj3 = map.get(obj);
        if (obj3 != null || map.containsKey(obj)) {
            return obj3;
        }
        throw new NoSuchElementException(Rh.C.q("Key ", " is missing in the map.", obj));
    }

    public static HashMap p(Pair... pairArr) {
        HashMap hashMap = new HashMap(z.l(pairArr.length));
        v(hashMap, pairArr);
        return hashMap;
    }

    public static Map q(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return t.f50853a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(z.l(pairArr.length));
        v(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static Map r(Map map, Collection keys) {
        Intrinsics.d(map, "<this>");
        Intrinsics.d(keys, "keys");
        LinkedHashMap A9 = A(map);
        Set keySet = A9.keySet();
        Intrinsics.d(keySet, "<this>");
        keySet.removeAll(CollectionsKt__MutableCollectionsKt.o(keys));
        int size = A9.size();
        return size != 0 ? size != 1 ? A9 : z.n(A9) : t.f50853a;
    }

    public static LinkedHashMap s(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(z.l(pairArr.length));
        v(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap t(Map map, Map map2) {
        Intrinsics.d(map, "<this>");
        Intrinsics.d(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map u(Map map, Pair pair) {
        if (map.isEmpty()) {
            return z.m(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
        return linkedHashMap;
    }

    public static final void v(HashMap hashMap, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            hashMap.put(pair.f50799a, pair.f50800b);
        }
    }

    public static List w(Map map) {
        Intrinsics.d(map, "<this>");
        if (map.size() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return o.h(new Pair(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    public static Map x(Iterable iterable) {
        Intrinsics.d(iterable, "<this>");
        boolean z5 = iterable instanceof Collection;
        t tVar = t.f50853a;
        if (!z5) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            z(iterable, linkedHashMap);
            int size = linkedHashMap.size();
            return size != 0 ? size != 1 ? linkedHashMap : z.n(linkedHashMap) : tVar;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return tVar;
        }
        if (size2 == 1) {
            return z.m((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z.l(collection.size()));
        z(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static Map y(Map map) {
        Intrinsics.d(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? A(map) : z.n(map) : t.f50853a;
    }

    public static final void z(Iterable iterable, LinkedHashMap linkedHashMap) {
        Intrinsics.d(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.f50799a, pair.f50800b);
        }
    }
}
