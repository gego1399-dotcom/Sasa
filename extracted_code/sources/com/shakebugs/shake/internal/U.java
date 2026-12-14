package com.shakebugs.shake.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class U extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40235j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g8 f40236k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(g8 g8Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40235j = i10;
        this.f40236k = g8Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40235j) {
            case 0:
                return new U(this.f40236k, continuation, 0);
            case 1:
                return new U(this.f40236k, continuation, 1);
            case 2:
                return new U(this.f40236k, continuation, 2);
            case 3:
                return new U(this.f40236k, continuation, 3);
            default:
                return new U(this.f40236k, continuation, 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40235j) {
        }
        return ((U) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f40235j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                g8.a(this.f40236k, false, 1, null);
                break;
            case 1:
                ResultKt.a(obj);
                g8.a(this.f40236k, false, 1, null);
                break;
            case 2:
                ResultKt.a(obj);
                g8.a(this.f40236k, 99, null, 2, null);
                break;
            case 3:
                ResultKt.a(obj);
                this.f40236k.a(false);
                break;
            default:
                ResultKt.a(obj);
                g8.a(this.f40236k, 1, null, 2, null);
                break;
        }
        return Unit.INSTANCE;
    }
}
