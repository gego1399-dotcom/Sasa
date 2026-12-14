package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f48526a;

    /* renamed from: d, reason: collision with root package name */
    public final int f48529d;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f48528c = new AtomicInteger(0);

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f48530e = new AtomicLong(0);

    /* renamed from: b, reason: collision with root package name */
    public final e f48527b = e.f48520a;

    public h(long j10, int i10) {
        this.f48526a = j10;
        this.f48529d = i10 <= 0 ? 1 : i10;
    }

    public final boolean a() {
        this.f48527b.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        AtomicLong atomicLong = this.f48530e;
        long j10 = atomicLong.get();
        AtomicInteger atomicInteger = this.f48528c;
        if (j10 == 0 || atomicLong.get() + this.f48526a <= uptimeMillis) {
            atomicInteger.set(0);
            atomicLong.set(uptimeMillis);
            return false;
        }
        if (atomicInteger.incrementAndGet() < this.f48529d) {
            return false;
        }
        atomicInteger.set(0);
        return true;
    }
}
