package Vi;

import android.os.Handler;

/* loaded from: classes4.dex */
public final class d implements Runnable, Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17054a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f17055b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f17056c;

    public d(Handler handler, Runnable runnable) {
        this.f17054a = handler;
        this.f17055b = runnable;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f17056c;
    }

    @Override // Xi.b
    public final void dispose() {
        this.f17054a.removeCallbacks(this);
        this.f17056c = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f17055b.run();
        } catch (Throwable th2) {
            K0.c.J(th2);
        }
    }
}
