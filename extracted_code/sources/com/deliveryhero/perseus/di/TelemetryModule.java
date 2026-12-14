package com.deliveryhero.perseus.di;

import com.deliveryhero.adtechsdk.di.b;
import com.deliveryhero.perseus.hits.InProcessTelemetryScheduler;
import com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase;
import com.deliveryhero.perseus.logger.DatabaseInfoLogger;
import com.deliveryhero.perseus.logger.PerseusLogger;
import dl.J;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R4\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/deliveryhero/perseus/di/TelemetryModule;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/CompletionHandler;", "completionHandler", "Lkotlin/jvm/functions/Function1;", "getCompletionHandler", "()Lkotlin/jvm/functions/Function1;", "setCompletionHandler", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase;", "runTelemetryUseCase$delegate", "Lkotlin/Lazy;", "getRunTelemetryUseCase", "()Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase;", "runTelemetryUseCase", "Lcom/deliveryhero/perseus/hits/InProcessTelemetryScheduler;", "scheduler$delegate", "getScheduler", "()Lcom/deliveryhero/perseus/hits/InProcessTelemetryScheduler;", "scheduler", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TelemetryModule {
    public static final TelemetryModule INSTANCE = new TelemetryModule();
    private static Function1<? super Throwable, Unit> completionHandler = new b(18);

    /* renamed from: runTelemetryUseCase$delegate, reason: from kotlin metadata */
    private static final Lazy runTelemetryUseCase = LazyKt.lazy(new a(2));

    /* renamed from: scheduler$delegate, reason: from kotlin metadata */
    private static final Lazy scheduler = LazyKt.lazy(new a(3));

    private TelemetryModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit completionHandler$lambda$0(Throwable th2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunTelemetryUseCase runTelemetryUseCase_delegate$lambda$0() {
        return new RunTelemetryUseCase(new TelemetryModule$runTelemetryUseCase$2$1(null), new TelemetryModule$runTelemetryUseCase$2$2(null), new b(19), new a(4), new b(20), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runTelemetryUseCase_delegate$lambda$0$0(Integer num) {
        DatabaseInfoLogger.logBacklogInfo$default(PerseusAppComponent.INSTANCE.getDatabaseInfoLogger(), num, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runTelemetryUseCase_delegate$lambda$0$2(Throwable throwable) {
        Intrinsics.d(throwable, "throwable");
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Sending backlog queue status failed: ", throwable, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InProcessTelemetryScheduler scheduler_delegate$lambda$0() {
        return new InProcessTelemetryScheduler(J.b(CoreModule.INSTANCE.getScheduler().plus(J.d())), new TelemetryModule$scheduler$2$1(null), 0L, 4, null);
    }

    public final Function1<Throwable, Unit> getCompletionHandler() {
        return completionHandler;
    }

    public final RunTelemetryUseCase getRunTelemetryUseCase() {
        return (RunTelemetryUseCase) runTelemetryUseCase.getValue();
    }

    public final InProcessTelemetryScheduler getScheduler() {
        return (InProcessTelemetryScheduler) scheduler.getValue();
    }

    public final void setCompletionHandler(Function1<? super Throwable, Unit> function1) {
        Intrinsics.d(function1, "<set-?>");
        completionHandler = function1;
    }
}
