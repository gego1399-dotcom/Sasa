package io.sentry.util;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f49619a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final l f49620b = new l();

    public static l a() {
        ThreadLocal threadLocal = f49619a;
        Integer num = (Integer) threadLocal.get();
        threadLocal.set(Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        return f49620b;
    }

    public static boolean b() {
        Integer num = (Integer) f49619a.get();
        return num != null && num.intValue() > 0;
    }
}
