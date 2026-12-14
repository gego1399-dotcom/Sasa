package io.sentry.android.core.internal.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import io.sentry.util.thread.IThreadChecker;

/* loaded from: classes.dex */
public final class f implements IThreadChecker {

    /* renamed from: a, reason: collision with root package name */
    public static final f f48521a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile long f48522b;

    static {
        f fVar = new f();
        new Handler(Looper.getMainLooper()).post(new Aa.a(8));
        f48521a = fVar;
        f48522b = Process.myTid();
    }

    public static long d(Thread thread) {
        return Build.VERSION.SDK_INT >= 36 ? thread.threadId() : thread.getId();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final boolean a() {
        return d(Looper.getMainLooper().getThread()) == d(Thread.currentThread());
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final String b() {
        return a() ? "main" : Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final long c() {
        return Process.myTid();
    }
}
