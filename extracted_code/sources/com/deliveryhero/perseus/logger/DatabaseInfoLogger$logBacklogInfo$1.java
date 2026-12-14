package com.deliveryhero.perseus.logger;

import Cj.e;
import Cj.i;
import dl.G;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.logger.DatabaseInfoLogger$logBacklogInfo$1", f = "DatabaseInfoLogger.kt", l = {54, 55, 60}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class DatabaseInfoLogger$logBacklogInfo$1 extends i implements Function2 {
    final /* synthetic */ Calendar $clock;
    final /* synthetic */ Integer $numberOfDeletedStaleEvents;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DatabaseInfoLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseInfoLogger$logBacklogInfo$1(DatabaseInfoLogger databaseInfoLogger, Calendar calendar, Integer num, Continuation<? super DatabaseInfoLogger$logBacklogInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = databaseInfoLogger;
        this.$clock = calendar;
        this.$numberOfDeletedStaleEvents = num;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DatabaseInfoLogger$logBacklogInfo$1(this.this$0, this.$clock, this.$numberOfDeletedStaleEvents, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((DatabaseInfoLogger$logBacklogInfo$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r1.logBacklogInfo(r7, r6) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:8:0x0019, B:15:0x002e, B:16:0x005c, B:18:0x0064, B:19:0x0069, B:21:0x0071, B:24:0x0032, B:25:0x0048, B:29:0x0039), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:8:0x0019, B:15:0x002e, B:16:0x005c, B:18:0x0064, B:19:0x0069, B:21:0x0071, B:24:0x0032, B:25:0x0048, B:29:0x0039), top: B:2:0x0009 }] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L36
            if (r1 == r4) goto L32
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L22
            java.lang.Object r0 = r6.L$1
            com.deliveryhero.perseus.logging.types.BackLogInfoRequest r0 = (com.deliveryhero.perseus.logging.types.BackLogInfoRequest) r0
            java.lang.Object r0 = r6.L$0
            com.deliveryhero.perseus.PerseusParamsConfig r0 = (com.deliveryhero.perseus.PerseusParamsConfig) r0
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L1e
            goto L8d
        L1e:
            r0 = move-exception
            r7 = r0
            r2 = r7
            goto L7f
        L22:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L2a:
            java.lang.Object r1 = r6.L$0
            com.deliveryhero.perseus.PerseusParamsConfig r1 = (com.deliveryhero.perseus.PerseusParamsConfig) r1
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L1e
            goto L5c
        L32:
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L1e
            goto L48
        L36:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.di.CoreModule r7 = com.deliveryhero.perseus.di.CoreModule.INSTANCE     // Catch: java.lang.Throwable -> L1e
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r7 = r7.getPerseusConfigProvider()     // Catch: java.lang.Throwable -> L1e
            r6.label = r4     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r7 = r7.getConfig(r6)     // Catch: java.lang.Throwable -> L1e
            if (r7 != r0) goto L48
            goto L7e
        L48:
            r1 = r7
            com.deliveryhero.perseus.PerseusParamsConfig r1 = (com.deliveryhero.perseus.PerseusParamsConfig) r1     // Catch: java.lang.Throwable -> L1e
            com.deliveryhero.perseus.logger.DatabaseInfoLogger r7 = r6.this$0     // Catch: java.lang.Throwable -> L1e
            java.util.Calendar r4 = r6.$clock     // Catch: java.lang.Throwable -> L1e
            java.lang.Integer r5 = r6.$numberOfDeletedStaleEvents     // Catch: java.lang.Throwable -> L1e
            r6.L$0 = r1     // Catch: java.lang.Throwable -> L1e
            r6.label = r3     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r7 = r7.createBacklogInfoRequest(r4, r5, r6)     // Catch: java.lang.Throwable -> L1e
            if (r7 != r0) goto L5c
            goto L7e
        L5c:
            com.deliveryhero.perseus.logging.types.BackLogInfoRequest r7 = (com.deliveryhero.perseus.logging.types.BackLogInfoRequest) r7     // Catch: java.lang.Throwable -> L1e
            boolean r1 = r1.getDebuggable()     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L69
            com.deliveryhero.perseus.logger.DatabaseInfoLogger r1 = r6.this$0     // Catch: java.lang.Throwable -> L1e
            com.deliveryhero.perseus.logger.DatabaseInfoLogger.access$logLocal(r1, r7)     // Catch: java.lang.Throwable -> L1e
        L69:
            com.deliveryhero.perseus.logger.DatabaseInfoLogger r1 = r6.this$0     // Catch: java.lang.Throwable -> L1e
            com.deliveryhero.perseus.logging.DatabaseInformationLogger r1 = r1.getDatabaseLogger()     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L8d
            r3 = 0
            r6.L$0 = r3     // Catch: java.lang.Throwable -> L1e
            r6.L$1 = r3     // Catch: java.lang.Throwable -> L1e
            r6.label = r2     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r7 = r1.logBacklogInfo(r7, r6)     // Catch: java.lang.Throwable -> L1e
            if (r7 != r0) goto L8d
        L7e:
            return r0
        L7f:
            com.deliveryhero.perseus.di.LoggerModule r7 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r7.getPerseusLogger()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "Error logging backlog info: "
            r3 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.e$default(r0, r1, r2, r3, r4, r5)
        L8d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.logger.DatabaseInfoLogger$logBacklogInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
