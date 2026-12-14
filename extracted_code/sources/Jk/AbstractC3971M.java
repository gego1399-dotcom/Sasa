package jk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: jk.M, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3971M {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f50205a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f50206b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f50207c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f50208d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f50209e;

    /* renamed from: f, reason: collision with root package name */
    public static final Set f50210f;

    /* renamed from: g, reason: collision with root package name */
    public static final C3968J f50211g;

    /* renamed from: h, reason: collision with root package name */
    public static final Object f50212h;

    /* renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f50213i;

    /* renamed from: j, reason: collision with root package name */
    public static final ArrayList f50214j;

    /* renamed from: k, reason: collision with root package name */
    public static final LinkedHashMap f50215k;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Object, java.util.Map] */
    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        int collectionSizeOrDefault4;
        int collectionSizeOrDefault5;
        int collectionSizeOrDefault6;
        int collectionSizeOrDefault7;
        int collectionSizeOrDefault8;
        Set<String> o02 = ArraysKt.o0(new String[]{"containsAll", "removeAll", "retainAll"});
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(o02, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (String str : o02) {
            String c2 = Hk.c.BOOLEAN.c();
            Intrinsics.c(c2, "BOOLEAN.desc");
            arrayList.add(C3988q.a("java/util/Collection", str, "Ljava/util/Collection;", c2));
        }
        f50205a = arrayList;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C3968J) it.next()).f50198b);
        }
        f50206b = arrayList2;
        ArrayList arrayList3 = f50205a;
        collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10);
        ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault3);
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((C3968J) it2.next()).f50197a.b());
        }
        String concat = "java/util/".concat("Collection");
        Hk.c cVar = Hk.c.BOOLEAN;
        String c4 = cVar.c();
        Intrinsics.c(c4, "BOOLEAN.desc");
        C3968J a2 = C3988q.a(concat, "contains", "Ljava/lang/Object;", c4);
        EnumC3970L enumC3970L = EnumC3970L.f50201d;
        Pair pair = new Pair(a2, enumC3970L);
        String concat2 = "java/util/".concat("Collection");
        String c10 = cVar.c();
        Intrinsics.c(c10, "BOOLEAN.desc");
        Pair pair2 = new Pair(C3988q.a(concat2, "remove", "Ljava/lang/Object;", c10), enumC3970L);
        String concat3 = "java/util/".concat("Map");
        String c11 = cVar.c();
        Intrinsics.c(c11, "BOOLEAN.desc");
        Pair pair3 = new Pair(C3988q.a(concat3, "containsKey", "Ljava/lang/Object;", c11), enumC3970L);
        String concat4 = "java/util/".concat("Map");
        String c12 = cVar.c();
        Intrinsics.c(c12, "BOOLEAN.desc");
        Pair pair4 = new Pair(C3988q.a(concat4, "containsValue", "Ljava/lang/Object;", c12), enumC3970L);
        String concat5 = "java/util/".concat("Map");
        String c13 = cVar.c();
        Intrinsics.c(c13, "BOOLEAN.desc");
        Pair pair5 = new Pair(C3988q.a(concat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", c13), enumC3970L);
        Pair pair6 = new Pair(C3988q.a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), EnumC3970L.f50202e);
        C3968J a10 = C3988q.a("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        EnumC3970L enumC3970L2 = EnumC3970L.f50199b;
        Pair pair7 = new Pair(a10, enumC3970L2);
        Pair pair8 = new Pair(C3988q.a("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), enumC3970L2);
        String concat6 = "java/util/".concat("List");
        Hk.c cVar2 = Hk.c.INT;
        String c14 = cVar2.c();
        Intrinsics.c(c14, "INT.desc");
        C3968J a11 = C3988q.a(concat6, "indexOf", "Ljava/lang/Object;", c14);
        EnumC3970L enumC3970L3 = EnumC3970L.f50200c;
        Pair pair9 = new Pair(a11, enumC3970L3);
        String concat7 = "java/util/".concat("List");
        String c15 = cVar2.c();
        Intrinsics.c(c15, "INT.desc");
        Map q5 = kotlin.collections.y.q(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(C3988q.a(concat7, "lastIndexOf", "Ljava/lang/Object;", c15), enumC3970L3));
        f50207c = q5;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.z.l(q5.size()));
        for (Map.Entry entry : q5.entrySet()) {
            linkedHashMap.put(((C3968J) entry.getKey()).f50198b, entry.getValue());
        }
        f50208d = linkedHashMap;
        LinkedHashSet q10 = kotlin.collections.G.q(f50207c.keySet(), f50205a);
        collectionSizeOrDefault4 = CollectionsKt__IterablesKt.collectionSizeOrDefault(q10, 10);
        ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault4);
        Iterator it3 = q10.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((C3968J) it3.next()).f50197a);
        }
        f50209e = CollectionsKt.K0(arrayList5);
        collectionSizeOrDefault5 = CollectionsKt__IterablesKt.collectionSizeOrDefault(q10, 10);
        ArrayList arrayList6 = new ArrayList(collectionSizeOrDefault5);
        Iterator it4 = q10.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((C3968J) it4.next()).f50198b);
        }
        f50210f = CollectionsKt.K0(arrayList6);
        Hk.c cVar3 = Hk.c.INT;
        String c16 = cVar3.c();
        Intrinsics.c(c16, "INT.desc");
        C3968J a12 = C3988q.a("java/util/List", "removeAt", c16, "Ljava/lang/Object;");
        f50211g = a12;
        String concat8 = "java/lang/".concat("Number");
        String c17 = Hk.c.BYTE.c();
        Intrinsics.c(c17, "BYTE.desc");
        Pair pair10 = new Pair(C3988q.a(concat8, "toByte", "", c17), C5435f.e("byteValue"));
        String concat9 = "java/lang/".concat("Number");
        String c18 = Hk.c.SHORT.c();
        Intrinsics.c(c18, "SHORT.desc");
        Pair pair11 = new Pair(C3988q.a(concat9, "toShort", "", c18), C5435f.e("shortValue"));
        String concat10 = "java/lang/".concat("Number");
        String c19 = cVar3.c();
        Intrinsics.c(c19, "INT.desc");
        Pair pair12 = new Pair(C3988q.a(concat10, "toInt", "", c19), C5435f.e("intValue"));
        String concat11 = "java/lang/".concat("Number");
        String c20 = Hk.c.LONG.c();
        Intrinsics.c(c20, "LONG.desc");
        Pair pair13 = new Pair(C3988q.a(concat11, "toLong", "", c20), C5435f.e("longValue"));
        String concat12 = "java/lang/".concat("Number");
        String c21 = Hk.c.FLOAT.c();
        Intrinsics.c(c21, "FLOAT.desc");
        Pair pair14 = new Pair(C3988q.a(concat12, "toFloat", "", c21), C5435f.e("floatValue"));
        String concat13 = "java/lang/".concat("Number");
        String c22 = Hk.c.DOUBLE.c();
        Intrinsics.c(c22, "DOUBLE.desc");
        Pair pair15 = new Pair(C3988q.a(concat13, "toDouble", "", c22), C5435f.e("doubleValue"));
        Pair pair16 = new Pair(a12, C5435f.e("remove"));
        String concat14 = "java/lang/".concat("CharSequence");
        String c23 = cVar3.c();
        Intrinsics.c(c23, "INT.desc");
        String c24 = Hk.c.CHAR.c();
        Intrinsics.c(c24, "CHAR.desc");
        Map q11 = kotlin.collections.y.q(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(C3988q.a(concat14, "get", c23, c24), C5435f.e("charAt")));
        f50212h = q11;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.z.l(q11.size()));
        for (Map.Entry entry2 : q11.entrySet()) {
            linkedHashMap2.put(((C3968J) entry2.getKey()).f50198b, entry2.getValue());
        }
        f50213i = linkedHashMap2;
        Set keySet = f50212h.keySet();
        collectionSizeOrDefault6 = CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10);
        ArrayList arrayList7 = new ArrayList(collectionSizeOrDefault6);
        Iterator it5 = keySet.iterator();
        while (it5.hasNext()) {
            arrayList7.add(((C3968J) it5.next()).f50197a);
        }
        f50214j = arrayList7;
        Set<Map.Entry> entrySet = f50212h.entrySet();
        collectionSizeOrDefault7 = CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10);
        ArrayList arrayList8 = new ArrayList(collectionSizeOrDefault7);
        for (Map.Entry entry3 : entrySet) {
            arrayList8.add(new Pair(((C3968J) entry3.getKey()).f50197a, entry3.getValue()));
        }
        collectionSizeOrDefault8 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault8);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(l10);
        Iterator it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            Pair pair17 = (Pair) it6.next();
            linkedHashMap3.put((C5435f) pair17.getSecond(), (C5435f) pair17.getFirst());
        }
        f50215k = linkedHashMap3;
    }
}
