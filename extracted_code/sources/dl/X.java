package dl;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes4.dex */
public final class X implements Y {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f42971a;

    public X(ScheduledFuture scheduledFuture) {
        this.f42971a = scheduledFuture;
    }

    @Override // dl.Y
    public final void dispose() {
        this.f42971a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f42971a + ']';
    }
}
