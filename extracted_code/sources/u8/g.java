package u8;

import T0.j1;
import gl.AbstractC3418E;
import hl.l;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f55413j;

    /* renamed from: k, reason: collision with root package name */
    public int f55414k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ v8.e f55415l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(v8.e eVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f55413j = i10;
        this.f55415l = eVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f55413j) {
            case 0:
                return new g(this.f55415l, continuation, 0);
            default:
                return new g(this.f55415l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f55413j) {
            case 0:
                return new g(this.f55415l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new g(this.f55415l, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f55413j;
        v8.e eVar = this.f55415l;
        switch (i10) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f55414k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f55414k = 1;
                    if (v8.e.b(eVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f55414k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    l b7 = AbstractC3418E.b(eVar.f56672c.x(), eVar.f56673d.x());
                    j1 j1Var = new j1(16, eVar);
                    this.f55414k = 1;
                    if (b7.collect(j1Var, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
