package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class k implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicLong f49616c = new AtomicLong(System.nanoTime());

    /* renamed from: a, reason: collision with root package name */
    public long f49617a;

    /* renamed from: b, reason: collision with root package name */
    public final long f49618b;

    public k() {
        long a2 = a();
        long a10 = (a() << 1) | 1;
        this.f49618b = a10;
        this.f49617a = a10 + a2;
    }

    public static long a() {
        AtomicLong atomicLong;
        long j10;
        long j11;
        do {
            atomicLong = f49616c;
            j10 = atomicLong.get();
            long j12 = (j10 >> 12) ^ j10;
            long j13 = j12 ^ (j12 << 25);
            j11 = (j13 ^ (j13 >> 27)) * 2685821657736338717L;
        } while (!atomicLong.compareAndSet(j10, j11));
        return j11;
    }

    public final void b(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            this.f49617a = (this.f49617a * 6364136223846793005L) + this.f49618b;
            bArr[i10] = (byte) ((((r1 >>> 22) ^ r1) >>> ((int) ((r1 >>> 61) + 22))) >>> 24);
        }
    }

    public final double c() {
        long j10 = this.f49617a * 6364136223846793005L;
        long j11 = this.f49618b;
        long j12 = j10 + j11;
        long j13 = (((j12 >>> 22) ^ j12) >>> ((int) ((j12 >>> 61) + 22))) & 4294967295L;
        this.f49617a = (j12 * 6364136223846793005L) + j11;
        return (((j13 >>> 6) << 27) + (((((r0 >>> 22) ^ r0) >>> ((int) ((r0 >>> 61) + 22))) & 4294967295L) >>> 5)) / 9.007199254740992E15d;
    }
}
