package com.braze.managers;

import com.braze.Braze;
import com.braze.support.BrazeLogger;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class v extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24776a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f24777b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f24777b = wVar;
    }

    public static final String a() {
        return "Requesting data flush on internal session close flush timer.";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f24777b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new v(this.f24777b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24776a;
        if (i10 == 0) {
            ResultKt.a(obj);
            long j10 = w.f24781o;
            this.f24776a = 1;
            if (J.l(j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, w.n, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(19), 14, (Object) null);
        Braze.INSTANCE.getInstance(this.f24777b.f24783a).requestImmediateDataFlush();
        return Unit.INSTANCE;
    }
}
