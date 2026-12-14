package uj;

import E6.RunnableC0287a;
import E6.ThreadFactoryC0288b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

/* renamed from: uj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4979a extends Thread {

    /* renamed from: c, reason: collision with root package name */
    public static C4979a f55951c;

    /* renamed from: d, reason: collision with root package name */
    public static ExecutorService f55952d;

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f55949a = Logger.getLogger(C4979a.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadFactoryC0288b f55950b = new ThreadFactoryC0288b(2);

    /* renamed from: e, reason: collision with root package name */
    public static int f55953e = 0;

    public static void a(Runnable runnable) {
        if (Thread.currentThread() == f55951c) {
            runnable.run();
        } else {
            b(runnable);
        }
    }

    public static void b(Runnable runnable) {
        ExecutorService executorService;
        synchronized (C4979a.class) {
            try {
                f55953e++;
                if (f55952d == null) {
                    f55952d = Executors.newSingleThreadExecutor(f55950b);
                }
                executorService = f55952d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executorService.execute(new RunnableC0287a(runnable, 2));
    }
}
