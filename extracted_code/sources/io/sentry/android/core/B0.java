package io.sentry.android.core;

/* loaded from: classes4.dex */
public final class B0 implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f48124a;

    /* renamed from: b, reason: collision with root package name */
    public final long f48125b;

    /* renamed from: c, reason: collision with root package name */
    public final long f48126c;

    /* renamed from: d, reason: collision with root package name */
    public final long f48127d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f48128e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f48129f;

    /* renamed from: g, reason: collision with root package name */
    public final long f48130g;

    public B0(long j10) {
        this(j10, j10, 0L, 0L, false, false, 0L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f48125b, ((B0) obj).f48125b);
    }

    public B0(long j10, long j11, long j12, long j13, boolean z5, boolean z6, long j14) {
        this.f48124a = j10;
        this.f48125b = j11;
        this.f48126c = j12;
        this.f48127d = j13;
        this.f48128e = z5;
        this.f48129f = z6;
        this.f48130g = j14;
    }
}
