package i4;

import Rd.A0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class r implements Aj.i {

    /* renamed from: b, reason: collision with root package name */
    public static final W4.f f46913b = new W4.f(14);

    /* renamed from: a, reason: collision with root package name */
    public final C3697p f46914a;

    public r(C3697p c3697p) {
        this.f46914a = c3697p;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return f46913b;
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return A0.L(this, kVar);
    }
}
