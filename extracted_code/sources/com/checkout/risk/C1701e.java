package com.checkout.risk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: com.checkout.risk.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1701e extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f26602j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1702f f26603k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f26604l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1701e(C1702f c1702f, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.f26603k = c1702f;
        this.f26604l = str;
        this.m = str2;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C1701e(this.f26603k, this.f26604l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1701e) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f26602j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        C1702f c1702f = this.f26603k;
        InterfaceC1697a interfaceC1697a = c1702f.f26605a;
        String str = c1702f.f26606b;
        q qVar = new q(this.f26604l, c1702f.f26607c.f26570a, this.m);
        this.f26602j = 1;
        Object b7 = interfaceC1697a.b(str, "2.3.0", qVar, this);
        return b7 == coroutine_suspended ? coroutine_suspended : b7;
    }
}
