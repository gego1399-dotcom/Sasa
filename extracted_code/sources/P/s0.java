package P;

import B.C0127b0;
import F.C0344l0;
import F.R0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s0 implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dl.G f11949a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f11950b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G.j f11951c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f11952d;

    public s0(dl.G g8, InterfaceC3475b0 interfaceC3475b0, G.j jVar, InterfaceC3475b0 interfaceC3475b02) {
        this.f11949a = g8;
        this.f11950b = interfaceC3475b0;
        this.f11951c = jVar;
        this.f11952d = interfaceC3475b02;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(M0.A a2, Continuation continuation) {
        r0 r0Var = new r0(this.f11949a, this.f11950b, this.f11951c, null);
        F.J j10 = new F.J(this.f11952d, 4);
        F.K k10 = R0.f4595a;
        Object k11 = dl.J.k(new C0127b0(a2, r0Var, j10, new C0344l0(a2), (Continuation) null), continuation);
        if (k11 != Bj.h.getCOROUTINE_SUSPENDED()) {
            k11 = Unit.INSTANCE;
        }
        return k11 == Bj.h.getCOROUTINE_SUSPENDED() ? k11 : Unit.INSTANCE;
    }
}
