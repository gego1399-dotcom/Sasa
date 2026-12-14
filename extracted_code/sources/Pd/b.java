package Pd;

import B5.K;
import androidx.room.I;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import tc.C4881q;

/* loaded from: classes.dex */
public final class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f12441a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12442b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public C4881q f12443c = I.Y0(null);

    public b(ExecutorService executorService) {
        this.f12441a = executorService;
    }

    public final C4881q a(Runnable runnable) {
        C4881q h6;
        synchronized (this.f12442b) {
            h6 = this.f12443c.h(this.f12441a, new K(11, runnable));
            this.f12443c = h6;
        }
        return h6;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f12441a.execute(runnable);
    }
}
