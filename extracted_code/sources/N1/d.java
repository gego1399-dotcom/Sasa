package N1;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import nc.C4384g0;
import nc.C4390i0;
import nc.O0;

/* loaded from: classes3.dex */
public final class d implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10487a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10488b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f10487a = i10;
        this.f10488b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f10487a) {
            case 0:
                Handler handler = (Handler) this.f10488b;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                Handler handler2 = (Handler) this.f10488b;
                runnable.getClass();
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            case 2:
                ((Handler) this.f10488b).post(runnable);
                return;
            default:
                C4384g0 c4384g0 = ((C4390i0) ((O0) this.f10488b).f50144b).f52674h;
                C4390i0.m(c4384g0);
                c4384g0.K(runnable);
                return;
        }
    }
}
