package com.deliveryhero.perseus.hits;

import Cj.e;
import Cj.i;
import com.google.android.material.button.MaterialButton;
import com.oppwa.mobile.connect.BuildConfig;
import dl.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.hits.InProcessTelemetryScheduler$schedule$1$1", f = "InProcessTelemetryScheduler.kt", l = {MaterialButton.ICON_GRAVITY_TEXT_TOP, BuildConfig.TARGET_SDK_VERSION}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class InProcessTelemetryScheduler$schedule$1$1 extends i implements Function2 {
    final /* synthetic */ long $delaySeconds;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InProcessTelemetryScheduler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InProcessTelemetryScheduler$schedule$1$1(long j10, InProcessTelemetryScheduler inProcessTelemetryScheduler, Continuation<? super InProcessTelemetryScheduler$schedule$1$1> continuation) {
        super(2, continuation);
        this.$delaySeconds = j10;
        this.this$0 = inProcessTelemetryScheduler;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InProcessTelemetryScheduler$schedule$1$1 inProcessTelemetryScheduler$schedule$1$1 = new InProcessTelemetryScheduler$schedule$1$1(this.$delaySeconds, this.this$0, continuation);
        inProcessTelemetryScheduler$schedule$1$1.L$0 = obj;
        return inProcessTelemetryScheduler$schedule$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((InProcessTelemetryScheduler$schedule$1$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        r7 = r9.this$0.toMillis(r5);
        r9.L$0 = r0;
        r9.J$0 = r5;
        r9.label = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (dl.J.l(r7, r9) != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        if (r10 == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002d, code lost:
    
        if (r5 < 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x006a, code lost:
    
        if (r5 < r7) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (dl.J.v(r0) == false) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:6:0x005c). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            dl.G r0 = (dl.G) r0
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L24
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L16
            kotlin.ResultKt.a(r10)
            goto L5c
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            long r5 = r9.J$0
            kotlin.ResultKt.a(r10)
            goto L49
        L24:
            kotlin.ResultKt.a(r10)
            long r5 = r9.$delaySeconds
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 >= 0) goto L30
        L2f:
            r5 = r7
        L30:
            boolean r10 = dl.J.v(r0)
            if (r10 == 0) goto L6d
            com.deliveryhero.perseus.hits.InProcessTelemetryScheduler r10 = r9.this$0
            long r7 = com.deliveryhero.perseus.hits.InProcessTelemetryScheduler.access$toMillis(r10, r5)
            r9.L$0 = r0
            r9.J$0 = r5
            r9.label = r4
            java.lang.Object r10 = dl.J.l(r7, r9)
            if (r10 != r1) goto L49
            goto L5b
        L49:
            com.deliveryhero.perseus.hits.InProcessTelemetryScheduler r10 = r9.this$0
            kotlin.jvm.functions.Function1 r10 = com.deliveryhero.perseus.hits.InProcessTelemetryScheduler.access$getRunTelemetry$p(r10)
            r9.L$0 = r0
            r9.J$0 = r5
            r9.label = r3
            java.lang.Object r10 = r10.invoke(r9)
            if (r10 != r1) goto L5c
        L5b:
            return r1
        L5c:
            com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase$TelemetryExecutionResult r10 = (com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase.TelemetryExecutionResult) r10
            long r5 = r10.getTelemetryDelay()
            com.deliveryhero.perseus.hits.InProcessTelemetryScheduler r10 = r9.this$0
            long r7 = com.deliveryhero.perseus.hits.InProcessTelemetryScheduler.access$getMinimumRecurringDelaySeconds$p(r10)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 >= 0) goto L30
            goto L2f
        L6d:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.InProcessTelemetryScheduler$schedule$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
