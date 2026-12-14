package com.deliveryhero.perseus;

import Cj.i;
import dl.G;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@Cj.e(c = "com.deliveryhero.perseus.RemoteFunctionKt$onRemoteFunction$1", f = "RemoteFunction.kt", l = {70, 49, 58}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class RemoteFunctionKt$onRemoteFunction$1 extends i implements Function2 {
    final /* synthetic */ Map<String, String> $normalizedMap;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteFunctionKt$onRemoteFunction$1(Map<String, String> map, Continuation<? super RemoteFunctionKt$onRemoteFunction$1> continuation) {
        super(2, continuation);
        this.$normalizedMap = map;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteFunctionKt$onRemoteFunction$1(this.$normalizedMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((RemoteFunctionKt$onRemoteFunction$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x009e, code lost:
    
        if (dl.J.C(r3, r4, r13) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, nl.a] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 0
            if (r1 == 0) goto L40
            if (r1 == r4) goto L34
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            java.lang.Object r0 = r13.L$1
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r0 = (com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase) r0
            java.lang.Object r0 = r13.L$0
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r0 = (com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase) r0
            kotlin.ResultKt.a(r14)
            goto La1
        L20:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L28:
            java.lang.Object r1 = r13.L$0
            nl.a r1 = (nl.InterfaceC4450a) r1
            kotlin.ResultKt.a(r14)     // Catch: java.lang.Throwable -> L30
            goto L6f
        L30:
            r0 = move-exception
            r14 = r0
            goto La4
        L34:
            int r1 = r13.I$0
            java.lang.Object r4 = r13.L$0
            nl.a r4 = (nl.InterfaceC4450a) r4
            kotlin.ResultKt.a(r14)
            r14 = r1
            r1 = r4
            goto L58
        L40:
            kotlin.ResultKt.a(r14)
            com.deliveryhero.perseus.RemoteFunction r14 = com.deliveryhero.perseus.RemoteFunction.INSTANCE
            nl.a r14 = r14.getMutex()
            r13.L$0 = r14
            r13.I$0 = r5
            r13.label = r4
            java.lang.Object r1 = r14.a(r13)
            if (r1 != r0) goto L56
            goto La0
        L56:
            r1 = r14
            r14 = r5
        L58:
            com.deliveryhero.perseus.di.PerseusAppComponent r4 = com.deliveryhero.perseus.di.PerseusAppComponent.INSTANCE     // Catch: java.lang.Throwable -> L30
            boolean r7 = r4.isInitialized()     // Catch: java.lang.Throwable -> L30
            if (r7 == 0) goto L72
            r13.L$0 = r1     // Catch: java.lang.Throwable -> L30
            r13.I$0 = r14     // Catch: java.lang.Throwable -> L30
            r13.I$1 = r5     // Catch: java.lang.Throwable -> L30
            r13.label = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r14 = r4.getPerseusSaveHitUseCase(r13)     // Catch: java.lang.Throwable -> L30
            if (r14 != r0) goto L6f
            goto La0
        L6f:
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r14 = (com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase) r14     // Catch: java.lang.Throwable -> L30
            goto L82
        L72:
            com.deliveryhero.perseus.di.LoggerModule r14 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE     // Catch: java.lang.Throwable -> L30
            com.deliveryhero.perseus.logger.PerseusLogger r7 = r14.getPerseusLogger()     // Catch: java.lang.Throwable -> L30
            java.lang.String r8 = "Application context is missing, PerseusApp should be initialized!"
            r11 = 6
            r12 = 0
            r9 = 0
            r10 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.e$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L30
            r14 = r6
        L82:
            r1.c(r6)
            if (r14 == 0) goto La1
            java.util.Map<java.lang.String, java.lang.String> r1 = r13.$normalizedMap
            kl.e r3 = dl.W.f42970a
            kl.d r3 = kl.ExecutorC4060d.f50774b
            com.deliveryhero.perseus.RemoteFunctionKt$onRemoteFunction$1$1$1 r4 = new com.deliveryhero.perseus.RemoteFunctionKt$onRemoteFunction$1$1$1
            r4.<init>(r14, r1, r6)
            r13.L$0 = r6
            r13.L$1 = r6
            r13.I$0 = r5
            r13.label = r2
            java.lang.Object r14 = dl.J.C(r3, r4, r13)
            if (r14 != r0) goto La1
        La0:
            return r0
        La1:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        La4:
            r1.c(r6)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.RemoteFunctionKt$onRemoteFunction$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
