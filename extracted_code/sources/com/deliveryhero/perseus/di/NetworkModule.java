package com.deliveryhero.perseus.di;

import Em.Y;
import com.deliveryhero.perseus.common.PerseusRetrofitBuilder;
import com.deliveryhero.perseus.data.remote.api.PerseusHitsApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0007H\u0080@¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\u0006R\"\u0010\f\u001a\u00020\u00078\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/deliveryhero/perseus/di/NetworkModule;", "", "<init>", "()V", "", "initialize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;", "retrofitBuilder$perseus_release", "retrofitBuilder", "Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;", "perseusHitsApi", "builder", "Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;", "getBuilder$perseus_release", "()Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;", "setBuilder$perseus_release", "(Lcom/deliveryhero/perseus/common/PerseusRetrofitBuilder;)V", "api", "Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;", "getApi$perseus_release", "()Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;", "setApi$perseus_release", "(Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;)V", "LEm/Y;", "retrofit", "LEm/Y;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NetworkModule {
    public static final NetworkModule INSTANCE = new NetworkModule();
    public static PerseusHitsApi api;
    public static PerseusRetrofitBuilder builder;
    private static Y retrofit;

    private NetworkModule() {
    }

    public final PerseusHitsApi getApi$perseus_release() {
        PerseusHitsApi perseusHitsApi = api;
        if (perseusHitsApi != null) {
            return perseusHitsApi;
        }
        Intrinsics.k("api");
        throw null;
    }

    public final PerseusRetrofitBuilder getBuilder$perseus_release() {
        PerseusRetrofitBuilder perseusRetrofitBuilder = builder;
        if (perseusRetrofitBuilder != null) {
            return perseusRetrofitBuilder;
        }
        Intrinsics.k("builder");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        if (r0 != r3) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initialize(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.NetworkModule.initialize(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object perseusHitsApi(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.data.remote.api.PerseusHitsApi> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.di.NetworkModule$perseusHitsApi$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.di.NetworkModule$perseusHitsApi$1 r0 = (com.deliveryhero.perseus.di.NetworkModule$perseusHitsApi$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.NetworkModule$perseusHitsApi$1 r0 = new com.deliveryhero.perseus.di.NetworkModule$perseusHitsApi$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            r0.label = r3
            java.lang.Object r5 = r4.initialize(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.deliveryhero.perseus.data.remote.api.PerseusHitsApi r5 = r4.getApi$perseus_release()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.NetworkModule.perseusHitsApi(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object retrofitBuilder$perseus_release(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.common.PerseusRetrofitBuilder> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.di.NetworkModule$retrofitBuilder$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.di.NetworkModule$retrofitBuilder$1 r0 = (com.deliveryhero.perseus.di.NetworkModule$retrofitBuilder$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.NetworkModule$retrofitBuilder$1 r0 = new com.deliveryhero.perseus.di.NetworkModule$retrofitBuilder$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            r0.label = r3
            java.lang.Object r5 = r4.initialize(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.deliveryhero.perseus.common.PerseusRetrofitBuilder r5 = r4.getBuilder$perseus_release()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.NetworkModule.retrofitBuilder$perseus_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setApi$perseus_release(PerseusHitsApi perseusHitsApi) {
        Intrinsics.d(perseusHitsApi, "<set-?>");
        api = perseusHitsApi;
    }

    public final void setBuilder$perseus_release(PerseusRetrofitBuilder perseusRetrofitBuilder) {
        Intrinsics.d(perseusRetrofitBuilder, "<set-?>");
        builder = perseusRetrofitBuilder;
    }
}
