package il;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: il.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3772a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f47212a;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f47212a = method;
    }
}
