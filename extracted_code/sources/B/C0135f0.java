package B;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0135f0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f1175j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1176k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1177l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ C0143j0 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ I0 f1178o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f1179p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0135f0(Object obj, Object obj2, C0143j0 c0143j0, I0 i02, float f6, Continuation continuation) {
        super(2, continuation);
        this.f1177l = obj;
        this.m = obj2;
        this.n = c0143j0;
        this.f1178o = i02;
        this.f1179p = f6;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C0135f0 c0135f0 = new C0135f0(this.f1177l, this.m, this.n, this.f1178o, this.f1179p, continuation);
        c0135f0.f1176k = obj;
        return c0135f0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0135f0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1175j;
        C0143j0 c0143j0 = this.n;
        if (i10 == 0) {
            ResultKt.a(obj);
            dl.G g8 = (dl.G) this.f1176k;
            Object obj2 = this.f1177l;
            Object obj3 = this.m;
            Continuation continuation = null;
            if (Intrinsics.areEqual(obj2, obj3)) {
                c0143j0.n = null;
                if (Intrinsics.areEqual(((h0.H0) c0143j0.f1203c).getValue(), obj2)) {
                    return Unit.INSTANCE;
                }
            } else {
                C0143j0.b3(c0143j0);
            }
            boolean areEqual = Intrinsics.areEqual(obj2, obj3);
            float f6 = this.f1179p;
            if (!areEqual) {
                I0 i02 = this.f1178o;
                i02.q(obj2);
                i02.o(0L);
                ((h0.H0) c0143j0.f1202b).setValue(obj2);
                i02.k(f6);
            }
            c0143j0.l3(f6);
            if (c0143j0.m.e()) {
                dl.J.x(g8, null, null, new C0133e0(c0143j0, continuation, 0), 3);
            } else {
                c0143j0.f1212l = Long.MIN_VALUE;
            }
            this.f1175j = 1;
            if (C0143j0.e3(c0143j0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        c0143j0.k3();
        return Unit.INSTANCE;
    }
}
