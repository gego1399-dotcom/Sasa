package com.deliveryhero.perseus;

import Cj.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "batch", "", "Lcom/deliveryhero/perseus/PerseusEvent;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp$eventBatcher$2$2", f = "PerseusApp.kt", l = {63, 63}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusApp$eventBatcher$2$2 extends i implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public PerseusApp$eventBatcher$2$2(Continuation<? super PerseusApp$eventBatcher$2$2> continuation) {
        super(2, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PerseusApp$eventBatcher$2$2 perseusApp$eventBatcher$2$2 = new PerseusApp$eventBatcher$2$2(continuation);
        perseusApp$eventBatcher$2$2.L$0 = obj;
        return perseusApp$eventBatcher$2$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (((com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase) r6).runBatch(r0, r5) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r6 == r1) goto L15;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L22
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L16
            kotlin.ResultKt.a(r6)
            goto L40
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1e:
            kotlin.ResultKt.a(r6)
            goto L32
        L22:
            kotlin.ResultKt.a(r6)
            com.deliveryhero.perseus.di.PerseusAppComponent r6 = com.deliveryhero.perseus.di.PerseusAppComponent.INSTANCE
            r5.L$0 = r0
            r5.label = r4
            java.lang.Object r6 = r6.getPerseusSaveHitUseCase(r5)
            if (r6 != r1) goto L32
            goto L3f
        L32:
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r6 = (com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase) r6
            r2 = 0
            r5.L$0 = r2
            r5.label = r3
            java.lang.Object r6 = r6.runBatch(r0, r5)
            if (r6 != r1) goto L40
        L3f:
            return r1
        L40:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.PerseusApp$eventBatcher$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<PerseusEvent> list, Continuation<? super Unit> continuation) {
        return ((PerseusApp$eventBatcher$2$2) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
