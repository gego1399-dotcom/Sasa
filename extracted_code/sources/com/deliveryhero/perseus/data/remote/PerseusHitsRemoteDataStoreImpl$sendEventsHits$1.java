package com.deliveryhero.perseus.data.remote;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.CameraPosition;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl", f = "PerseusHitsRemoteDataStoreImpl.kt", l = {60, CameraPosition.TILT_90}, m = "sendEventsHits", v = 1)
/* loaded from: classes.dex */
public final class PerseusHitsRemoteDataStoreImpl$sendEventsHits$1 extends c {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusHitsRemoteDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusHitsRemoteDataStoreImpl$sendEventsHits$1(PerseusHitsRemoteDataStoreImpl perseusHitsRemoteDataStoreImpl, Continuation<? super PerseusHitsRemoteDataStoreImpl$sendEventsHits$1> continuation) {
        super(continuation);
        this.this$0 = perseusHitsRemoteDataStoreImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.sendEventsHits(null, this);
    }
}
