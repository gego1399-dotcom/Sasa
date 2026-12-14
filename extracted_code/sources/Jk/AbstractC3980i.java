package jk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* renamed from: jk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3980i {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f50238a;

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f50239b;

    /* renamed from: c, reason: collision with root package name */
    public static final Set f50240c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f50241d;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        C5434e c5434e = Xj.m.f18461j;
        Pair pair = new Pair(c5434e.b(C5435f.e("name")).g(), C5435f.e("name"));
        Pair pair2 = new Pair(c5434e.b(C5435f.e("ordinal")).g(), C5435f.e("ordinal"));
        Pair pair3 = new Pair(Xj.m.f18426B.c(C5435f.e("size")), C5435f.e("size"));
        C5432c c5432c = Xj.m.f18430F;
        Map q5 = kotlin.collections.y.q(pair, pair2, pair3, new Pair(c5432c.c(C5435f.e("size")), C5435f.e("size")), new Pair(Xj.m.f18456e.b(C5435f.e("length")).g(), C5435f.e("length")), new Pair(c5432c.c(C5435f.e("keys")), C5435f.e("keySet")), new Pair(c5432c.c(C5435f.e("values")), C5435f.e("values")), new Pair(c5432c.c(C5435f.e("entries")), C5435f.e("entrySet")));
        f50238a = q5;
        Set<Map.Entry> entrySet = q5.entrySet();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (Map.Entry entry : entrySet) {
            arrayList.add(new Pair(((C5432c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair4 = (Pair) it.next();
            C5435f c5435f = (C5435f) pair4.getSecond();
            Object obj = linkedHashMap.get(c5435f);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(c5435f, obj);
            }
            ((List) obj).add((C5435f) pair4.getFirst());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.z.l(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Iterable iterable = (Iterable) entry2.getValue();
            Intrinsics.d(iterable, "<this>");
            linkedHashMap2.put(key, CollectionsKt.G0(CollectionsKt.J0(iterable)));
        }
        f50239b = linkedHashMap2;
        Set keySet = f50238a.keySet();
        f50240c = keySet;
        Set set = keySet;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C5432c) it2.next()).f());
        }
        f50241d = CollectionsKt.K0(arrayList2);
    }
}
