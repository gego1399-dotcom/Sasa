package com.deliveryhero.adtechsdk.data.repository;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.repository.OpenMeasurementRepositoryImpl", f = "OpenMeasurementRepositoryImpl.kt", l = {42, 43, 50, 52}, m = "createSession")
/* loaded from: classes3.dex */
public final class OpenMeasurementRepositoryImpl$createSession$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OpenMeasurementRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenMeasurementRepositoryImpl$createSession$1(OpenMeasurementRepositoryImpl openMeasurementRepositoryImpl, Continuation<? super OpenMeasurementRepositoryImpl$createSession$1> continuation) {
        super(continuation);
        this.this$0 = openMeasurementRepositoryImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.createSession(null, null, false, this);
    }
}
