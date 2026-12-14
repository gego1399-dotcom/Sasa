package md;

import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class F extends AtomicReference implements Executor, Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f51790e = 0;

    /* renamed from: a, reason: collision with root package name */
    public I7 f51791a;

    /* renamed from: b, reason: collision with root package name */
    public Executor f51792b;

    /* renamed from: c, reason: collision with root package name */
    public Runnable f51793c;

    /* renamed from: d, reason: collision with root package name */
    public Thread f51794d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == E.f51787b) {
            this.f51792b = null;
            this.f51791a = null;
            return;
        }
        this.f51794d = Thread.currentThread();
        try {
            I7 i72 = this.f51791a;
            Objects.requireNonNull(i72);
            C2914i0 c2914i0 = (C2914i0) i72.f31783b;
            if (((Thread) c2914i0.f42131c) == this.f51794d) {
                this.f51791a = null;
                P4.y.x(((Runnable) c2914i0.f42130b) == null);
                c2914i0.f42130b = runnable;
                Executor executor = this.f51792b;
                Objects.requireNonNull(executor);
                c2914i0.f42132d = executor;
                this.f51792b = null;
            } else {
                Executor executor2 = this.f51792b;
                Objects.requireNonNull(executor2);
                this.f51792b = null;
                this.f51793c = runnable;
                executor2.execute(this);
            }
            this.f51794d = null;
        } catch (Throwable th2) {
            this.f51794d = null;
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread currentThread = Thread.currentThread();
        if (currentThread != this.f51794d) {
            Runnable runnable = this.f51793c;
            Objects.requireNonNull(runnable);
            this.f51793c = null;
            runnable.run();
            return;
        }
        C2914i0 c2914i0 = new C2914i0(12);
        c2914i0.f42131c = currentThread;
        I7 i72 = this.f51791a;
        Objects.requireNonNull(i72);
        i72.f31783b = c2914i0;
        this.f51791a = null;
        try {
            Runnable runnable2 = this.f51793c;
            Objects.requireNonNull(runnable2);
            this.f51793c = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = (Runnable) c2914i0.f42130b;
                if (runnable3 == null || (executor = (Executor) c2914i0.f42132d) == null) {
                    break;
                }
                c2914i0.f42130b = null;
                c2914i0.f42132d = null;
                executor.execute(runnable3);
            }
        } finally {
            c2914i0.f42131c = null;
        }
    }
}
