package l;

import i3.RunnableC3658B;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: l.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ExecutorC4108o implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final Object f51114a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f51115b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final Af.a f51116c;

    /* renamed from: d, reason: collision with root package name */
    public Runnable f51117d;

    public ExecutorC4108o(Af.a aVar) {
        this.f51116c = aVar;
    }

    public final void a() {
        synchronized (this.f51114a) {
            try {
                Runnable runnable = (Runnable) this.f51115b.poll();
                this.f51117d = runnable;
                if (runnable != null) {
                    this.f51116c.execute(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f51114a) {
            try {
                this.f51115b.add(new RunnableC3658B(17, this, runnable));
                if (this.f51117d == null) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
