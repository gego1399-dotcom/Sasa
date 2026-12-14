package dl;

import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class Q0 implements Aj.i, Aj.j {

    /* renamed from: a, reason: collision with root package name */
    public static final Q0 f42964a = new Q0();

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return Rd.A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return this;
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
