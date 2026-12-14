package e0;

import f0.C3245m;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: e0.y0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3149y0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f43808j;

    /* renamed from: k, reason: collision with root package name */
    public int f43809k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ t1 f43810l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3149y0(t1 t1Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f43808j = i10;
        this.f43810l = t1Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f43808j) {
            case 0:
                return new C3149y0(this.f43810l, continuation, 0);
            case 1:
                return new C3149y0(this.f43810l, continuation, 1);
            case 2:
                return new C3149y0(this.f43810l, continuation, 2);
            case 3:
                return new C3149y0(this.f43810l, continuation, 3);
            case 4:
                return new C3149y0(this.f43810l, continuation, 4);
            default:
                return new C3149y0(this.f43810l, continuation, 5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f43808j) {
        }
        return ((C3149y0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f43808j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f43809k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f43809k = 1;
                    if (this.f43810l.d(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f43809k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f43809k = 1;
                    if (this.f43810l.b(this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f43809k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    this.f43809k = 1;
                    t1 t1Var = this.f43810l;
                    Map map = t1Var.f43756b.d().f44399a;
                    u1 u1Var = u1.f43766c;
                    if (!map.containsKey(u1Var)) {
                        u1Var = u1.f43765b;
                    }
                    Object a2 = t1.a(t1Var, u1Var, this);
                    if (a2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        a2 = Unit.INSTANCE;
                    }
                    if (a2 == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f43809k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    this.f43809k = 1;
                    if (this.f43810l.b(this) == coroutine_suspended4) {
                        return coroutine_suspended4;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 4:
                Object coroutine_suspended5 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f43809k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    this.f43809k = 1;
                    C3245m c3245m = this.f43810l.f43756b;
                    Object b7 = androidx.compose.material3.internal.d.b(c3245m, u1.f43765b, c3245m.f44368k.e(), this);
                    if (b7 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        b7 = Unit.INSTANCE;
                    }
                    if (b7 == coroutine_suspended5) {
                        return coroutine_suspended5;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended6 = Bj.h.getCOROUTINE_SUSPENDED();
                int i15 = this.f43809k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    this.f43809k = 1;
                    if (this.f43810l.d(this) == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
