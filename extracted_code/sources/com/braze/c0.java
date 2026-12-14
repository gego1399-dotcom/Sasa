package com.braze;

import com.braze.storage.w2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24309b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.f24308a = brazeUser;
        this.f24309b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f24308a, this.f24309b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new c0(this.f24308a, this.f24309b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24308a.userCache;
        String dateString = this.f24309b;
        synchronized (w2Var) {
            Intrinsics.d(dateString, "dateString");
            w2Var.c("dob", dateString);
        }
        return Unit.INSTANCE;
    }
}
