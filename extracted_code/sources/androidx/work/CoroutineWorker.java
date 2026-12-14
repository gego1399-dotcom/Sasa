package androidx.work;

import Aj.k;
import B.C0133e0;
import Bj.h;
import O4.C0639f;
import O4.C0641h;
import O4.C0647n;
import O4.x;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import dl.AbstractC3026C;
import dl.J;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4635g;
import za.f;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR \u0010\u001c\u001a\u00020\u001b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010\u0019\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Landroidx/work/CoroutineWorker;", "LO4/x;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/ListenableFuture;", "LO4/w;", "startWork", "()Lcom/google/common/util/concurrent/ListenableFuture;", "LO4/n;", "getForegroundInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LO4/h;", "data", "", "setProgress", "(LO4/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(LO4/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Landroidx/work/WorkerParameters;", "Ldl/C;", "coroutineContext", "Ldl/C;", "getCoroutineContext", "()Ldl/C;", "getCoroutineContext$annotations", "O4/f", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends x {
    private final AbstractC3026C coroutineContext;
    private final WorkerParameters params;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.d(appContext, "appContext");
        Intrinsics.d(params, "params");
        this.params = params;
        this.coroutineContext = C0639f.f11125b;
    }

    @c
    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, Continuation<? super C0647n> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(Continuation continuation);

    public AbstractC3026C getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(Continuation<? super C0647n> continuation) {
        return getForegroundInfo$suspendImpl(this, continuation);
    }

    @Override // O4.x
    public final ListenableFuture getForegroundInfoAsync() {
        return f.l0(getCoroutineContext().plus(J.c()), new C0133e0(this, null, 7));
    }

    @Override // O4.x
    public final void onStopped() {
    }

    public final Object setForeground(C0647n c0647n, Continuation<? super Unit> continuation) {
        ListenableFuture foregroundAsync = setForegroundAsync(c0647n);
        Intrinsics.c(foregroundAsync, "setForegroundAsync(...)");
        Object b7 = AbstractC4635g.b(foregroundAsync, continuation);
        return b7 == h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    public final Object setProgress(C0641h c0641h, Continuation<? super Unit> continuation) {
        ListenableFuture progressAsync = setProgressAsync(c0641h);
        Intrinsics.c(progressAsync, "setProgressAsync(...)");
        Object b7 = AbstractC4635g.b(progressAsync, continuation);
        return b7 == h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    @Override // O4.x
    public final ListenableFuture startWork() {
        k coroutineContext = !Intrinsics.areEqual(getCoroutineContext(), C0639f.f11125b) ? getCoroutineContext() : this.params.f22588g;
        Intrinsics.checkNotNull(coroutineContext);
        return f.l0(coroutineContext.plus(J.c()), new Mg.k(this, null, 1));
    }
}
