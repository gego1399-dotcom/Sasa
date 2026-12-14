package Zj;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.G;
import kotlin.jvm.internal.Intrinsics;
import sk.C4810f;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f19385a = G.r(C4810f.g("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashSet f19386b;

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f19387c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f19388d;

    /* renamed from: e, reason: collision with root package name */
    public static final LinkedHashSet f19389e;

    /* renamed from: f, reason: collision with root package name */
    public static final LinkedHashSet f19390f;

    static {
        List<Hk.c> listOf = CollectionsKt.listOf(Hk.c.BOOLEAN, Hk.c.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Hk.c cVar : listOf) {
            String b7 = cVar.e().f().b();
            Intrinsics.c(b7, "it.wrapperFqName.shortName().asString()");
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, C4810f.f(b7, cVar.f6695b + "Value()" + cVar.c()));
        }
        f19386b = G.q(G.q(G.q(G.q(G.q(G.q(linkedHashSet, C4810f.g("List", "sort(Ljava/util/Comparator;)V")), C4810f.f("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), C4810f.f("Double", "isInfinite()Z", "isNaN()Z")), C4810f.f("Float", "isInfinite()Z", "isNaN()Z")), C4810f.f("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), C4810f.f("CharSequence", "isEmpty()Z"));
        f19387c = G.q(G.q(G.q(G.q(G.q(G.q(C4810f.f("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), C4810f.g("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), C4810f.f("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), C4810f.f("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), C4810f.g("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), C4810f.g("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), C4810f.g("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f19388d = G.q(G.q(C4810f.g("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), C4810f.g("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), C4810f.g("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Hk.c cVar2 = Hk.c.BOOLEAN;
        Hk.c cVar3 = Hk.c.BYTE;
        List listOf2 = CollectionsKt.listOf(cVar2, cVar3, Hk.c.DOUBLE, Hk.c.FLOAT, cVar3, Hk.c.INT, Hk.c.LONG, Hk.c.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listOf2.iterator();
        while (it.hasNext()) {
            String b8 = ((Hk.c) it.next()).e().f().b();
            Intrinsics.c(b8, "it.wrapperFqName.shortName().asString()");
            String[] a2 = C4810f.a("Ljava/lang/String;");
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet2, C4810f.f(b8, (String[]) Arrays.copyOf(a2, a2.length)));
        }
        String[] a10 = C4810f.a("D");
        LinkedHashSet q5 = G.q(linkedHashSet2, C4810f.f("Float", (String[]) Arrays.copyOf(a10, a10.length)));
        String[] a11 = C4810f.a("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f19389e = G.q(q5, C4810f.f("String", (String[]) Arrays.copyOf(a11, a11.length)));
        String[] a12 = C4810f.a("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f19390f = C4810f.f("Throwable", (String[]) Arrays.copyOf(a12, a12.length));
    }
}
