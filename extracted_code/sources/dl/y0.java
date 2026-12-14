package dl;

import jl.AbstractC3995a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class y0 extends E0 {

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f43047d;

    public y0(Aj.k kVar, Function2 function2) {
        super(kVar, true, false);
        this.f43047d = Bj.g.createCoroutineUnintercepted(function2, this, this);
    }

    @Override // dl.w0
    public final void b0() {
        AbstractC3995a.b(this.f43047d, this);
    }
}
