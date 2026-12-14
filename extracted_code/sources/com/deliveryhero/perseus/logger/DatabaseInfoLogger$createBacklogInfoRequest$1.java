package com.deliveryhero.perseus.logger;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.mp4parser.boxes.microsoft.XtraBox;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.logger.DatabaseInfoLogger", f = "DatabaseInfoLogger.kt", l = {XtraBox.MP4_XTRA_BT_GUID, 74, 97, 98}, m = "createBacklogInfoRequest", v = 1)
/* loaded from: classes.dex */
public final class DatabaseInfoLogger$createBacklogInfoRequest$1 extends c {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DatabaseInfoLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseInfoLogger$createBacklogInfoRequest$1(DatabaseInfoLogger databaseInfoLogger, Continuation<? super DatabaseInfoLogger$createBacklogInfoRequest$1> continuation) {
        super(continuation);
        this.this$0 = databaseInfoLogger;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.createBacklogInfoRequest(null, null, this);
    }
}
