package com.incognia.internal;

import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class adG {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f36900b = new AtomicReference(null);

    /* renamed from: W, reason: collision with root package name */
    public static final AtomicReference f36899W = new AtomicReference(null);

    public static void b() {
        AtomicReference atomicReference = f36900b;
        Long valueOf = Long.valueOf(SystemClock.uptimeMillis() - Process.getStartUptimeMillis());
        while (!atomicReference.compareAndSet(null, valueOf) && atomicReference.get() == null) {
        }
        AtomicReference atomicReference2 = f36899W;
        Long valueOf2 = Long.valueOf(System.currentTimeMillis());
        while (!atomicReference2.compareAndSet(null, valueOf2) && atomicReference2.get() == null) {
        }
    }
}
