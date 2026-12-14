package h3;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import md.G;

/* renamed from: h3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC3544a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46131a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f46132b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46133c;

    public /* synthetic */ ExecutorC3544a(Executor executor, Object obj, int i10) {
        this.f46131a = i10;
        this.f46132b = executor;
        this.f46133c = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f46131a) {
            case 0:
                this.f46132b.execute(runnable);
                break;
            default:
                try {
                    this.f46132b.execute(runnable);
                    break;
                } catch (RejectedExecutionException e10) {
                    ((G) this.f46133c).m(e10);
                    return;
                }
        }
    }
}
