package Jd;

import Fi.N;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class i extends v1.h implements ScheduledFuture {

    /* renamed from: h, reason: collision with root package name */
    public final ScheduledFuture f8471h;

    public i(h hVar) {
        this.f8471h = hVar.a(new N(11, this));
    }

    @Override // v1.h
    public final void b() {
        ScheduledFuture scheduledFuture = this.f8471h;
        Object obj = this.f56596a;
        scheduledFuture.cancel((obj instanceof v1.a) && ((v1.a) obj).f56577a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f8471h.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f8471h.getDelay(timeUnit);
    }
}
