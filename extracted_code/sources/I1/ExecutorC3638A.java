package i1;

import android.os.Handler;
import android.view.Choreographer;
import java.util.concurrent.Executor;

/* renamed from: i1.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class ExecutorC3638A implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46571b;

    public /* synthetic */ ExecutorC3638A(int i10, Object obj) {
        this.f46570a = i10;
        this.f46571b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        switch (this.f46570a) {
            case 0:
                ((Choreographer) this.f46571b).postFrameCallback(new Choreographer.FrameCallback() { // from class: i1.B
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j10) {
                        runnable.run();
                    }
                });
                break;
            default:
                ((Handler) this.f46571b).post(runnable);
                break;
        }
    }
}
