package com.deliveryhero.adtechsdk.data.repository;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.data.data_source.DebuggerDataSource;
import com.deliveryhero.adtechsdk.data.model.DebuggerMessageRequest;
import com.deliveryhero.adtechsdk.data.model.DebuggerMessageRequestKt;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.DebuggerMessage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.repository.DebuggerRepositoryImpl$sendMessage$2", f = "DebuggerRepositoryImpl.kt", l = {20}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class DebuggerRepositoryImpl$sendMessage$2 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ DebuggerMessage $message;
    final /* synthetic */ AdtechSDKSettings $settings;
    int label;
    final /* synthetic */ DebuggerRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebuggerRepositoryImpl$sendMessage$2(DebuggerRepositoryImpl debuggerRepositoryImpl, AdtechSDKSettings adtechSDKSettings, DebuggerMessage debuggerMessage, Continuation<? super DebuggerRepositoryImpl$sendMessage$2> continuation) {
        super(1, continuation);
        this.this$0 = debuggerRepositoryImpl;
        this.$settings = adtechSDKSettings;
        this.$message = debuggerMessage;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DebuggerRepositoryImpl$sendMessage$2(this.this$0, this.$settings, this.$message, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        DebuggerDataSource debuggerDataSource;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            debuggerDataSource = this.this$0.debuggerDataSource;
            String debuggerAddress = this.$settings.getDebuggerAddress();
            DebuggerMessageRequest debuggerMessageRequest = DebuggerMessageRequestKt.toDebuggerMessageRequest(this.$message);
            this.label = 1;
            if (debuggerDataSource.sendMessage(debuggerAddress, debuggerMessageRequest, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((DebuggerRepositoryImpl$sendMessage$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
