package jk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import zk.C5431b;
import zk.C5432c;
import zk.C5438i;

/* renamed from: jk.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3986o {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f50245a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f50246b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f50245a = linkedHashMap;
        b(C5438i.f59239q, a("java.util.ArrayList", "java.util.LinkedList"));
        b(C5438i.f59240r, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(C5438i.f59241s, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        b(C5431b.j(new C5432c("java.util.function.Function")), a("java.util.function.UnaryOperator"));
        b(C5431b.j(new C5432c("java.util.function.BiFunction")), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((C5431b) entry.getKey()).b(), ((C5431b) entry.getValue()).b()));
        }
        f50246b = kotlin.collections.y.x(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C5431b.j(new C5432c(str)));
        }
        return arrayList;
    }

    public static void b(C5431b c5431b, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f50245a.put(obj, c5431b);
        }
    }
}
