package com.deliveryhero.perseus.hits;

import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.PerseusEvent;
import dl.G;
import dl.InterfaceC3065s;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$2", f = "EventBatcher.kt", l = {86}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class EventBatcher$deliverBatchStartingWith$2 extends i implements Function2 {
    final /* synthetic */ List<PerseusEvent> $batch;
    final /* synthetic */ Ref.ObjectRef<InterfaceC3065s> $flushed;
    int label;
    final /* synthetic */ EventBatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventBatcher$deliverBatchStartingWith$2(List<PerseusEvent> list, EventBatcher eventBatcher, Ref.ObjectRef<InterfaceC3065s> objectRef, Continuation<? super EventBatcher$deliverBatchStartingWith$2> continuation) {
        super(2, continuation);
        this.$batch = list;
        this.this$0 = eventBatcher;
        this.$flushed = objectRef;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventBatcher$deliverBatchStartingWith$2(this.$batch, this.this$0, this.$flushed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((EventBatcher$deliverBatchStartingWith$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0034 -> B:5:0x0037). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.a(r4)
            goto L37
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L17:
            kotlin.ResultKt.a(r4)
        L1a:
            java.util.List<com.deliveryhero.perseus.PerseusEvent> r4 = r3.$batch
            int r4 = r4.size()
            com.deliveryhero.perseus.hits.EventBatcher r1 = r3.this$0
            int r1 = com.deliveryhero.perseus.hits.EventBatcher.access$getFlushThreshold$p(r1)
            if (r4 >= r1) goto L62
            com.deliveryhero.perseus.hits.EventBatcher r4 = r3.this$0
            fl.m r4 = com.deliveryhero.perseus.hits.EventBatcher.access$getSubmissions$p(r4)
            r3.label = r2
            java.lang.Object r4 = r4.s(r3)
            if (r4 != r0) goto L37
            return r0
        L37:
            com.deliveryhero.perseus.hits.EventBatcher$Submission r4 = (com.deliveryhero.perseus.hits.EventBatcher.Submission) r4
            boolean r1 = r4 instanceof com.deliveryhero.perseus.hits.EventBatcher.Submission.Track
            if (r1 == 0) goto L4b
            java.util.List<com.deliveryhero.perseus.PerseusEvent> r1 = r3.$batch
            java.util.Collection r1 = (java.util.Collection) r1
            com.deliveryhero.perseus.hits.EventBatcher$Submission$Track r4 = (com.deliveryhero.perseus.hits.EventBatcher.Submission.Track) r4
            com.deliveryhero.perseus.PerseusEvent r4 = r4.getEvent()
            r1.add(r4)
            goto L1a
        L4b:
            boolean r0 = r4 instanceof com.deliveryhero.perseus.hits.EventBatcher.Submission.Flush
            if (r0 == 0) goto L5c
            kotlin.jvm.internal.Ref$ObjectRef<dl.s> r0 = r3.$flushed
            com.deliveryhero.perseus.hits.EventBatcher$Submission$Flush r4 = (com.deliveryhero.perseus.hits.EventBatcher.Submission.Flush) r4
            dl.s r4 = r4.getFlushed()
            r0.f50892a = r4
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L5c:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
