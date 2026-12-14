package Vl;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class M {

    /* renamed from: d, reason: collision with root package name */
    public static final L f17128d = new L();

    /* renamed from: a, reason: collision with root package name */
    public boolean f17129a;

    /* renamed from: b, reason: collision with root package name */
    public long f17130b;

    /* renamed from: c, reason: collision with root package name */
    public long f17131c;

    public M a() {
        this.f17129a = false;
        return this;
    }

    public M b() {
        this.f17131c = 0L;
        return this;
    }

    public long c() {
        if (this.f17129a) {
            return this.f17130b;
        }
        throw new IllegalStateException("No deadline");
    }

    public M d(long j10) {
        this.f17129a = true;
        this.f17130b = j10;
        return this;
    }

    public boolean e() {
        return this.f17129a;
    }

    public void f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f17129a && this.f17130b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public M g(long j10, TimeUnit unit) {
        Intrinsics.d(unit, "unit");
        if (j10 < 0) {
            throw new IllegalArgumentException(A.B.k(j10, "timeout < 0: ").toString());
        }
        this.f17131c = unit.toNanos(j10);
        return this;
    }

    public long h() {
        return this.f17131c;
    }
}
