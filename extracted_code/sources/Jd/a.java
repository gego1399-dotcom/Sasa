package Jd;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f8443e = Executors.defaultThreadFactory();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f8444a = new AtomicLong();

    /* renamed from: b, reason: collision with root package name */
    public final String f8445b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8446c;

    /* renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f8447d;

    public a(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f8445b = str;
        this.f8446c = i10;
        this.f8447d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = f8443e.newThread(new A2.j(12, this, runnable));
        Locale locale = Locale.ROOT;
        newThread.setName(this.f8445b + " Thread #" + this.f8444a.getAndIncrement());
        return newThread;
    }
}
