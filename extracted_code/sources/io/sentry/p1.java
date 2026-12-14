package io.sentry;

/* loaded from: classes.dex */
public final class p1 extends N0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f49216a;

    /* renamed from: b, reason: collision with root package name */
    public final long f49217b;

    public p1(long j10, long j11) {
        this.f49216a = j10;
        this.f49217b = j11;
    }

    @Override // io.sentry.N0, java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(N0 n02) {
        if (!(n02 instanceof p1)) {
            return super.compareTo(n02);
        }
        p1 p1Var = (p1) n02;
        long j10 = p1Var.f49216a;
        long j11 = this.f49216a;
        return j11 == j10 ? Long.compare(this.f49217b, p1Var.f49217b) : Long.compare(j11, j10);
    }

    @Override // io.sentry.N0
    public final long b(N0 n02) {
        return n02 instanceof p1 ? this.f49217b - ((p1) n02).f49217b : super.b(n02);
    }

    @Override // io.sentry.N0
    public final long c(N0 n02) {
        if (!(n02 instanceof p1)) {
            return super.c(n02);
        }
        p1 p1Var = (p1) n02;
        long j10 = p1Var.f49217b;
        int compareTo = compareTo(n02);
        long j11 = this.f49217b;
        if (compareTo < 0) {
            return d() + (j10 - j11);
        }
        return p1Var.d() + (j11 - j10);
    }

    @Override // io.sentry.N0
    public final long d() {
        return this.f49216a * 1000000;
    }

    public p1() {
        this(System.currentTimeMillis(), System.nanoTime());
    }
}
