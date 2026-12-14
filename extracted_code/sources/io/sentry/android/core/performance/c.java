package io.sentry.android.core.performance;

/* loaded from: classes4.dex */
public final class c implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final TimeSpan f48593a = new TimeSpan();

    /* renamed from: b, reason: collision with root package name */
    public final TimeSpan f48594b = new TimeSpan();

    public final TimeSpan a() {
        return this.f48593a;
    }

    public final TimeSpan b() {
        return this.f48594b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        int compare = Long.compare(this.f48593a.f48586c, cVar.f48593a.f48586c);
        return compare == 0 ? Long.compare(this.f48594b.f48586c, cVar.f48594b.f48586c) : compare;
    }
}
