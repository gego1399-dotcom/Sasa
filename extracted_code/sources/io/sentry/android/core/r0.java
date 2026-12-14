package io.sentry.android.core;

/* loaded from: classes4.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public int f48627a;

    /* renamed from: b, reason: collision with root package name */
    public int f48628b;

    /* renamed from: c, reason: collision with root package name */
    public long f48629c;

    /* renamed from: d, reason: collision with root package name */
    public long f48630d;

    /* renamed from: e, reason: collision with root package name */
    public long f48631e;

    public final void a(long j10, long j11, boolean z5, boolean z6) {
        this.f48631e += j10;
        if (z6) {
            this.f48630d += j11;
            this.f48628b++;
        } else if (z5) {
            this.f48629c += j11;
            this.f48627a++;
        }
    }

    public final int b() {
        return this.f48628b;
    }

    public final long c() {
        return this.f48630d;
    }

    public final int d() {
        return this.f48627a;
    }

    public final long e() {
        return this.f48629c;
    }

    public final int f() {
        return this.f48627a + this.f48628b;
    }

    public final long g() {
        return this.f48631e;
    }
}
