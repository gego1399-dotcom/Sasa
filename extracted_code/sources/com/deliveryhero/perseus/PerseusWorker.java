package com.deliveryhero.perseus;

import O4.w;
import U.l;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@kotlin.c
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/perseus/PerseusWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LO4/w;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/hits/PerseusWorker;", "worker$delegate", "Lkotlin/Lazy;", "getWorker", "()Lcom/deliveryhero/perseus/hits/PerseusWorker;", "worker", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PerseusWorker extends CoroutineWorker {

    /* renamed from: worker$delegate, reason: from kotlin metadata */
    private final Lazy worker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.d(appContext, "appContext");
        Intrinsics.d(workerParams, "workerParams");
        this.worker = LazyKt.lazy(new l(21, appContext, workerParams));
    }

    private final com.deliveryhero.perseus.hits.PerseusWorker getWorker() {
        return (com.deliveryhero.perseus.hits.PerseusWorker) this.worker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.deliveryhero.perseus.hits.PerseusWorker worker_delegate$lambda$0(Context context, WorkerParameters workerParameters) {
        return new com.deliveryhero.perseus.hits.PerseusWorker(context, workerParameters);
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super w> continuation) {
        return getWorker().doWork(continuation);
    }
}
