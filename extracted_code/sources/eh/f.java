package eh;

import He.r;
import android.os.Handler;
import android.os.Looper;
import c6.C1595h;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f implements InterfaceC3213a {

    /* renamed from: a, reason: collision with root package name */
    public final long f44104a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f44105b;

    /* renamed from: c, reason: collision with root package name */
    public final r f44106c;

    /* renamed from: d, reason: collision with root package name */
    public final h f44107d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f44108e;

    /* renamed from: f, reason: collision with root package name */
    public final Thread f44109f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f44110g;

    /* renamed from: h, reason: collision with root package name */
    public volatile long f44111h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f44112i;

    /* renamed from: j, reason: collision with root package name */
    public volatile Thread f44113j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f44114k;

    /* renamed from: l, reason: collision with root package name */
    public final e f44115l;

    public f(long j10, r rVar, h hVar) {
        C1595h c1595h = new C1595h(12);
        this.f44104a = j10;
        this.f44105b = c1595h;
        this.f44106c = rVar;
        this.f44107d = hVar;
        this.f44108e = new Handler(Looper.getMainLooper());
        Thread thread = Looper.getMainLooper().getThread();
        Intrinsics.c(thread, "getThread(...)");
        this.f44109f = thread;
        this.f44110g = new AtomicBoolean(false);
        this.f44114k = new AtomicBoolean(false);
        this.f44115l = new e(this, 1);
    }

    @Override // eh.InterfaceC3213a
    public final void start() {
        if (this.f44112i) {
            return;
        }
        this.f44112i = true;
        this.f44110g.set(false);
        this.f44114k.set(false);
        this.f44111h = ((Number) this.f44105b.invoke()).longValue();
        Thread thread = new Thread(new e(this, 0), "MainThreadWatchdog");
        thread.setDaemon(true);
        this.f44113j = thread;
        thread.start();
    }

    @Override // eh.InterfaceC3213a
    public final void stop() {
        this.f44112i = false;
        Thread thread = this.f44113j;
        if (thread != null) {
            thread.interrupt();
        }
        this.f44113j = null;
        this.f44108e.removeCallbacks(this.f44115l);
    }
}
