package Hh;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class K {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicLong f6537b = new AtomicLong(0);

    /* renamed from: a, reason: collision with root package name */
    public final long f6538a;

    public K(long j10) {
        this.f6538a = j10;
    }

    public static K b() {
        return new K(f6537b.incrementAndGet());
    }

    public static K c(long j10) {
        return new K(j10);
    }

    public final long d() {
        return this.f6538a;
    }
}
