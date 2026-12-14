package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import z0.C5364b;

/* renamed from: F.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0363v0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4736j;

    /* renamed from: k, reason: collision with root package name */
    public int f4737k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ y0 f4738l;
    public /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0363v0(y0 y0Var, long j10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f4736j = i10;
        this.f4738l = y0Var;
        this.m = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4736j) {
            case 0:
                return new C0363v0(this.f4738l, this.m, continuation, 0);
            case 1:
                return new C0363v0(this.f4738l, this.m, continuation, 1);
            case 2:
                return new C0363v0(this.f4738l, this.m, continuation, 2);
            default:
                C0363v0 c0363v0 = new C0363v0(this.f4738l, continuation);
                c0363v0.m = ((C5364b) obj).f58658a;
                return c0363v0;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4736j) {
            case 0:
                return ((C0363v0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C0363v0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C0363v0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                long j10 = ((C5364b) obj).f58658a;
                C0363v0 c0363v0 = new C0363v0(this.f4738l, (Continuation) obj2);
                c0363v0.m = j10;
                return c0363v0.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4736j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f4737k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    F0 f02 = this.f4738l.f4770E;
                    long j10 = this.m;
                    this.f4737k = 1;
                    if (f02.b(j10, false, this) == coroutine_suspended) {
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
                int i11 = this.f4737k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    F0 f03 = this.f4738l.f4770E;
                    D.f0 f0Var = D.f0.f2908b;
                    w0 w0Var = new w0(this.m, null);
                    this.f4737k = 1;
                    if (f03.f(f0Var, w0Var, this) == coroutine_suspended2) {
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
                int i12 = this.f4737k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    F0 f04 = this.f4738l.f4770E;
                    long j11 = this.m;
                    this.f4737k = 1;
                    if (f04.b(j11, true, this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f4737k;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                long j12 = this.m;
                F0 f05 = this.f4738l.f4770E;
                this.f4737k = 1;
                Object a2 = androidx.compose.foundation.gestures.a.a(f05, j12, this);
                return a2 == coroutine_suspended4 ? coroutine_suspended4 : a2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0363v0(y0 y0Var, Continuation continuation) {
        super(2, continuation);
        this.f4736j = 3;
        this.f4738l = y0Var;
    }
}
