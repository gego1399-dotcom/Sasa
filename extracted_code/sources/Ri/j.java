package ri;

import Rd.A0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;

/* loaded from: classes4.dex */
public final class j implements Aj.i {

    /* renamed from: b, reason: collision with root package name */
    public static final C4430a f54637b = new C4430a(28);

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f54638a;

    public j(Aj.k callContext) {
        Intrinsics.d(callContext, "callContext");
        this.f54638a = callContext;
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
        return f54637b;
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
