package com.deliveryhero.adtechsdk.data.repository;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter", f = "OpenMeasurementRepositoryImpl.kt", l = {126}, m = "resolveSandbox")
/* loaded from: classes3.dex */
public final class JavaScriptSandboxProviderAdapter$resolveSandbox$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JavaScriptSandboxProviderAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaScriptSandboxProviderAdapter$resolveSandbox$1(JavaScriptSandboxProviderAdapter javaScriptSandboxProviderAdapter, Continuation<? super JavaScriptSandboxProviderAdapter$resolveSandbox$1> continuation) {
        super(continuation);
        this.this$0 = javaScriptSandboxProviderAdapter;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.resolveSandbox(this);
    }
}
