package zk;

import io.sentry.protocol.DebugImage;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.G;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zk.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5438i {

    /* renamed from: a, reason: collision with root package name */
    public static final C5432c f59225a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5432c f59226b;

    /* renamed from: c, reason: collision with root package name */
    public static final C5432c f59227c;

    /* renamed from: d, reason: collision with root package name */
    public static final C5432c f59228d;

    /* renamed from: e, reason: collision with root package name */
    public static final C5432c f59229e;

    /* renamed from: f, reason: collision with root package name */
    public static final C5432c f59230f;

    /* renamed from: g, reason: collision with root package name */
    public static final C5432c f59231g;

    /* renamed from: h, reason: collision with root package name */
    public static final C5431b f59232h;

    /* renamed from: i, reason: collision with root package name */
    public static final C5431b f59233i;

    /* renamed from: j, reason: collision with root package name */
    public static final C5431b f59234j;

    /* renamed from: k, reason: collision with root package name */
    public static final C5431b f59235k;

    /* renamed from: l, reason: collision with root package name */
    public static final C5431b f59236l;
    public static final C5431b m;
    public static final C5431b n;

    /* renamed from: o, reason: collision with root package name */
    public static final Set f59237o;

    /* renamed from: p, reason: collision with root package name */
    public static final Set f59238p;

    /* renamed from: q, reason: collision with root package name */
    public static final C5431b f59239q;

    /* renamed from: r, reason: collision with root package name */
    public static final C5431b f59240r;

    /* renamed from: s, reason: collision with root package name */
    public static final C5431b f59241s;

    /* renamed from: t, reason: collision with root package name */
    public static final C5431b f59242t;

    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        C5432c c5432c = new C5432c("kotlin");
        f59225a = c5432c;
        C5432c c2 = c5432c.c(C5435f.e("reflect"));
        f59226b = c2;
        C5432c c4 = c5432c.c(C5435f.e("collections"));
        f59227c = c4;
        C5432c c10 = c5432c.c(C5435f.e("ranges"));
        f59228d = c10;
        c5432c.c(C5435f.e(DebugImage.JVM)).c(C5435f.e("internal"));
        C5432c c11 = c5432c.c(C5435f.e("annotation"));
        f59229e = c11;
        C5432c c12 = c5432c.c(C5435f.e("internal"));
        c12.c(C5435f.e("ir"));
        C5432c c13 = c5432c.c(C5435f.e("coroutines"));
        f59230f = c13;
        f59231g = c5432c.c(C5435f.e("enums"));
        ArraysKt.o0(new C5432c[]{c5432c, c4, c10, c11, c2, c12, c13});
        AbstractC5439j.a("Nothing");
        AbstractC5439j.a("Unit");
        AbstractC5439j.a("Any");
        AbstractC5439j.a("Enum");
        AbstractC5439j.a("Annotation");
        f59232h = AbstractC5439j.a("Array");
        C5431b a2 = AbstractC5439j.a("Boolean");
        C5431b a10 = AbstractC5439j.a("Char");
        C5431b a11 = AbstractC5439j.a("Byte");
        C5431b a12 = AbstractC5439j.a("Short");
        C5431b a13 = AbstractC5439j.a("Int");
        C5431b a14 = AbstractC5439j.a("Long");
        C5431b a15 = AbstractC5439j.a("Float");
        C5431b a16 = AbstractC5439j.a("Double");
        f59233i = AbstractC5439j.f(a11);
        f59234j = AbstractC5439j.f(a12);
        f59235k = AbstractC5439j.f(a13);
        f59236l = AbstractC5439j.f(a14);
        AbstractC5439j.a("CharSequence");
        m = AbstractC5439j.a("String");
        AbstractC5439j.a("Throwable");
        AbstractC5439j.a("Cloneable");
        AbstractC5439j.e("KProperty");
        AbstractC5439j.e("KMutableProperty");
        AbstractC5439j.e("KProperty0");
        AbstractC5439j.e("KMutableProperty0");
        AbstractC5439j.e("KProperty1");
        AbstractC5439j.e("KMutableProperty1");
        AbstractC5439j.e("KProperty2");
        AbstractC5439j.e("KMutableProperty2");
        n = AbstractC5439j.e("KFunction");
        AbstractC5439j.e("KClass");
        AbstractC5439j.e("KCallable");
        AbstractC5439j.a("Comparable");
        AbstractC5439j.a("Number");
        AbstractC5439j.a("Function");
        Set o02 = ArraysKt.o0(new C5431b[]{a2, a10, a11, a12, a13, a14, a15, a16});
        f59237o = o02;
        Set set = o02;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10);
        int l10 = z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        for (Object obj : set) {
            C5435f i10 = ((C5431b) obj).i();
            Intrinsics.c(i10, "id.shortClassName");
            linkedHashMap.put(obj, AbstractC5439j.d(i10));
        }
        AbstractC5439j.c(linkedHashMap);
        Set o03 = ArraysKt.o0(new C5431b[]{f59233i, f59234j, f59235k, f59236l});
        f59238p = o03;
        Set set2 = o03;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10);
        int l11 = z.l(collectionSizeOrDefault2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(l11 >= 16 ? l11 : 16);
        for (Object obj2 : set2) {
            C5435f i11 = ((C5431b) obj2).i();
            Intrinsics.c(i11, "id.shortClassName");
            linkedHashMap2.put(obj2, AbstractC5439j.d(i11));
        }
        AbstractC5439j.c(linkedHashMap2);
        G.r(G.q(f59237o, f59238p), m);
        C5432c c5432c2 = f59230f;
        C5435f e10 = C5435f.e("Continuation");
        if (c5432c2 == null) {
            C5431b.a(3);
            throw null;
        }
        C5432c.j(e10);
        AbstractC5439j.b("Iterator");
        AbstractC5439j.b("Iterable");
        AbstractC5439j.b("Collection");
        AbstractC5439j.b("List");
        AbstractC5439j.b("ListIterator");
        AbstractC5439j.b("Set");
        C5431b b7 = AbstractC5439j.b("Map");
        AbstractC5439j.b("MutableIterator");
        AbstractC5439j.b("CharIterator");
        AbstractC5439j.b("MutableIterable");
        AbstractC5439j.b("MutableCollection");
        f59239q = AbstractC5439j.b("MutableList");
        AbstractC5439j.b("MutableListIterator");
        f59240r = AbstractC5439j.b("MutableSet");
        C5431b b8 = AbstractC5439j.b("MutableMap");
        f59241s = b8;
        b7.d(C5435f.e("Entry"));
        b8.d(C5435f.e("MutableEntry"));
        AbstractC5439j.a("Result");
        C5432c c5432c3 = f59228d;
        C5435f e11 = C5435f.e("IntRange");
        if (c5432c3 == null) {
            C5431b.a(3);
            throw null;
        }
        C5432c.j(e11);
        C5432c.j(C5435f.e("LongRange"));
        C5432c.j(C5435f.e("CharRange"));
        C5432c c5432c4 = f59229e;
        C5435f e12 = C5435f.e("AnnotationRetention");
        if (c5432c4 == null) {
            C5431b.a(3);
            throw null;
        }
        C5432c.j(e12);
        C5432c.j(C5435f.e("AnnotationTarget"));
        f59242t = new C5431b(f59231g, C5435f.e("EnumEntries"));
    }
}
