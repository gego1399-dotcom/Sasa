package nc;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;

/* renamed from: nc.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4381f0 extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final Object f52614a;

    /* renamed from: b, reason: collision with root package name */
    public final BlockingQueue f52615b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f52616c = false;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4384g0 f52617d;

    public C4381f0(C4384g0 c4384g0, String str, BlockingQueue blockingQueue) {
        this.f52617d = c4384g0;
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(blockingQueue);
        this.f52614a = new Object();
        this.f52615b = blockingQueue;
        setName(str);
    }

    public final void a() {
        C4384g0 c4384g0 = this.f52617d;
        synchronized (c4384g0.f52638j) {
            try {
                if (!this.f52616c) {
                    c4384g0.f52639k.release();
                    c4384g0.f52638j.notifyAll();
                    if (this == c4384g0.f52632d) {
                        c4384g0.f52632d = null;
                    } else if (this == c4384g0.f52633e) {
                        c4384g0.f52633e = null;
                    } else {
                        S s6 = ((C4390i0) c4384g0.f50144b).f52673g;
                        C4390i0.m(s6);
                        s6.f52428g.b("Current scheduler thread is neither worker nor network");
                    }
                    this.f52616c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z5 = false;
        while (!z5) {
            try {
                this.f52617d.f52639k.acquire();
                z5 = true;
            } catch (InterruptedException e10) {
                S s6 = ((C4390i0) this.f52617d.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52431j.c(e10, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f52615b;
                C4378e0 c4378e0 = (C4378e0) blockingQueue.poll();
                if (c4378e0 != null) {
                    Process.setThreadPriority(true != c4378e0.f52604b ? 10 : threadPriority);
                    c4378e0.run();
                } else {
                    Object obj = this.f52614a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f52617d.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e11) {
                                S s10 = ((C4390i0) this.f52617d.f50144b).f52673g;
                                C4390i0.m(s10);
                                s10.f52431j.c(e11, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f52617d.f52638j) {
                        if (this.f52615b.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            a();
            throw th2;
        }
    }
}
