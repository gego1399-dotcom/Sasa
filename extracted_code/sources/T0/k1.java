package T0;

import B.C0127b0;
import D.C0229b;
import android.view.View;
import androidx.lifecycle.InterfaceC1349x;
import dl.InterfaceC3061p0;
import h0.C3474b;
import h0.C3503p0;
import h0.C3505q0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class k1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f15392j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f15393k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f15394l;
    public final /* synthetic */ C3505q0 m;
    public final /* synthetic */ InterfaceC1349x n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l1 f15395o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f15396p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Ref.ObjectRef objectRef, C3505q0 c3505q0, InterfaceC1349x interfaceC1349x, l1 l1Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f15394l = objectRef;
        this.m = c3505q0;
        this.n = interfaceC1349x;
        this.f15395o = l1Var;
        this.f15396p = view;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        k1 k1Var = new k1(this.f15394l, this.m, this.n, this.f15395o, this.f15396p, continuation);
        k1Var.f15393k = obj;
        return k1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [dl.p0] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        ?? r12;
        InterfaceC3061p0 interfaceC3061p0;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f15392j;
        l1 l1Var = this.f15395o;
        InterfaceC1349x interfaceC1349x = this.n;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                dl.G g8 = (dl.G) this.f15393k;
                try {
                    J0 j02 = (J0) this.f15394l.f50892a;
                    if (j02 != null) {
                        gl.j0 a2 = o1.a(this.f15396p.getContext().getApplicationContext());
                        j02.f15258a.g(((Number) a2.getValue()).floatValue());
                        interfaceC3061p0 = dl.J.x(g8, null, null, new C0229b(a2, j02, null, 12), 3);
                    } else {
                        interfaceC3061p0 = null;
                    }
                    C3505q0 c3505q0 = this.m;
                    this.f15393k = interfaceC3061p0;
                    this.f15392j = 1;
                    Object C9 = dl.J.C(c3505q0.f45881a, new C0127b0((Object) c3505q0, (Object) new C3503p0(c3505q0, null), (Object) C3474b.m(getContext()), (Continuation) null, 22, false), this);
                    if (C9 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        C9 = Unit.INSTANCE;
                    }
                    if (C9 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        C9 = Unit.INSTANCE;
                    }
                    if (C9 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    r12 = 0;
                    if (r12 != 0) {
                        r12.b(null);
                    }
                    interfaceC1349x.getLifecycle().c(l1Var);
                    throw th2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC3061p0 = (InterfaceC3061p0) this.f15393k;
                ResultKt.a(obj);
            }
            if (interfaceC3061p0 != null) {
                interfaceC3061p0.b(null);
            }
            interfaceC1349x.getLifecycle().c(l1Var);
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th2 = th4;
            r12 = i10;
        }
    }
}
