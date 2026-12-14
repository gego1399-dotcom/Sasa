package Em;

import ac.HandlerC1144e;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: Em.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0296a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4428a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4429b;

    public /* synthetic */ ExecutorC0296a(int i10, Object obj) {
        this.f4428a = i10;
        this.f4429b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f4428a) {
            case 0:
                ((Handler) this.f4429b).post(runnable);
                break;
            case 1:
                ((Y4.b) this.f4429b).f18634c.post(runnable);
                break;
            case 2:
                ((Executor) this.f4429b).execute(new Jd.j(runnable, 2));
                break;
            default:
                ((HandlerC1144e) this.f4429b).post(runnable);
                break;
        }
    }

    public ExecutorC0296a(int i10) {
        this.f4428a = i10;
        switch (i10) {
            case 3:
                HandlerC1144e handlerC1144e = new HandlerC1144e(Looper.getMainLooper());
                Looper.getMainLooper();
                this.f4429b = handlerC1144e;
                break;
            default:
                this.f4429b = new Handler(Looper.getMainLooper());
                break;
        }
    }
}
