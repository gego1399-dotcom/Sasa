package com.deliveryhero.adtechsdk.data.extension;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt", f = "ResultExtensions.kt", l = {12}, m = "awaitResult")
/* loaded from: classes3.dex */
public final class ResultExtensionsKt$awaitResult$1<T> extends c {
    int label;
    /* synthetic */ Object result;

    public ResultExtensionsKt$awaitResult$1(Continuation<? super ResultExtensionsKt$awaitResult$1> continuation) {
        super(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return ResultExtensionsKt.awaitResult(null, this);
    }
}
