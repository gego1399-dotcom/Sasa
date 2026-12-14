package i4;

import androidx.room.Q;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: i4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3696o extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f46904j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3697p f46905k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Q f46906l;
    public final /* synthetic */ Cj.i m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3696o(C3697p c3697p, Q q5, Function2 function2, Continuation continuation) {
        super(1, continuation);
        this.f46905k = c3697p;
        this.f46906l = q5;
        this.m = (Cj.i) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C3696o(this.f46905k, this.f46906l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C3696o) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46904j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        this.f46904j = 1;
        Object e10 = this.f46905k.e(this.f46906l, this.m, this);
        return e10 == coroutine_suspended ? coroutine_suspended : e10;
    }
}
