package com.deliveryhero.adtechsdk.infrastructure.networking;

import Bj.h;
import Cj.e;
import Cj.i;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient$fetch$2", f = "HttpClient.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class HttpClient$fetch$2 extends i implements Function2 {
    final /* synthetic */ HttpURLRequest $urlRequest;
    int label;
    final /* synthetic */ HttpClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClient$fetch$2(HttpClient httpClient, HttpURLRequest httpURLRequest, Continuation<? super HttpClient$fetch$2> continuation) {
        super(2, continuation);
        this.this$0 = httpClient;
        this.$urlRequest = httpURLRequest;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpClient$fetch$2(this.this$0, this.$urlRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super String> continuation) {
        return ((HttpClient$fetch$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String executeRequest;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        executeRequest = this.this$0.executeRequest(this.$urlRequest);
        return executeRequest;
    }
}
