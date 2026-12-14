package com.deliveryhero.adtechsdk.data.repository;

import Qf.a;
import com.adjust.sdk.AdjustConfig;
import com.deliveryhero.adtechsdk.JsSandboxProvider;
import kotlin.Metadata;
import o2.r;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/JavaScriptSandboxProviderAdapter;", "LQf/a;", "Lcom/deliveryhero/adtechsdk/JsSandboxProvider;", "source", "<init>", "(Lcom/deliveryhero/adtechsdk/JsSandboxProvider;)V", "", "resolveSandbox", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo2/r;", "getSandbox", "()Lo2/r;", "Lcom/deliveryhero/adtechsdk/JsSandboxProvider;", AdjustConfig.ENVIRONMENT_SANDBOX, "Lo2/r;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JavaScriptSandboxProviderAdapter implements a {
    private volatile r sandbox;
    private final JsSandboxProvider source;

    public JavaScriptSandboxProviderAdapter(JsSandboxProvider jsSandboxProvider) {
        this.source = jsSandboxProvider;
    }

    @Override // Qf.a
    public r getSandbox() {
        return this.sandbox;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveSandbox(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter$resolveSandbox$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter$resolveSandbox$1 r0 = (com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter$resolveSandbox$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter$resolveSandbox$1 r0 = new com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter$resolveSandbox$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter r0 = (com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter) r0
            kotlin.ResultKt.a(r5)
            goto L48
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.ResultKt.a(r5)
            com.deliveryhero.adtechsdk.JsSandboxProvider r5 = r4.source
            if (r5 == 0) goto L4b
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getSandbox(r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            r0 = r4
        L48:
            o2.r r5 = (o2.r) r5
            goto L4d
        L4b:
            r5 = 0
            r0 = r4
        L4d:
            r0.sandbox = r5
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter.resolveSandbox(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
