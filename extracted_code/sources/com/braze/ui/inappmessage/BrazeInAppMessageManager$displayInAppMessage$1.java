package com.braze.ui.inappmessage;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@e(c = "com.braze.ui.inappmessage.BrazeInAppMessageManager", f = "BrazeInAppMessageManager.kt", l = {590}, m = "displayInAppMessage$suspendImpl")
/* loaded from: classes3.dex */
public final class BrazeInAppMessageManager$displayInAppMessage$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BrazeInAppMessageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrazeInAppMessageManager$displayInAppMessage$1(BrazeInAppMessageManager brazeInAppMessageManager, Continuation<? super BrazeInAppMessageManager$displayInAppMessage$1> continuation) {
        super(continuation);
        this.this$0 = brazeInAppMessageManager;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return BrazeInAppMessageManager.displayInAppMessage$suspendImpl(this.this$0, null, false, this);
    }
}
