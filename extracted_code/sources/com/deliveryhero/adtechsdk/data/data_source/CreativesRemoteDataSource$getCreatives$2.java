package com.deliveryhero.adtechsdk.data.data_source;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.data.model.CreativesRequest;
import com.deliveryhero.adtechsdk.data.model.CreativesResponse;
import com.huawei.hms.adapter.internal.AvailableCode;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse;", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource$getCreatives$2", f = "CreativesRemoteDataSource.kt", l = {AvailableCode.HMS_IS_SPOOF}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class CreativesRemoteDataSource$getCreatives$2 extends i implements Function2 {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ CreativesRequest $creativesRequest;
    final /* synthetic */ String $perseusClientId;
    final /* synthetic */ String $perseusSessionId;
    int label;
    final /* synthetic */ CreativesRemoteDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativesRemoteDataSource$getCreatives$2(CreativesRemoteDataSource creativesRemoteDataSource, String str, CreativesRequest creativesRequest, String str2, String str3, Continuation<? super CreativesRemoteDataSource$getCreatives$2> continuation) {
        super(2, continuation);
        this.this$0 = creativesRemoteDataSource;
        this.$baseUrl = str;
        this.$creativesRequest = creativesRequest;
        this.$perseusClientId = str2;
        this.$perseusSessionId = str3;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativesRemoteDataSource$getCreatives$2(this.this$0, this.$baseUrl, this.$creativesRequest, this.$perseusClientId, this.$perseusSessionId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super CreativesResponse> continuation) {
        return ((CreativesRemoteDataSource$getCreatives$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object fetchCreatives;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        CreativesRemoteDataSource creativesRemoteDataSource = this.this$0;
        String str = this.$baseUrl;
        CreativesRequest creativesRequest = this.$creativesRequest;
        String str2 = this.$perseusClientId;
        String str3 = this.$perseusSessionId;
        this.label = 1;
        fetchCreatives = creativesRemoteDataSource.fetchCreatives(str, creativesRequest, str2, str3, this);
        return fetchCreatives == coroutine_suspended ? coroutine_suspended : fetchCreatives;
    }
}
