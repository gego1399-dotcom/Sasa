package rk;

import V3.C0989t;
import java.util.LinkedHashMap;

/* renamed from: rk.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4738j {

    /* renamed from: a, reason: collision with root package name */
    public static final C4732d f54663a = new C4732d(EnumC4735g.f54655b, false);

    /* renamed from: b, reason: collision with root package name */
    public static final C4732d f54664b;

    /* renamed from: c, reason: collision with root package name */
    public static final C4732d f54665c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f54666d;

    static {
        EnumC4735g enumC4735g = EnumC4735g.f54656c;
        f54664b = new C4732d(enumC4735g, false);
        f54665c = new C4732d(enumC4735g, true);
        String concat = "java/lang/".concat("Object");
        String concat2 = "java/util/function/".concat("Predicate");
        String concat3 = "java/util/function/".concat("Function");
        String concat4 = "java/util/function/".concat("Consumer");
        String concat5 = "java/util/function/".concat("BiFunction");
        String concat6 = "java/util/function/".concat("BiConsumer");
        String concat7 = "java/util/function/".concat("UnaryOperator");
        String concat8 = "java/util/".concat("stream/Stream");
        String concat9 = "java/util/".concat("Optional");
        ai.n nVar = new ai.n(3);
        new C4745q(nVar, "java/util/".concat("Iterator")).a("forEachRemaining", new C0989t(concat4, 6));
        new C4745q(nVar, "java/lang/".concat("Iterable")).a("spliterator", new Mk.k(1));
        C4745q c4745q = new C4745q(nVar, "java/util/".concat("Collection"));
        c4745q.a("removeIf", new C0989t(concat2, 12));
        c4745q.a("stream", new C0989t(concat8, 13));
        c4745q.a("parallelStream", new C0989t(concat8, 14));
        new C4745q(nVar, "java/util/".concat("List")).a("replaceAll", new C0989t(concat7, 15));
        C4745q c4745q2 = new C4745q(nVar, "java/util/".concat("Map"));
        c4745q2.a("forEach", new C0989t(concat6, 16));
        c4745q2.a("putIfAbsent", new C0989t(concat, 17));
        c4745q2.a("replace", new C0989t(concat, 18));
        c4745q2.a("replace", new C0989t(concat, 19));
        c4745q2.a("replaceAll", new C0989t(concat5, 20));
        c4745q2.a("compute", new C4737i(concat, concat5, 0));
        c4745q2.a("computeIfAbsent", new C4737i(concat, concat3, 1));
        c4745q2.a("computeIfPresent", new C4737i(concat, concat5, 2));
        c4745q2.a("merge", new C4737i(concat, concat5, 3));
        C4745q c4745q3 = new C4745q(nVar, concat9);
        c4745q3.a("empty", new C0989t(concat9, 21));
        c4745q3.a("of", new C4737i(concat, concat9, 4));
        c4745q3.a("ofNullable", new C4737i(concat, concat9, 5));
        c4745q3.a("get", new C0989t(concat, 22));
        c4745q3.a("ifPresent", new C0989t(concat4, 23));
        new C4745q(nVar, "java/lang/".concat("ref/Reference")).a("get", new C0989t(concat, 24));
        new C4745q(nVar, concat2).a("test", new C0989t(concat, 25));
        new C4745q(nVar, "java/util/function/".concat("BiPredicate")).a("test", new C0989t(concat, 26));
        new C4745q(nVar, concat4).a("accept", new C0989t(concat, 7));
        new C4745q(nVar, concat6).a("accept", new C0989t(concat, 8));
        new C4745q(nVar, concat3).a("apply", new C0989t(concat, 9));
        new C4745q(nVar, concat5).a("apply", new C0989t(concat, 10));
        new C4745q(nVar, "java/util/function/".concat("Supplier")).a("get", new C0989t(concat, 11));
        f54666d = nVar.f19976a;
    }
}
