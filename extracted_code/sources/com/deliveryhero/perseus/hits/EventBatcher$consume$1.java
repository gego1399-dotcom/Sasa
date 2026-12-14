package com.deliveryhero.perseus.hits;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.mp4parser.boxes.microsoft.XtraBox;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.EventBatcher", f = "EventBatcher.kt", l = {XtraBox.MP4_XTRA_BT_GUID, 73}, m = "consume", v = 1)
/* loaded from: classes.dex */
public final class EventBatcher$consume$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventBatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventBatcher$consume$1(EventBatcher eventBatcher, Continuation<? super EventBatcher$consume$1> continuation) {
        super(continuation);
        this.this$0 = eventBatcher;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.consume(this);
    }
}
