package B;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: B.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0137g0 extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f1186j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1187k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1188l;
    public final /* synthetic */ C0143j0 m;
    public final /* synthetic */ I0 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f1189o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0137g0(Object obj, Object obj2, C0143j0 c0143j0, I0 i02, float f6, Continuation continuation) {
        super(1, continuation);
        this.f1187k = obj;
        this.f1188l = obj2;
        this.m = c0143j0;
        this.n = i02;
        this.f1189o = f6;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C0137g0(this.f1187k, this.f1188l, this.m, this.n, this.f1189o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0137g0) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1186j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C0135f0 c0135f0 = new C0135f0(this.f1187k, this.f1188l, this.m, this.n, this.f1189o, null);
            this.f1186j = 1;
            if (dl.J.k(c0135f0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
