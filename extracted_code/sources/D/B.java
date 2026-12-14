package D;

import F.C0344l0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class B extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public int f2804j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ C0344l0 f2805k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ long f2806l;
    public final /* synthetic */ C m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C c2, Continuation continuation) {
        super(3, continuation);
        this.m = c2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j10 = ((C5364b) obj2).f58658a;
        B b7 = new B(this.m, (Continuation) obj3);
        b7.f2805k = (C0344l0) obj;
        b7.f2806l = j10;
        return b7.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f2804j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C0344l0 c0344l0 = this.f2805k;
            long j10 = this.f2806l;
            C c2 = this.m;
            if (c2.f2931v) {
                this.f2804j = 1;
                G.j jVar = c2.f2927q;
                if (jVar == null || (obj2 = dl.J.k(new C0232e(c0344l0, j10, jVar, c2, null), this)) != Bj.h.getCOROUTINE_SUSPENDED()) {
                    obj2 = Unit.INSTANCE;
                }
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
