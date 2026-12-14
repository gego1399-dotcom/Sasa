package Gh;

import Vb.b;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5738a;

    /* renamed from: b, reason: collision with root package name */
    public int f5739b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f5738a) {
            case 0:
                Thread thread = new Thread(runnable);
                StringBuilder sb2 = new StringBuilder("flutter-worker-");
                int i10 = this.f5739b;
                this.f5739b = i10 + 1;
                sb2.append(i10);
                thread.setName(sb2.toString());
                return thread;
            case 1:
                StringBuilder sb3 = new StringBuilder("SentryExecutorServiceThreadFactory-");
                int i11 = this.f5739b;
                this.f5739b = i11 + 1;
                sb3.append(i11);
                b bVar = new b(runnable, sb3.toString());
                bVar.setDaemon(true);
                return bVar;
            default:
                StringBuilder sb4 = new StringBuilder("SentryAsyncConnection-");
                int i12 = this.f5739b;
                this.f5739b = i12 + 1;
                sb4.append(i12);
                Thread thread2 = new Thread(runnable, sb4.toString());
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
