package com.deliveryhero.perseus.hits.usecase;

import Kj.n;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.di.a;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB©\u0001\u0012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012(\u0010\t\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\n0\u0002\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\n0\u0002j\u0002`\u000e0\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u0002\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R6\u0010\t\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\n0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R,\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\n0\u0002j\u0002`\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase;", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "getConfig", "Lkotlin/Function3;", "Ljava/util/Calendar;", "", "deleteStaleEvents", "", "logBacklogInfo", "Lkotlin/Function0;", "", "Lkotlinx/coroutines/CompletionHandler;", "completionHandlerProvider", "logError", "clock", "<init>", "(Lkotlin/jvm/functions/Function1;LKj/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase$TelemetryExecutionResult;", "run", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "LKj/n;", "Lkotlin/jvm/functions/Function0;", "Companion", "TelemetryExecutionResult", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class RunTelemetryUseCase {
    public static final long DEFAULT_TELEMETRY_DELAY = 300;
    private final Function0<Calendar> clock;
    private final Function0<Function1<Throwable, Unit>> completionHandlerProvider;
    private final n deleteStaleEvents;
    private final Function1<Continuation<? super PerseusParamsConfig>, Object> getConfig;
    private final Function1<Integer, Unit> logBacklogInfo;
    private final Function1<Throwable, Unit> logError;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase$TelemetryExecutionResult;", "", "telemetryDelay", "", "isSuccess", "", "<init>", "(JZ)V", "getTelemetryDelay", "()J", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TelemetryExecutionResult {
        private final boolean isSuccess;
        private final long telemetryDelay;

        public TelemetryExecutionResult(long j10, boolean z5) {
            this.telemetryDelay = j10;
            this.isSuccess = z5;
        }

        public static /* synthetic */ TelemetryExecutionResult copy$default(TelemetryExecutionResult telemetryExecutionResult, long j10, boolean z5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = telemetryExecutionResult.telemetryDelay;
            }
            if ((i10 & 2) != 0) {
                z5 = telemetryExecutionResult.isSuccess;
            }
            return telemetryExecutionResult.copy(j10, z5);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTelemetryDelay() {
            return this.telemetryDelay;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsSuccess() {
            return this.isSuccess;
        }

        public final TelemetryExecutionResult copy(long telemetryDelay, boolean isSuccess) {
            return new TelemetryExecutionResult(telemetryDelay, isSuccess);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TelemetryExecutionResult)) {
                return false;
            }
            TelemetryExecutionResult telemetryExecutionResult = (TelemetryExecutionResult) other;
            return this.telemetryDelay == telemetryExecutionResult.telemetryDelay && this.isSuccess == telemetryExecutionResult.isSuccess;
        }

        public final long getTelemetryDelay() {
            return this.telemetryDelay;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSuccess) + (Long.hashCode(this.telemetryDelay) * 31);
        }

        public final boolean isSuccess() {
            return this.isSuccess;
        }

        public String toString() {
            return "TelemetryExecutionResult(telemetryDelay=" + this.telemetryDelay + ", isSuccess=" + this.isSuccess + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunTelemetryUseCase(Function1<? super Continuation<? super PerseusParamsConfig>, ? extends Object> getConfig, n deleteStaleEvents, Function1<? super Integer, Unit> logBacklogInfo, Function0<? extends Function1<? super Throwable, Unit>> completionHandlerProvider, Function1<? super Throwable, Unit> logError, Function0<? extends Calendar> clock) {
        Intrinsics.d(getConfig, "getConfig");
        Intrinsics.d(deleteStaleEvents, "deleteStaleEvents");
        Intrinsics.d(logBacklogInfo, "logBacklogInfo");
        Intrinsics.d(completionHandlerProvider, "completionHandlerProvider");
        Intrinsics.d(logError, "logError");
        Intrinsics.d(clock, "clock");
        this.getConfig = getConfig;
        this.deleteStaleEvents = deleteStaleEvents;
        this.logBacklogInfo = logBacklogInfo;
        this.completionHandlerProvider = completionHandlerProvider;
        this.logError = logError;
        this.clock = clock;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase.TelemetryExecutionResult> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$run$1
            if (r0 == 0) goto L13
            r0 = r12
            com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$run$1 r0 = (com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$run$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$run$1 r0 = new com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$run$1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            long r1 = r0.J$0
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.PerseusParamsConfig r0 = (com.deliveryhero.perseus.PerseusParamsConfig) r0
            kotlin.ResultKt.a(r12)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            goto L81
        L33:
            r12 = move-exception
            goto La2
        L35:
            r12 = move-exception
            goto Lb9
        L38:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L40:
            long r6 = r0.J$0
            kotlin.ResultKt.a(r12)     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            goto L5b
        L46:
            r12 = move-exception
            r1 = r6
            goto La2
        L49:
            kotlin.ResultKt.a(r12)
            r6 = 300(0x12c, double:1.48E-321)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.PerseusParamsConfig>, java.lang.Object> r12 = r11.getConfig     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            r0.J$0 = r6     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            r0.label = r5     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            java.lang.Object r12 = r12.invoke(r0)     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            if (r12 != r1) goto L5b
            goto L7f
        L5b:
            com.deliveryhero.perseus.PerseusParamsConfig r12 = (com.deliveryhero.perseus.PerseusParamsConfig) r12     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            long r6 = r12.getTelemetryDelay()     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            Kj.n r2 = r11.deleteStaleEvents     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            kotlin.jvm.functions.Function0<java.util.Calendar> r8 = r11.clock     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            java.lang.Object r8 = r8.invoke()     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            long r9 = r12.getRetentionTime()     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            int r12 = (int) r9     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            java.lang.Integer r9 = new java.lang.Integer     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            r9.<init>(r12)     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            r0.L$0 = r3     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            r0.J$0 = r6     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            java.lang.Object r12 = r2.invoke(r8, r9, r0)     // Catch: java.util.concurrent.CancellationException -> L35 java.lang.Throwable -> L46
            if (r12 != r1) goto L80
        L7f:
            return r1
        L80:
            r1 = r6
        L81:
            java.lang.Number r12 = (java.lang.Number) r12     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            int r12 = r12.intValue()     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r0 = r11.logBacklogInfo     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.Integer r4 = new java.lang.Integer     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            r4.<init>(r12)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            r0.invoke(r4)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            kotlin.jvm.functions.Function0<kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r12 = r11.completionHandlerProvider     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            java.lang.Object r12 = r12.invoke()     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            r12.invoke(r3)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$TelemetryExecutionResult r12 = new com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$TelemetryExecutionResult     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            r12.<init>(r1, r5)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            return r12
        La2:
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r0 = r11.logError
            r0.invoke(r12)
            kotlin.jvm.functions.Function0<kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r0 = r11.completionHandlerProvider
            java.lang.Object r0 = r0.invoke()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r12)
            com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$TelemetryExecutionResult r12 = new com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$TelemetryExecutionResult
            r0 = 0
            r12.<init>(r1, r0)
            return r12
        Lb9:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase.run(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ RunTelemetryUseCase(Function1 function1, n nVar, Function1 function12, Function0 function0, Function1 function13, Function0 function02, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, nVar, function12, function0, function13, (i10 & 32) != 0 ? new a(5) : function02);
    }
}
