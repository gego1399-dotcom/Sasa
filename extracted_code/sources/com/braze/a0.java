package com.braze;

import com.braze.storage.w2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class a0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24301a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24302b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.f24301a = brazeUser;
        this.f24302b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f24301a, this.f24302b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new a0(this.f24301a, this.f24302b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24301a.userCache;
        String str = this.f24302b;
        synchronized (w2Var) {
            w2Var.c("country", str);
        }
        return Unit.INSTANCE;
    }
}
