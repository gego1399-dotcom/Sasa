package kk;

import Xj.m;
import bk.EnumC1541m;
import bk.EnumC1542n;
import gk.w;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.u;
import kotlin.collections.y;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f50736a = y.q(new Pair("PACKAGE", EnumSet.noneOf(EnumC1542n.class)), new Pair("TYPE", EnumSet.of(EnumC1542n.CLASS, EnumC1542n.FILE)), new Pair("ANNOTATION_TYPE", EnumSet.of(EnumC1542n.ANNOTATION_CLASS)), new Pair("TYPE_PARAMETER", EnumSet.of(EnumC1542n.TYPE_PARAMETER)), new Pair("FIELD", EnumSet.of(EnumC1542n.FIELD)), new Pair("LOCAL_VARIABLE", EnumSet.of(EnumC1542n.LOCAL_VARIABLE)), new Pair("PARAMETER", EnumSet.of(EnumC1542n.VALUE_PARAMETER)), new Pair("CONSTRUCTOR", EnumSet.of(EnumC1542n.CONSTRUCTOR)), new Pair("METHOD", EnumSet.of(EnumC1542n.FUNCTION, EnumC1542n.PROPERTY_GETTER, EnumC1542n.PROPERTY_SETTER)), new Pair("TYPE_USE", EnumSet.of(EnumC1542n.TYPE)));

    /* renamed from: b, reason: collision with root package name */
    public static final Object f50737b = y.q(new Pair("RUNTIME", EnumC1541m.f23188a), new Pair("CLASS", EnumC1541m.f23189b), new Pair("SOURCE", EnumC1541m.f23190c));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public static Ek.b a(List list) {
        int collectionSizeOrDefault;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof w) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f50736a.get(C5435f.e(((w) it.next()).f45518b.name()).b());
            if (iterable == null) {
                iterable = u.f50854a;
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, iterable);
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new Ek.i(C5431b.j(m.u), C5435f.e(((EnumC1542n) it2.next()).name())));
        }
        return new Ek.b(arrayList3, C4056e.f50735c);
    }
}
