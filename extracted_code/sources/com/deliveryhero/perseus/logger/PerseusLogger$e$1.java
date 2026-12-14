package com.deliveryhero.perseus.logger;

import Cj.e;
import Cj.i;
import dl.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.logger.PerseusLogger$e$1", f = "PerseusLogger.kt", l = {77}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusLogger$e$1 extends i implements Function2 {
    final /* synthetic */ String $message;
    final /* synthetic */ boolean $refreshMetadata;
    final /* synthetic */ String $stacktrace;
    final /* synthetic */ Throwable $throwable;
    Object L$0;
    int label;
    final /* synthetic */ PerseusLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusLogger$e$1(Throwable th2, String str, String str2, boolean z5, PerseusLogger perseusLogger, Continuation<? super PerseusLogger$e$1> continuation) {
        super(2, continuation);
        this.$throwable = th2;
        this.$message = str;
        this.$stacktrace = str2;
        this.$refreshMetadata = z5;
        this.this$0 = perseusLogger;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusLogger$e$1(this.$throwable, this.$message, this.$stacktrace, this.$refreshMetadata, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((PerseusLogger$e$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004a  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r4.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.a(r5)
            goto L41
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1b:
            kotlin.ResultKt.a(r5)
            java.lang.Throwable r5 = r4.$throwable
            if (r5 != 0) goto L2d
            java.lang.String r5 = r4.$message
            java.lang.String r1 = r4.$stacktrace
            java.lang.String r3 = "\n"
            java.lang.String r5 = j0.f.i(r5, r3, r1)
            goto L2f
        L2d:
            java.lang.String r5 = r4.$message
        L2f:
            boolean r1 = r4.$refreshMetadata
            if (r1 == 0) goto L42
            com.deliveryhero.perseus.logger.PerseusLogger r1 = r4.this$0
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r1 = com.deliveryhero.perseus.logger.PerseusLogger.access$refreshMetadata(r1, r4)
            if (r1 != r0) goto L40
            return r0
        L40:
            r0 = r5
        L41:
            r5 = r0
        L42:
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r4.this$0
            com.deliveryhero.perseus.logging.StandardLogger r0 = r0.getStandardLogger()
            if (r0 == 0) goto L4f
            java.lang.Throwable r1 = r4.$throwable
            r0.e(r5, r1)
        L4f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.logger.PerseusLogger$e$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
