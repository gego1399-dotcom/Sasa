package com.shakebugs.shake.internal;

import com.shakebugs.shake.chat.ChatNotification;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class M1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o8 f40150j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ChatNotification f40151k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M1(o8 o8Var, ChatNotification chatNotification, Continuation continuation) {
        super(2, continuation);
        this.f40150j = o8Var;
        this.f40151k = chatNotification;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new M1(this.f40150j, this.f40151k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((M1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        this.f40150j.b(this.f40151k);
        return Unit.INSTANCE;
    }
}
