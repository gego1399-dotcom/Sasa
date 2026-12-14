package com.shakebugs.shake.internal;

import B5.C0191q;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class O extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40167j = 0;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f40168k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40169l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(boolean z5, f8 f8Var, Continuation continuation) {
        super(2, continuation);
        this.f40168k = z5;
        this.f40169l = f8Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40167j) {
            case 0:
                return new O(this.f40168k, (f8) this.f40169l, continuation);
            default:
                O o3 = new O(this.f40168k, continuation);
                o3.f40169l = obj;
                return o3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f40167j) {
            case 0:
                return ((O) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((O) create((Bi.c) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String a2;
        int i10 = this.f40167j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                if (!this.f40168k) {
                    return null;
                }
                a2 = ((f8) this.f40169l).a();
                return a2;
            default:
                ResultKt.a(obj);
                ((Bi.c) this.f40169l).f2042f.a(ui.r.f55934c, new C0191q(this.f40168k, 8));
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(boolean z5, Continuation continuation) {
        super(2, continuation);
        this.f40168k = z5;
    }
}
