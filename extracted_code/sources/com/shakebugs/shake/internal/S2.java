package com.shakebugs.shake.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class S2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40219j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z2 f40220k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S2(z2 z2Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40219j = i10;
        this.f40220k = z2Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40219j) {
            case 0:
                return new S2(this.f40220k, continuation, 0);
            default:
                return new S2(this.f40220k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40219j) {
        }
        return ((S2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f40219j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                this.f40220k.c().setValue(Boolean.TRUE);
                break;
            default:
                ResultKt.a(obj);
                this.f40220k.d().setValue(Boolean.TRUE);
                break;
        }
        return Unit.INSTANCE;
    }
}
