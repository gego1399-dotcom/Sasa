package dc;

import java.util.concurrent.ThreadFactory;

/* renamed from: dc.s0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC2933s0 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42257a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f42257a) {
            case 0:
                return new Thread(runnable, "google-tag-manager-background-thread");
            default:
                return new Thread(runnable, "google-tag-manager-scheduler-thread");
        }
    }
}
