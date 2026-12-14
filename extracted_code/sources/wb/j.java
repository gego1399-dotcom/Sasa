package wb;

import android.util.Log;
import dc.C2895N;
import dc.C2909g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import x2.RunnableC5180a;

/* loaded from: classes3.dex */
public final class j extends FutureTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56999a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f57000b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(C2895N c2895n, Runnable runnable, Object obj) {
        super(runnable, obj);
        this.f57000b = c2895n;
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        switch (this.f56999a) {
            case 1:
                RunnableC5180a runnableC5180a = (RunnableC5180a) this.f57000b;
                AtomicBoolean atomicBoolean = runnableC5180a.f57379d;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    runnableC5180a.a(obj);
                    return;
                } catch (InterruptedException e10) {
                    Log.w("AsyncTask", e10);
                    return;
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    runnableC5180a.a(null);
                    return;
                } catch (ExecutionException e11) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
                } catch (Throwable th2) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", th2);
                }
            default:
                super.done();
                return;
        }
    }

    @Override // java.util.concurrent.FutureTask
    public void setException(Throwable th2) {
        switch (this.f56999a) {
            case 0:
                C2909g c2909g = (C2909g) ((i) ((C2895N) this.f57000b).f41971b).f56998d;
                if (c2909g != null) {
                    c2909g.uncaughtException(Thread.currentThread(), th2);
                } else if (Log.isLoggable("GAv4", 6)) {
                    String valueOf = String.valueOf(th2);
                    StringBuilder sb2 = new StringBuilder(valueOf.length() + 37);
                    sb2.append("MeasurementExecutor: job failed with ");
                    sb2.append(valueOf);
                    Log.e("GAv4", sb2.toString());
                }
                super.setException(th2);
                break;
            default:
                super.setException(th2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(RunnableC5180a runnableC5180a, A6.a aVar) {
        super(aVar);
        this.f57000b = runnableC5180a;
    }
}
