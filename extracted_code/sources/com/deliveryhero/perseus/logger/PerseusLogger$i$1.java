package com.deliveryhero.perseus.logger;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.logging.StandardLogger;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.logger.PerseusLogger$i$1", f = "PerseusLogger.kt", l = {53}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusLogger$i$1 extends i implements Function2 {
    final /* synthetic */ String $message;
    final /* synthetic */ boolean $refreshMetadata;
    final /* synthetic */ Throwable $throwable;
    int label;
    final /* synthetic */ PerseusLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusLogger$i$1(boolean z5, PerseusLogger perseusLogger, String str, Throwable th2, Continuation<? super PerseusLogger$i$1> continuation) {
        super(2, continuation);
        this.$refreshMetadata = z5;
        this.this$0 = perseusLogger;
        this.$message = str;
        this.$throwable = th2;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusLogger$i$1(this.$refreshMetadata, this.this$0, this.$message, this.$throwable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((PerseusLogger$i$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object refreshMetadata;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            if (this.$refreshMetadata) {
                PerseusLogger perseusLogger = this.this$0;
                this.label = 1;
                refreshMetadata = perseusLogger.refreshMetadata(this);
                if (refreshMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        StandardLogger standardLogger = this.this$0.getStandardLogger();
        if (standardLogger != null) {
            standardLogger.i(this.$message, this.$throwable);
        }
        return Unit.INSTANCE;
    }
}
