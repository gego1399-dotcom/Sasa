package com.braze;

import com.braze.storage.w2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class l0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24583b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.f24582a = brazeUser;
        this.f24583b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f24582a, this.f24583b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new l0(this.f24582a, this.f24583b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24582a.userCache;
        String str = this.f24583b;
        synchronized (w2Var) {
            w2Var.c("phone", str);
        }
        return Unit.INSTANCE;
    }
}
