package E6;

import java.util.concurrent.ThreadFactory;
import uj.C4979a;

/* renamed from: E6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ThreadFactoryC0288b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4002a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f4002a) {
            case 0:
                return new Thread(new RunnableC0287a(runnable, 0), "glide-active-resources");
            case 1:
                return new O1.l(runnable);
            default:
                C4979a c4979a = new C4979a(runnable);
                C4979a.f55951c = c4979a;
                c4979a.setName("EventThread");
                C4979a.f55951c.setDaemon(Thread.currentThread().isDaemon());
                return C4979a.f55951c;
        }
    }
}
