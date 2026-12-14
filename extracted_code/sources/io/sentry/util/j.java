package io.sentry.util;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f49614a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f49615b;

    static {
        try {
            f49614a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f49614a = false;
        }
        if (f49614a) {
            f49615b = false;
            return;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                f49615b = Double.parseDouble(property) >= 9.0d;
            } else {
                f49615b = false;
            }
        } catch (Throwable unused2) {
            f49615b = false;
        }
    }
}
