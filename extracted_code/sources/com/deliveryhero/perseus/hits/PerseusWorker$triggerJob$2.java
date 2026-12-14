package com.deliveryhero.perseus.hits;

import Cj.e;
import Cj.i;
import O4.w;
import com.google.android.gms.location.LocationRequest;
import dl.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "LO4/w;", "<anonymous>", "(Ldl/G;)LO4/w;"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$2", f = "PerseusWorker.kt", l = {LocationRequest.PRIORITY_LOW_POWER, 50, 50, 55, 55, 56, 59}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusWorker$triggerJob$2 extends i implements Function2 {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PerseusWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusWorker$triggerJob$2(PerseusWorker perseusWorker, Continuation<? super PerseusWorker$triggerJob$2> continuation) {
        super(2, continuation);
        this.this$0 = perseusWorker;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusWorker$triggerJob$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super w> continuation) {
        return ((PerseusWorker$triggerJob$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #5 {all -> 0x007e, blocks: (B:35:0x0079, B:36:0x00ed, B:38:0x00f5, B:56:0x008e, B:57:0x00d5), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
