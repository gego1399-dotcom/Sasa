package com.deliveryhero.perseus.hits;

import com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase;
import dl.G;
import dl.InterfaceC3061p0;
import dl.J;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R*\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/deliveryhero/perseus/hits/InProcessTelemetryScheduler;", "", "Ldl/G;", "scope", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase$TelemetryExecutionResult;", "runTelemetry", "", "minimumRecurringDelaySeconds", "<init>", "(Ldl/G;Lkotlin/jvm/functions/Function1;J)V", "delaySeconds", "toMillis", "(J)J", "", "schedule", "(J)V", "cancel", "()V", "Ldl/G;", "Lkotlin/jvm/functions/Function1;", "J", "lock", "Ljava/lang/Object;", "Ldl/p0;", "job", "Ldl/p0;", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class InProcessTelemetryScheduler {
    private static final Companion Companion = new Companion(null);
    private static final long MILLIS_IN_SECOND = 1000;
    private static final long MINIMUM_RECURRING_DELAY_SECONDS = 60;
    private InterfaceC3061p0 job;
    private final Object lock;
    private final long minimumRecurringDelaySeconds;
    private final Function1<Continuation<? super RunTelemetryUseCase.TelemetryExecutionResult>, Object> runTelemetry;
    private final G scope;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/deliveryhero/perseus/hits/InProcessTelemetryScheduler$Companion;", "", "<init>", "()V", "MILLIS_IN_SECOND", "", "MINIMUM_RECURRING_DELAY_SECONDS", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InProcessTelemetryScheduler(G scope, Function1<? super Continuation<? super RunTelemetryUseCase.TelemetryExecutionResult>, ? extends Object> runTelemetry, long j10) {
        Intrinsics.d(scope, "scope");
        Intrinsics.d(runTelemetry, "runTelemetry");
        this.scope = scope;
        this.runTelemetry = runTelemetry;
        this.minimumRecurringDelaySeconds = j10;
        this.lock = new Object();
        if (j10 < 0) {
            throw new IllegalArgumentException("minimumRecurringDelaySeconds must be non-negative");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long toMillis(long delaySeconds) {
        if (delaySeconds > 9223372036854775L) {
            delaySeconds = 9223372036854775L;
        }
        return TimeUnit.SECONDS.toMillis(delaySeconds);
    }

    public final void cancel() {
        synchronized (this.lock) {
            try {
                InterfaceC3061p0 interfaceC3061p0 = this.job;
                if (interfaceC3061p0 != null) {
                    interfaceC3061p0.b(null);
                }
                this.job = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void schedule(long delaySeconds) {
        synchronized (this.lock) {
            try {
                InterfaceC3061p0 interfaceC3061p0 = this.job;
                if (interfaceC3061p0 != null) {
                    interfaceC3061p0.b(null);
                }
                this.job = J.x(this.scope, null, null, new InProcessTelemetryScheduler$schedule$1$1(delaySeconds, this, null), 3);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public /* synthetic */ InProcessTelemetryScheduler(G g8, Function1 function1, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g8, function1, (i10 & 4) != 0 ? MINIMUM_RECURRING_DELAY_SECONDS : j10);
    }
}
