package dl;

import jl.AbstractC3995a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class x0 extends N {

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f43046d;

    public x0(Aj.k kVar, Function2 function2) {
        super(kVar, true, false);
        this.f43046d = Bj.g.createCoroutineUnintercepted(function2, this, this);
    }

    @Override // dl.w0
    public final void b0() {
        AbstractC3995a.b(this.f43046d, this);
    }
}
