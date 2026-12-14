package a0;

import T0.C0905h;
import T0.C0920o0;
import T0.InterfaceC0922p0;
import com.shakebugs.shake.internal.f8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: a0.N, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1060N extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19458j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f19459k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f19460l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060N(C1067V c1067v, boolean z5, Continuation continuation) {
        super(2, continuation);
        this.m = c1067v;
        this.f19460l = z5;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19458j) {
            case 0:
                return new C1060N((C1067V) this.m, this.f19460l, continuation);
            default:
                return new C1060N(this.f19460l, (f8) this.m, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19458j) {
        }
        return ((C1060N) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19458j) {
            case 0:
                C1067V c1067v = (C1067V) this.m;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f19459k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    if (d1.L.c(c1067v.o().f46638b)) {
                        return Unit.INSTANCE;
                    }
                    InterfaceC0922p0 interfaceC0922p0 = c1067v.f19487g;
                    if (interfaceC0922p0 != null) {
                        C0920o0 a2 = H.d.a(com.bumptech.glide.d.B(c1067v.o()));
                        this.f19459k = 1;
                        if (((C0905h) interfaceC0922p0).b(a2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                if (!this.f19460l) {
                    return Unit.INSTANCE;
                }
                int e10 = d1.L.e(c1067v.o().f46638b);
                i1.w g8 = C1067V.g(c1067v.o().f46637a, d1.D.b(e10, e10));
                c1067v.f19483c.invoke(g8);
                c1067v.f19499v = new d1.L(g8.f46638b);
                c1067v.r(P.O.f11680a);
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f19459k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    if (!this.f19460l) {
                        return null;
                    }
                    f8 f8Var = (f8) this.m;
                    this.f19459k = 1;
                    obj = f8Var.a(this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return (String) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060N(boolean z5, f8 f8Var, Continuation continuation) {
        super(2, continuation);
        this.f19460l = z5;
        this.m = f8Var;
    }
}
