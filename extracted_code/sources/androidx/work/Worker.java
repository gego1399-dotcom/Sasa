package androidx.work;

import Ag.b;
import O4.O;
import O4.v;
import O4.x;
import Vb.c;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/Worker;", "LO4/x;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class Worker extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.d(context, "context");
        Intrinsics.d(workerParams, "workerParams");
    }

    public abstract v a();

    @Override // O4.x
    public final ListenableFuture getForegroundInfoAsync() {
        Executor backgroundExecutor = getBackgroundExecutor();
        Intrinsics.c(backgroundExecutor, "getBackgroundExecutor(...)");
        return c.B(new b(3, backgroundExecutor, new O(this, 1)));
    }

    @Override // O4.x
    public final ListenableFuture startWork() {
        Executor backgroundExecutor = getBackgroundExecutor();
        Intrinsics.c(backgroundExecutor, "getBackgroundExecutor(...)");
        return c.B(new b(3, backgroundExecutor, new O(this, 0)));
    }
}
