package ya;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public static final A f58364a;

    /* renamed from: b, reason: collision with root package name */
    public static final A f58365b;

    /* renamed from: c, reason: collision with root package name */
    public static final A f58366c;

    /* renamed from: d, reason: collision with root package name */
    public static final A f58367d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ A[] f58368e;

    static {
        A a2 = new A("REQUESTS", 0);
        f58364a = a2;
        A a10 = new A("INCLUDE_ACCESS_TOKENS", 1);
        A a11 = new A("INCLUDE_RAW_RESPONSES", 2);
        f58365b = a11;
        A a12 = new A("CACHE", 3);
        A a13 = new A("APP_EVENTS", 4);
        f58366c = a13;
        A a14 = new A("DEVELOPER_ERRORS", 5);
        f58367d = a14;
        f58368e = new A[]{a2, a10, a11, a12, a13, a14, new A("GRAPH_API_DEBUG_WARNING", 6), new A("GRAPH_API_DEBUG_INFO", 7)};
    }

    public static A valueOf(String value) {
        Intrinsics.d(value, "value");
        return (A) Enum.valueOf(A.class, value);
    }

    public static A[] values() {
        return (A[]) Arrays.copyOf(f58368e, 8);
    }
}
