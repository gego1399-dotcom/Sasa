package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class S8 {

    /* renamed from: c, reason: collision with root package name */
    public static final C2362y8 f29971c = new C2362y8(2);

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f29972a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f29973b = new AtomicInteger();

    public static int a(T8 t82, L8 l82, AbstractC2184h abstractC2184h) {
        S8 s82 = (S8) f29971c.f(l82, abstractC2184h);
        AtomicInteger atomicInteger = s82.f29973b;
        AtomicBoolean atomicBoolean = s82.f29972a;
        int incrementAndGet = atomicInteger.incrementAndGet();
        if (t82 == T8.f29986a || !atomicBoolean.compareAndSet(false, true)) {
            return -1;
        }
        try {
            t82.a();
            atomicBoolean.set(false);
            atomicInteger.addAndGet(-incrementAndGet);
            return incrementAndGet - 1;
        } catch (Throwable th2) {
            atomicBoolean.set(false);
            throw th2;
        }
    }
}
