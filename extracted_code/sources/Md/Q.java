package md;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* loaded from: classes3.dex */
public final class Q extends AbstractOwnableSynchronizer implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final S f51805a;

    public Q(S s6) {
        this.f51805a = s6;
    }

    public static void a(Q q5, Thread thread) {
        q5.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f51805a.toString();
    }
}
