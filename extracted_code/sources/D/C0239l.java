package D;

import B.C0124a;
import B.C0136g;
import F.R0;
import S0.AbstractC0880o;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: D.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0239l implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2953a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2954b;

    public /* synthetic */ C0239l(int i10, Object obj) {
        this.f2953a = i10;
        this.f2954b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(M0.A a2, Continuation continuation) {
        int i10 = this.f2953a;
        final int i11 = 1;
        final int i12 = 0;
        Continuation continuation2 = null;
        Object obj = this.f2954b;
        switch (i10) {
            case 0:
                Object p10 = K0.c.p(a2, new C0238k((C0240m) obj, continuation2, i12), continuation);
                if (p10 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                C c2 = (C) obj;
                B b7 = new B(c2, null);
                B9.e eVar = new B9.e(5, c2);
                F.K k10 = R0.f4595a;
                Object k11 = dl.J.k(new C0136g(a2, b7, null, null, eVar, null), continuation);
                if (k11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    k11 = Unit.INSTANCE;
                }
                if (k11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                N0.d dVar = new N0.d();
                kotlin.jvm.internal.v vVar = new kotlin.jvm.internal.v();
                final F.I i13 = (F.I) obj;
                vVar.f50901a = AbstractC0880o.f(i13).J(0L);
                Object k12 = dl.J.k(new F.C(a2, i13, new F.A(i12, i13, dVar), new C0124a(dVar, a2, i13, 3), new Function0() { // from class: F.B
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                fl.i iVar = i13.u;
                                if (iVar != null) {
                                    iVar.n(C0349o.f4715a);
                                }
                                return Unit.INSTANCE;
                            default:
                                return Boolean.valueOf(!i13.U0());
                        }
                    }
                }, new Function0() { // from class: F.B
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i11) {
                            case 0:
                                fl.i iVar = i13.u;
                                if (iVar != null) {
                                    iVar.n(C0349o.f4715a);
                                }
                                return Unit.INSTANCE;
                            default:
                                return Boolean.valueOf(!i13.U0());
                        }
                    }
                }, new D9.i(i13, vVar, dVar, i11), null, 0), continuation);
                if (k12 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Object p11 = K0.c.p(a2, new T.b(i12, continuation2, new C0230c(1, (V.e) obj, V.e.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, 6)), continuation);
                if (p11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    p11 = Unit.INSTANCE;
                }
                if (p11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Object p12 = K0.c.p(a2, new X.a((X.b) obj, continuation2, i12), continuation);
                if (p12 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                Object K02 = ((M0.O) a2).K0(new T.b(i11, continuation2, (Function1) obj), continuation);
                if (K02 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object k13 = dl.J.k(new Li.b(a2, (P.i0) obj, continuation2, i11), continuation);
                if (k13 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    k13 = Unit.INSTANCE;
                }
                if (k13 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
