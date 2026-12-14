package io.sentry.android.core.internal.util;

/* loaded from: classes4.dex */
public final class q implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f48555a;

    /* renamed from: b, reason: collision with root package name */
    public final long f48556b;

    public q(long j10) {
        this(j10, j10);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        int compare = Long.compare(this.f48556b, qVar.f48556b);
        return compare != 0 ? compare : Long.compare(this.f48555a, qVar.f48555a);
    }

    public q(long j10, long j11) {
        this.f48555a = j10;
        this.f48556b = j11;
    }
}
