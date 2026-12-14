package com.braze;

import com.braze.storage.w2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class h0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24553a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24554b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.f24553a = brazeUser;
        this.f24554b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f24553a, this.f24554b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new h0(this.f24553a, this.f24554b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24553a.userCache;
        String str = this.f24554b;
        synchronized (w2Var) {
            w2Var.c("home_city", str);
        }
        return Unit.INSTANCE;
    }
}
