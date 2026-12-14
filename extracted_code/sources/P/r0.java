package P;

import D.C0231d;
import F.C0344l0;
import h0.InterfaceC3475b0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class r0 extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public int f11939j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ C0344l0 f11940k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ long f11941l;
    public final /* synthetic */ dl.G m;
    public final /* synthetic */ InterfaceC3475b0 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ G.j f11942o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(dl.G g8, InterfaceC3475b0 interfaceC3475b0, G.j jVar, Continuation continuation) {
        super(3, continuation);
        this.m = g8;
        this.n = interfaceC3475b0;
        this.f11942o = jVar;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j10 = ((C5364b) obj2).f58658a;
        InterfaceC3475b0 interfaceC3475b0 = this.n;
        G.j jVar = this.f11942o;
        r0 r0Var = new r0(this.m, interfaceC3475b0, jVar, (Continuation) obj3);
        r0Var.f11940k = (C0344l0) obj;
        r0Var.f11941l = j10;
        return r0Var.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object e10;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f11939j;
        dl.G g8 = this.m;
        if (i10 == 0) {
            ResultKt.a(obj);
            C0344l0 c0344l0 = this.f11940k;
            dl.J.x(g8, null, null, new C0231d(this.n, this.f11941l, this.f11942o, (Continuation) null, 3), 3);
            this.f11939j = 1;
            e10 = c0344l0.e(this);
            if (e10 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            e10 = obj;
        }
        dl.J.x(g8, null, null, new q0(this.n, ((Boolean) e10).booleanValue(), this.f11942o, null, 0), 3);
        return Unit.INSTANCE;
    }
}
