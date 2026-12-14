package io.sentry.android.core;

import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import io.sentry.C3886t0;

/* renamed from: io.sentry.android.core.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3819i implements io.sentry.C {

    /* renamed from: a, reason: collision with root package name */
    public long f48397a;

    /* renamed from: b, reason: collision with root package name */
    public long f48398b;

    /* renamed from: c, reason: collision with root package name */
    public long f48399c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f48400d;

    @Override // io.sentry.C
    public final void a() {
        this.f48400d = true;
        this.f48399c = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f48397a = SystemClock.elapsedRealtimeNanos();
        this.f48398b = Process.getElapsedCpuTime() * 1000000;
    }

    @Override // io.sentry.C
    public final void b(C3886t0 c3886t0) {
        if (this.f48400d) {
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j10 = elapsedRealtimeNanos - this.f48397a;
            this.f48397a = elapsedRealtimeNanos;
            long elapsedCpuTime = Process.getElapsedCpuTime() * 1000000;
            long j11 = elapsedCpuTime - this.f48398b;
            this.f48398b = elapsedCpuTime;
            c3886t0.h(((j11 / j10) / this.f48399c) * 100.0d);
        }
    }
}
