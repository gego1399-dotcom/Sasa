package h0;

import gl.InterfaceC3447i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class M0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f45745j;

    /* renamed from: k, reason: collision with root package name */
    public int f45746k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f45747l;
    public final /* synthetic */ C3495l0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M0(InterfaceC3447i interfaceC3447i, C3495l0 c3495l0, Continuation continuation, int i10) {
        super(2, continuation);
        this.f45745j = i10;
        this.f45747l = interfaceC3447i;
        this.m = c3495l0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f45745j) {
            case 0:
                return new M0(this.f45747l, this.m, continuation, 0);
            default:
                return new M0(this.f45747l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f45745j) {
        }
        return ((M0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f45745j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f45746k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    L0 l02 = new L0(this.m, 1);
                    this.f45746k = 1;
                    if (this.f45747l.collect(l02, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f45746k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    L0 l03 = new L0(this.m, 3);
                    this.f45746k = 1;
                    if (this.f45747l.collect(l03, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
