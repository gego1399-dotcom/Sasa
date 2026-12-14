package com.deliveryhero.adtechsdk.data.data_source;

import Bj.h;
import Cj.e;
import Cj.i;
import V2.n;
import dl.G;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ldl/G;", "Lkotlin/Pair;", "LV2/n;", "LG2/e;", "<anonymous>", "(Ldl/G;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.data.data_source.DownloadDependenciesResolver$resolve$2", f = "VideoAssetDataSource.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class DownloadDependenciesResolver$resolve$2 extends i implements Function2 {
    int label;
    final /* synthetic */ DownloadDependenciesResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadDependenciesResolver$resolve$2(DownloadDependenciesResolver downloadDependenciesResolver, Continuation<? super DownloadDependenciesResolver$resolve$2> continuation) {
        super(2, continuation);
        this.this$0 = downloadDependenciesResolver;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadDependenciesResolver$resolve$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Pair<n, G2.e>> continuation) {
        return ((DownloadDependenciesResolver$resolve$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        Object resolveOrNull;
        Lazy lazy2;
        Object resolveOrNull2;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        DownloadDependenciesResolver downloadDependenciesResolver = this.this$0;
        lazy = downloadDependenciesResolver.downloadManager;
        resolveOrNull = downloadDependenciesResolver.resolveOrNull(lazy);
        n nVar = (n) resolveOrNull;
        DownloadDependenciesResolver downloadDependenciesResolver2 = this.this$0;
        lazy2 = downloadDependenciesResolver2.cacheDataSourceFactory;
        resolveOrNull2 = downloadDependenciesResolver2.resolveOrNull(lazy2);
        G2.e eVar = (G2.e) resolveOrNull2;
        if (nVar == null || eVar == null) {
            return null;
        }
        return new Pair(nVar, eVar);
    }
}
