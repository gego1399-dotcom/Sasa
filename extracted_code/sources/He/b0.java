package He;

import b2.InterfaceC1445h;
import gl.C3460v;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f6394j;

    /* renamed from: k, reason: collision with root package name */
    public int f6395k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f0 f6396l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(f0 f0Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f6394j = i10;
        this.f6396l = f0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6394j) {
            case 0:
                return new b0(this.f6396l, continuation, 0);
            default:
                return new b0(this.f6396l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6394j) {
        }
        return ((b0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f6394j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f6395k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    f0 f0Var = this.f6396l;
                    C3460v c3460v = new C3460v(f0Var.f6433e.getData(), new a0(f0Var, null));
                    G4.a aVar = new G4.a(1, f0Var);
                    this.f6395k = 1;
                    if (c3460v.collect(aVar, this) == coroutine_suspended) {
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
                int i11 = this.f6395k;
                Continuation continuation = null;
                f0 f0Var2 = this.f6396l;
                try {
                    if (i11 == 0) {
                        ResultKt.a(obj);
                        InterfaceC1445h interfaceC1445h = f0Var2.f6433e;
                        d0 d0Var = new d0(f0Var2, continuation, 0);
                        this.f6395k = 1;
                        if (interfaceC1445h.a(d0Var, this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    J j10 = f0Var2.f6436h;
                    if (j10 == null) {
                        Intrinsics.k("localSessionData");
                        throw null;
                    }
                    f0Var2.f6436h = J.a(j10, null, f0Var2.f6432d.a(), null, 5);
                }
                return Unit.INSTANCE;
        }
    }
}
