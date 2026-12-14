package dc;

import android.content.Context;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: dc.N, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2895N extends ThreadPoolExecutor implements AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41970a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f41971b;

    public C2895N(Context context, LinkedBlockingQueue linkedBlockingQueue, ThreadFactoryC2933s0 threadFactoryC2933s0) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, linkedBlockingQueue, threadFactoryC2933s0);
        this.f41971b = context;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th2) {
        switch (this.f41970a) {
            case 0:
                if (th2 != null) {
                    AbstractC2931r0.p("Uncaught exception: ", th2, (Context) this.f41971b);
                    break;
                }
                break;
            default:
                super.afterExecute(runnable, th2);
                break;
        }
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        boolean isTerminated2;
        switch (this.f41970a) {
            case 0:
                if (this != ForkJoinPool.commonPool() && !(isTerminated = isTerminated())) {
                    shutdown();
                    boolean z5 = false;
                    while (!isTerminated) {
                        try {
                            isTerminated = awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z5) {
                                shutdownNow();
                                z5 = true;
                            }
                        }
                    }
                    if (z5) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                break;
            default:
                if (this != ForkJoinPool.commonPool() && !(isTerminated2 = isTerminated())) {
                    shutdown();
                    boolean z6 = false;
                    while (!isTerminated2) {
                        try {
                            isTerminated2 = awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused2) {
                            if (!z6) {
                                shutdownNow();
                                z6 = true;
                            }
                        }
                    }
                    if (z6) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                break;
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        switch (this.f41970a) {
            case 1:
                return new wb.j(this, runnable, obj);
            default:
                return super.newTaskFor(runnable, obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2895N(wb.i iVar) {
        super(1, 1, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue());
        this.f41971b = iVar;
        setThreadFactory(new wb.g());
        allowCoreThreadTimeOut(true);
    }
}
