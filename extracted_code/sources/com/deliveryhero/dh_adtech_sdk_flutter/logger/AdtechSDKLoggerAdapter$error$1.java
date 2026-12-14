package com.deliveryhero.dh_adtech_sdk_flutter.logger;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKLoggerApi;
import dl.G;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.k;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.dh_adtech_sdk_flutter.logger.AdtechSDKLoggerAdapter$error$1", f = "AdTechSDKLoggerAdapter.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdtechSDKLoggerAdapter$error$1 extends i implements Function2 {
    final /* synthetic */ Throwable $error;
    final /* synthetic */ Map<String, String> $extras;
    final /* synthetic */ String $message;
    int label;
    final /* synthetic */ AdtechSDKLoggerAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdtechSDKLoggerAdapter$error$1(AdtechSDKLoggerAdapter adtechSDKLoggerAdapter, String str, Throwable th2, Map<String, String> map, Continuation<? super AdtechSDKLoggerAdapter$error$1> continuation) {
        super(2, continuation);
        this.this$0 = adtechSDKLoggerAdapter;
        this.$message = str;
        this.$error = th2;
        this.$extras = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Result result) {
        return Unit.INSTANCE;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdtechSDKLoggerAdapter$error$1(this.this$0, this.$message, this.$error, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((AdtechSDKLoggerAdapter$error$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        AdtechSDKLoggerApi adtechSDKLoggerApi;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        adtechSDKLoggerApi = this.this$0.adTechSDKLoggerApi;
        adtechSDKLoggerApi.error(this.$message, this.$error.toString(), k.X(this.$error), this.$extras, new a(1));
        return Unit.INSTANCE;
    }
}
