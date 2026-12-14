package kl;

import Rh.C;
import dl.J;

/* renamed from: kl.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4066j extends AbstractRunnableC4065i {

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f50781c;

    public C4066j(Runnable runnable, long j10, boolean z5) {
        super(j10, z5);
        this.f50781c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50781c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f50781c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(J.p(runnable));
        sb2.append(", ");
        sb2.append(this.f50779a);
        sb2.append(", ");
        return C.s(sb2, this.f50780b ? "Blocking" : "Non-blocking", ']');
    }
}
