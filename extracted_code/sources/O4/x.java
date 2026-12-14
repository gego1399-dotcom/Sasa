package O4;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class x {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public x(Context context, WorkerParameters workerParameters) {
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f22587f;
    }

    public abstract ListenableFuture getForegroundInfoAsync();

    public final UUID getId() {
        return this.mWorkerParams.f22582a;
    }

    public final C0641h getInputData() {
        return this.mWorkerParams.f22583b;
    }

    public final Network getNetwork() {
        return (Network) this.mWorkerParams.f22585d.f1975d;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f22586e;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f22584c;
    }

    public Y4.a getTaskExecutor() {
        return this.mWorkerParams.f22589h;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.f22585d.f1973b;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.f22585d.f1974c;
    }

    public P getWorkerFactory() {
        return this.mWorkerParams.f22590i;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final ListenableFuture setForegroundAsync(C0647n c0647n) {
        X4.p pVar = this.mWorkerParams.f22592k;
        Context applicationContext = getApplicationContext();
        UUID id2 = getId();
        X4.k kVar = pVar.f18293a.f18632a;
        B.L l10 = new B.L(pVar, id2, c0647n, applicationContext, 3);
        Intrinsics.d(kVar, "<this>");
        return Vb.c.B(new C0650q(kVar, "setForegroundAsync", l10, 0));
    }

    public ListenableFuture setProgressAsync(C0641h c0641h) {
        X4.q qVar = this.mWorkerParams.f22591j;
        getApplicationContext();
        UUID id2 = getId();
        X4.k kVar = qVar.f18298b.f18632a;
        B5.A a2 = new B5.A(qVar, id2, c0641h, 9);
        Intrinsics.d(kVar, "<this>");
        return Vb.c.B(new C0650q(kVar, "updateProgress", a2, 0));
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    public final void stop(int i10) {
        if (this.mStopReason.compareAndSet(-256, i10)) {
            onStopped();
        }
    }
}
