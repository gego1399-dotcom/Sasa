package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.internal.measurement.g8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2183g8 {

    /* renamed from: c, reason: collision with root package name */
    public static final C2183g8 f30215c;

    /* renamed from: a, reason: collision with root package name */
    public final UUID f30216a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f30217b;

    static {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            f30215c = new C2183g8(UUID.randomUUID(), new SecureRandom().nextLong());
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    public C2183g8(UUID uuid, long j10) {
        this.f30216a = uuid;
        this.f30217b = new AtomicLong((j10 ^ 25214903917L) & 281474976710655L);
    }

    public final long a() {
        AtomicLong atomicLong;
        long j10;
        do {
            atomicLong = this.f30217b;
            j10 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j10, ((25214903917L * (((j10 * 25214903917L) + 11) & 281474976710655L)) + 11) & 281474976710655L));
        return (((int) (r5 >>> 16)) << 32) + ((int) (r3 >>> 16));
    }

    public final UUID b() {
        long a2 = a() & (-61441);
        long a10 = a() >>> 2;
        UUID uuid = this.f30216a;
        return new UUID(a2 ^ uuid.getMostSignificantBits(), a10 ^ uuid.getLeastSignificantBits());
    }
}
