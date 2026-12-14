package l7;

import f7.C3280a;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class m extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f51326j;

    /* renamed from: k, reason: collision with root package name */
    public int f51327k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3280a f51328l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(C3280a c3280a, Continuation continuation, int i10) {
        super(2, continuation);
        this.f51326j = i10;
        this.f51328l = c3280a;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f51326j) {
            case 0:
                return new m(this.f51328l, continuation, 0);
            default:
                return new m(this.f51328l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f51326j) {
            case 0:
                return new m(this.f51328l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new m(this.f51328l, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f51326j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f51327k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f51327k = 1;
                    if (C3280a.c(this.f51328l, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f51327k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f51327k = 1;
                    if (C3280a.b(this.f51328l, this) == coroutine_suspended2) {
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
