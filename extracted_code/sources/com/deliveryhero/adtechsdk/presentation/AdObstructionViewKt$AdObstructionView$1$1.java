package com.deliveryhero.adtechsdk.presentation;

import Bj.h;
import Cj.i;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 1, 0})
@Cj.e(c = "com.deliveryhero.adtechsdk.presentation.AdObstructionViewKt$AdObstructionView$1$1", f = "AdObstructionView.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdObstructionViewKt$AdObstructionView$1$1 extends i implements Function2 {
    final /* synthetic */ boolean $showDebugView;
    final /* synthetic */ AdObstructionState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdObstructionViewKt$AdObstructionView$1$1(AdObstructionState adObstructionState, boolean z5, Continuation<? super AdObstructionViewKt$AdObstructionView$1$1> continuation) {
        super(2, continuation);
        this.$state = adObstructionState;
        this.$showDebugView = z5;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdObstructionViewKt$AdObstructionView$1$1(this.$state, this.$showDebugView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((AdObstructionViewKt$AdObstructionView$1$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        AdObstructionRepresentativeView representativeView = this.$state.getRepresentativeView();
        if (representativeView != null) {
            representativeView.setShowDebugView(this.$showDebugView);
        }
        return Unit.INSTANCE;
    }
}
