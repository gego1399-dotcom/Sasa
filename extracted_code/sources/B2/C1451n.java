package b2;

import androidx.room.C1415u;
import dl.C3067t;
import gl.InterfaceC3447i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: b2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1451n extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f22774j;

    /* renamed from: k, reason: collision with root package name */
    public int f22775k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1432E f22776l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1451n(int i10, C1432E c1432e, Continuation continuation) {
        super(2, continuation);
        this.f22774j = i10;
        this.f22776l = c1432e;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f22774j) {
            case 0:
                return new C1451n(0, this.f22776l, continuation);
            case 1:
                return new C1451n(1, this.f22776l, continuation);
            default:
                return new C1451n(2, this.f22776l, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22774j) {
        }
        return ((C1451n) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f22774j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f22775k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f22775k = 1;
                    if (C1432E.d(this.f22776l, this) == coroutine_suspended) {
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
                int i11 = this.f22775k;
                C1432E c1432e = this.f22776l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    Em.X x10 = c1432e.f22651i;
                    this.f22775k = 1;
                    Object g8 = ((C3067t) x10.f4419c).g(this);
                    if (g8 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        g8 = Unit.INSTANCE;
                    }
                    if (g8 == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                InterfaceC3447i g9 = gl.a0.g(c1432e.g().d(), -1);
                G4.a aVar = new G4.a(3, c1432e);
                this.f22775k = 2;
                if (g9.collect(aVar, this) == coroutine_suspended2) {
                    return coroutine_suspended2;
                }
                return Unit.INSTANCE;
            default:
                C1432E c1432e2 = this.f22776l;
                C1415u c1415u = c1432e2.f22650h;
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f22775k;
                try {
                    if (i12 == 0) {
                        ResultKt.a(obj);
                        if (c1415u.b() instanceof O) {
                            return c1415u.b();
                        }
                        this.f22775k = 1;
                        if (c1432e2.h(this) == coroutine_suspended3) {
                            return coroutine_suspended3;
                        }
                    } else {
                        if (i12 != 1) {
                            if (i12 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.a(obj);
                            return (k0) obj;
                        }
                        ResultKt.a(obj);
                    }
                    this.f22775k = 2;
                    obj = C1432E.e(c1432e2, false, this);
                    if (obj == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                    return (k0) obj;
                } catch (Throwable th2) {
                    return new b0(-1, th2);
                }
        }
    }
}
