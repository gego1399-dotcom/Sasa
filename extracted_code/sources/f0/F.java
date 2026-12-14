package f0;

import A.AbstractC0032a;
import B.E0;
import I.AbstractC0471n;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.O0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class F extends Lambda implements Kj.n {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f44284c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f44285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1.M f44286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f44287f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(E0 e02, long j10, d1.M m, Function2 function2) {
        super(3);
        this.f44284c = e02;
        this.f44285d = j10;
        this.f44286e = m;
        this.f44287f = function2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC4837r interfaceC4837r = (InterfaceC4837r) obj;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C3507s) interfaceC3500o).f(interfaceC4837r) ? 4 : 2;
        }
        if ((intValue & 19) == 18) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        O0 o02 = this.f44284c;
        boolean f6 = c3507s2.f(o02);
        Object K5 = c3507s2.K();
        if (f6 || K5 == C3498n.f45850a) {
            K5 = new com.shakebugs.shake.internal.D(22, o02);
            c3507s2.g0(K5);
        }
        InterfaceC4837r a2 = androidx.compose.ui.graphics.a.a(interfaceC4837r, (Function1) K5);
        Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, false);
        int hashCode = Long.hashCode(c3507s2.f45926T);
        InterfaceC3489i0 l10 = c3507s2.l();
        InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, a2);
        InterfaceC0877l.f14859d0.getClass();
        C0874j c0874j = C0876k.f14845b;
        c3507s2.Z();
        if (c3507s2.f45925S) {
            c3507s2.k(c0874j);
        } else {
            c3507s2.j0();
        }
        C3474b.q(c3507s2, d7, C0876k.f14849f);
        C3474b.q(c3507s2, l10, C0876k.f14848e);
        C0872i c0872i = C0876k.f14850g;
        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
            AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
        }
        C3474b.q(c3507s2, c2, C0876k.f14847d);
        K.b(this.f44285d, this.f44286e, this.f44287f, c3507s2, 0);
        c3507s2.p(true);
        return Unit.INSTANCE;
    }
}
