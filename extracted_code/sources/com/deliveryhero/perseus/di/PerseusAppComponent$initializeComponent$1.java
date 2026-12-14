package com.deliveryhero.perseus.di;

import Bj.h;
import Cj.e;
import Cj.i;
import android.content.Context;
import android.provider.Settings;
import com.deliveryhero.perseus.logger.PerseusLogger;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.di.PerseusAppComponent$initializeComponent$1", f = "PerseusAppComponent.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusAppComponent$initializeComponent$1 extends i implements Function2 {
    final /* synthetic */ Context $applicationContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusAppComponent$initializeComponent$1(Context context, Continuation<? super PerseusAppComponent$initializeComponent$1> continuation) {
        super(2, continuation);
        this.$applicationContext = context;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusAppComponent$initializeComponent$1(this.$applicationContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((PerseusAppComponent$initializeComponent$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        try {
            PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
            String string = Settings.Secure.getString(this.$applicationContext.getContentResolver(), "android_id");
            Intrinsics.c(string, "getString(...)");
            perseusAppComponent.setAndroidId(string);
        } catch (RuntimeException e10) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "issue happened when getting android id ", e10, false, 4, null);
        }
        return Unit.INSTANCE;
    }
}
