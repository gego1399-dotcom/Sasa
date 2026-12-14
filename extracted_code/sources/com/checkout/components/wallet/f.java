package com.checkout.components.wallet;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class f extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletComponent f26529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(WalletComponent walletComponent, Continuation continuation) {
        super(2, continuation);
        this.f26529a = walletComponent;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f26529a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new f(this.f26529a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        this.f26529a.getMediator().payByGooglePay();
        return Unit.INSTANCE;
    }
}
