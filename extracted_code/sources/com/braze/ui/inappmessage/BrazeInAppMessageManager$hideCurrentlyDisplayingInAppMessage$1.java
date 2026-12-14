package com.braze.ui.inappmessage;

import Bj.h;
import Cj.e;
import Cj.i;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 0, 0})
@e(c = "com.braze.ui.inappmessage.BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1", f = "BrazeInAppMessageManager.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1 extends i implements Function2 {
    final /* synthetic */ IInAppMessageViewWrapper $inAppMessageWrapperView;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1(IInAppMessageViewWrapper iInAppMessageViewWrapper, Continuation<? super BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1> continuation) {
        super(2, continuation);
        this.$inAppMessageWrapperView = iInAppMessageViewWrapper;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1(this.$inAppMessageWrapperView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        this.$inAppMessageWrapperView.close();
        return Unit.INSTANCE;
    }
}
