package g3;

import C2.AbstractC0209b;
import P4.y;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import h3.ExecutorC3544a;
import java.io.IOException;

/* loaded from: classes.dex */
public final class k extends Handler implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final int f45171a;

    /* renamed from: b, reason: collision with root package name */
    public final l f45172b;

    /* renamed from: c, reason: collision with root package name */
    public final long f45173c;

    /* renamed from: d, reason: collision with root package name */
    public i f45174d;

    /* renamed from: e, reason: collision with root package name */
    public IOException f45175e;

    /* renamed from: f, reason: collision with root package name */
    public int f45176f;

    /* renamed from: g, reason: collision with root package name */
    public Thread f45177g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f45178h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f45179i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f45180j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Looper looper, l lVar, i iVar, int i10, long j10) {
        super(looper);
        this.f45180j = pVar;
        this.f45172b = lVar;
        this.f45174d = iVar;
        this.f45171a = i10;
        this.f45173c = j10;
    }

    public final void a(boolean z5) {
        this.f45179i = z5;
        this.f45175e = null;
        if (hasMessages(1)) {
            this.f45178h = true;
            removeMessages(1);
            if (!z5) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f45178h = true;
                    this.f45172b.k();
                    Thread thread = this.f45177g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (z5) {
            this.f45180j.f45187b = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            i iVar = this.f45174d;
            iVar.getClass();
            iVar.p(this.f45172b, elapsedRealtime, elapsedRealtime - this.f45173c, true);
            this.f45174d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = elapsedRealtime - this.f45173c;
        i iVar = this.f45174d;
        iVar.getClass();
        iVar.e(this.f45172b, elapsedRealtime, j10, this.f45176f);
        this.f45175e = null;
        p pVar = this.f45180j;
        ExecutorC3544a executorC3544a = pVar.f45186a;
        k kVar = pVar.f45187b;
        kVar.getClass();
        executorC3544a.execute(kVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f45179i) {
            return;
        }
        int i10 = message.what;
        if (i10 == 1) {
            b();
            return;
        }
        if (i10 == 4) {
            throw ((Error) message.obj);
        }
        this.f45180j.f45187b = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = elapsedRealtime - this.f45173c;
        i iVar = this.f45174d;
        iVar.getClass();
        if (this.f45178h) {
            iVar.p(this.f45172b, elapsedRealtime, j10, false);
            return;
        }
        int i11 = message.what;
        if (i11 == 2) {
            try {
                iVar.t(this.f45172b, elapsedRealtime, j10);
                return;
            } catch (RuntimeException e10) {
                AbstractC0209b.d("LoadTask", "Unexpected exception handling load completed", e10);
                this.f45180j.f45188c = new o(e10);
                return;
            }
        }
        if (i11 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f45175e = iOException;
        int i12 = this.f45176f + 1;
        this.f45176f = i12;
        j o3 = iVar.o(this.f45172b, elapsedRealtime, j10, iOException, i12);
        int i13 = o3.f45169a;
        if (i13 == 3) {
            this.f45180j.f45188c = this.f45175e;
            return;
        }
        if (i13 != 2) {
            if (i13 == 1) {
                this.f45176f = 1;
            }
            long j11 = o3.f45170b;
            if (j11 == -9223372036854775807L) {
                j11 = Math.min((this.f45176f - 1) * 1000, 5000);
            }
            p pVar = this.f45180j;
            y.x(pVar.f45187b == null);
            pVar.f45187b = this;
            if (j11 > 0) {
                sendEmptyMessageDelayed(1, j11);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        try {
            synchronized (this) {
                z5 = this.f45178h;
                this.f45177g = Thread.currentThread();
            }
            if (!z5) {
                Trace.beginSection("load:".concat(this.f45172b.getClass().getSimpleName()));
                try {
                    this.f45172b.b();
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            synchronized (this) {
                this.f45177g = null;
                Thread.interrupted();
            }
            if (this.f45179i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e10) {
            if (this.f45179i) {
                return;
            }
            obtainMessage(3, e10).sendToTarget();
        } catch (Exception e11) {
            if (this.f45179i) {
                return;
            }
            AbstractC0209b.d("LoadTask", "Unexpected exception loading stream", e11);
            obtainMessage(3, new o(e11)).sendToTarget();
        } catch (OutOfMemoryError e12) {
            if (this.f45179i) {
                return;
            }
            AbstractC0209b.d("LoadTask", "OutOfMemory error loading stream", e12);
            obtainMessage(3, new o(e12)).sendToTarget();
        } catch (Error e13) {
            if (!this.f45179i) {
                AbstractC0209b.d("LoadTask", "Unexpected error loading stream", e13);
                obtainMessage(4, e13).sendToTarget();
            }
            throw e13;
        }
    }
}
