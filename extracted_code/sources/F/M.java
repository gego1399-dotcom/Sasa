package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class M extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4564j;

    /* renamed from: k, reason: collision with root package name */
    public int f4565k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4566l;
    public final /* synthetic */ N m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(N n, long j10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f4564j = i10;
        this.m = n;
        this.n = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4564j) {
            case 0:
                M m = new M(this.m, this.n, continuation, 0);
                m.f4566l = obj;
                return m;
            default:
                M m6 = new M(this.m, this.n, continuation, 1);
                m6.f4566l = obj;
                return m6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f4564j) {
        }
        return ((M) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f4564j;
        long j10 = this.n;
        N n = this.m;
        switch (i10) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f4565k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    dl.G g8 = (dl.G) this.f4566l;
                    Kj.n nVar = n.f4572C;
                    C5364b c5364b = new C5364b(j10);
                    this.f4565k = 1;
                    if (nVar.invoke(g8, c5364b, this) == coroutine_suspended) {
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
                int i12 = this.f4565k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    dl.G g9 = (dl.G) this.f4566l;
                    Kj.n nVar2 = n.f4573D;
                    long f6 = q1.y.f(n.f4574E ? -1.0f : 1.0f, j10);
                    EnumC0338i0 enumC0338i0 = n.f4570A;
                    K k10 = L.f4557a;
                    Float f10 = new Float(enumC0338i0 == EnumC0338i0.f4684a ? q1.y.c(f6) : q1.y.b(f6));
                    this.f4565k = 1;
                    if (nVar2.invoke(g9, f10, this) == coroutine_suspended2) {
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
