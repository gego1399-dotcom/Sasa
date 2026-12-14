package com.google.android.gms.net;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class c implements AutoCloseable {

    /* renamed from: c, reason: collision with root package name */
    public final int f30885c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f30886d;

    /* renamed from: e, reason: collision with root package name */
    public final float f30887e;

    /* renamed from: f, reason: collision with root package name */
    public int f30888f = 13;

    /* renamed from: a, reason: collision with root package name */
    public final long f30883a = System.currentTimeMillis();

    /* renamed from: b, reason: collision with root package name */
    public final long f30884b = SystemClock.uptimeMillis();

    public c(Context context, int i10, float f6) {
        this.f30885c = i10;
        this.f30886d = context;
        this.f30887e = f6;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Context context = this.f30886d;
        if (b.f30879c == null) {
            synchronized (b.f30880d) {
                try {
                    if (b.f30879c == null) {
                        b.f30879c = new b(context);
                    }
                } finally {
                }
            }
        }
        b bVar = b.f30879c;
        int i10 = this.f30888f;
        long currentTimeMillis = System.currentTimeMillis();
        long uptimeMillis = SystemClock.uptimeMillis() - this.f30884b;
        if (ThreadLocalRandom.current().nextFloat() < this.f30887e) {
            int i11 = (int) uptimeMillis;
            long j10 = this.f30883a;
            int i12 = this.f30885c;
            synchronized (bVar) {
                AtomicLong atomicLong = bVar.f30882b;
                if (atomicLong.get() != -1 && SystemClock.uptimeMillis() - atomicLong.get() <= 1800000) {
                    return;
                }
                bVar.f30881a.log(new TelemetryData(0, Arrays.asList(new MethodInvocation(i12, i10, -1, j10, currentTimeMillis, null, null, 368, i11)))).d(new Zg.a(5, bVar));
            }
        }
    }
}
