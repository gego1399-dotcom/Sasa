package A0;

import A.C0038g;
import Q0.b0;
import S0.D0;
import a1.InterfaceC1098A;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

/* renamed from: A0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0072p extends AbstractC4836q implements S0.C, D0 {

    /* renamed from: o, reason: collision with root package name */
    public Function1 f317o;

    public C0072p(Function1 function1) {
        this.f317o = function1;
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        b0 L10 = l10.L(j10);
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0038g(1, L10, this));
    }

    @Override // S0.D0
    public final boolean e() {
        return false;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f317o + ')';
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
