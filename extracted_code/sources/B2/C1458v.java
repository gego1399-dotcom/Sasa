package b2;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: b2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1458v extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Throwable f22802j;

    /* renamed from: k, reason: collision with root package name */
    public int f22803k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ boolean f22804l;
    public final /* synthetic */ C1432E m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458v(int i10, C1432E c1432e, Continuation continuation) {
        super(2, continuation);
        this.m = c1432e;
        this.n = i10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C1458v c1458v = new C1458v(this.n, this.m, continuation);
        c1458v.f22804l = ((Boolean) obj).booleanValue();
        return c1458v;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C1458v) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        int i10;
        boolean z5;
        k0 k0Var;
        boolean z6;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        boolean z10 = this.f22803k;
        C1432E c1432e = this.m;
        try {
        } catch (Throwable th3) {
            if (z10 != 0) {
                Q g8 = c1432e.g();
                this.f22802j = th3;
                this.f22804l = z10;
                this.f22803k = 2;
                Object b7 = g8.b(this);
                if (b7 != coroutine_suspended) {
                    z5 = z10;
                    th2 = th3;
                    obj = b7;
                }
            } else {
                boolean z11 = z10;
                th2 = th3;
                i10 = this.n;
                z5 = z11;
            }
        }
        if (z10 == 0) {
            ResultKt.a(obj);
            boolean z12 = this.f22804l;
            this.f22804l = z12;
            this.f22803k = 1;
            obj = C1432E.f(c1432e, z12, this);
            z10 = z12;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (z10 != 1) {
                if (z10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z5 = this.f22804l;
                th2 = this.f22802j;
                ResultKt.a(obj);
                i10 = ((Number) obj).intValue();
                b0 b0Var = new b0(i10, th2);
                z6 = z5;
                k0Var = b0Var;
                return new Pair(k0Var, Boolean.valueOf(z6));
            }
            boolean z13 = this.f22804l;
            ResultKt.a(obj);
            z10 = z13;
        }
        k0Var = (k0) obj;
        z6 = z10;
        return new Pair(k0Var, Boolean.valueOf(z6));
    }
}
