package m7;

import V7.C1006k;
import gl.C3430Q;
import gl.InterfaceC3447i;
import gl.l0;
import hl.AbstractC3613c;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: m7.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4213c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f51648j;

    /* renamed from: k, reason: collision with root package name */
    public int f51649k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I7.a f51650l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4213c(I7.a aVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f51648j = i10;
        this.f51650l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f51648j) {
            case 0:
                return new C4213c(this.f51650l, continuation, 0);
            case 1:
                return new C4213c(this.f51650l, continuation, 1);
            case 2:
                return new C4213c(this.f51650l, continuation, 2);
            default:
                return new C4213c(this.f51650l, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f51648j) {
            case 0:
                return new C4213c(this.f51650l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new C4213c(this.f51650l, continuation, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                return new C4213c(this.f51650l, continuation, 2).invokeSuspend(Unit.INSTANCE);
            default:
                return new C4213c(this.f51650l, continuation, 3).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f51648j;
        int i11 = 2;
        int i12 = 3;
        I7.a aVar = this.f51650l;
        int i13 = 1;
        switch (i10) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f51649k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    O7.g gVar = aVar.f7580I;
                    l0 l0Var = gVar.f11192f;
                    l0 l0Var2 = gVar.f11195i;
                    C4211a c4211a = new C4211a(3, null);
                    C4212b c4212b = new C4212b(aVar, 0);
                    this.f51649k = 1;
                    Object a2 = AbstractC3613c.a(new C1006k(c4211a, null, 3), c4212b, this, C3430Q.f45564a, new InterfaceC3447i[]{l0Var, l0Var2});
                    if (a2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        a2 = Unit.INSTANCE;
                    }
                    if (a2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i15 = this.f51649k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    l0 l0Var3 = aVar.f7580I.f11208y;
                    C4212b c4212b2 = new C4212b(aVar, i13);
                    this.f51649k = 1;
                    if (l0Var3.collect(c4212b2, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i16 = this.f51649k;
                if (i16 == 0) {
                    ResultKt.a(obj);
                    l0 l0Var4 = aVar.f7580I.f11193g;
                    C4212b c4212b3 = new C4212b(aVar, i11);
                    this.f51649k = 1;
                    if (l0Var4.collect(c4212b3, this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            default:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i17 = this.f51649k;
                if (i17 == 0) {
                    ResultKt.a(obj);
                    l0 l0Var5 = aVar.f7580I.f11195i;
                    C4212b c4212b4 = new C4212b(aVar, i12);
                    this.f51649k = 1;
                    if (l0Var5.collect(c4212b4, this) == coroutine_suspended4) {
                        return coroutine_suspended4;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
        }
    }
}
