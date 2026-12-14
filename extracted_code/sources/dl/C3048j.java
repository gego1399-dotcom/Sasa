package dl;

import java.util.concurrent.ScheduledFuture;

/* renamed from: dl.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3048j implements InterfaceC3052l {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f43007a;

    public C3048j(ScheduledFuture scheduledFuture) {
        this.f43007a = scheduledFuture;
    }

    @Override // dl.InterfaceC3052l
    public final void a(Throwable th2) {
        this.f43007a.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f43007a + ']';
    }
}
