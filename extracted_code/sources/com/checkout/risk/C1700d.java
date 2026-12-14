package com.checkout.risk;

import java.util.TimeZone;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.checkout.risk.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1700d extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f26600j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1702f f26601k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1700d(C1702f c1702f, Continuation continuation) {
        super(1, continuation);
        this.f26601k = c1702f;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C1700d(this.f26601k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1700d) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f26600j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        C1702f c1702f = this.f26601k;
        InterfaceC1697a interfaceC1697a = c1702f.f26605a;
        String str = c1702f.f26606b;
        String id2 = TimeZone.getDefault().getID();
        String str2 = c1702f.f26607c.f26570a;
        Intrinsics.checkNotNull(id2);
        this.f26600j = 1;
        Object a2 = interfaceC1697a.a(str, str2, "2.3.0", id2, this);
        return a2 == coroutine_suspended ? coroutine_suspended : a2;
    }
}
