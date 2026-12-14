package T0;

import kotlin.jvm.functions.Function2;
import t0.InterfaceC4839t;

/* loaded from: classes3.dex */
public final class J0 implements InterfaceC4839t {

    /* renamed from: a, reason: collision with root package name */
    public final h0.C0 f15258a = androidx.compose.runtime.d.f(1.0f);

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return Rd.A0.u(this, jVar);
    }

    @Override // t0.InterfaceC4839t
    public final float h() {
        return this.f15258a.e();
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return Rd.A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return Rd.A0.L(this, kVar);
    }
}
