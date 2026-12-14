package io.sentry.android.core.performance;

import android.os.SystemClock;
import io.sentry.l1;

/* loaded from: classes.dex */
public final class TimeSpan implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public String f48584a;

    /* renamed from: b, reason: collision with root package name */
    public long f48585b;

    /* renamed from: c, reason: collision with root package name */
    public long f48586c;

    /* renamed from: d, reason: collision with root package name */
    public long f48587d;

    public final long a() {
        if (f()) {
            return this.f48587d - this.f48586c;
        }
        return 0L;
    }

    public final long b() {
        if (!e()) {
            return 0L;
        }
        return a() + this.f48585b;
    }

    public final l1 c() {
        if (e()) {
            return new l1(this.f48585b * 1000000);
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f48585b, ((TimeSpan) obj).f48585b);
    }

    public final boolean d() {
        return this.f48587d == 0;
    }

    public final boolean e() {
        return this.f48586c != 0;
    }

    public final boolean f() {
        return this.f48587d != 0;
    }

    public final void g(long j10) {
        this.f48586c = j10;
        this.f48585b = System.currentTimeMillis() - (SystemClock.uptimeMillis() - this.f48586c);
    }
}
