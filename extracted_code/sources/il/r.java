package il;

import dl.AbstractC3030a;
import dl.AbstractC3072y;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public class r extends AbstractC3030a implements Cj.d {

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f47251d;

    public r(Aj.k kVar, Continuation continuation) {
        super(kVar, true, true);
        this.f47251d = continuation;
    }

    @Override // dl.w0
    public final boolean T() {
        return true;
    }

    @Override // Cj.d
    public final Cj.d getCallerFrame() {
        Continuation continuation = this.f47251d;
        if (continuation instanceof Cj.d) {
            return (Cj.d) continuation;
        }
        return null;
    }

    public void k0() {
    }

    @Override // dl.w0
    public void y(Object obj) {
        h.f(AbstractC3072y.a(obj), Bj.g.intercepted(this.f47251d));
    }

    @Override // dl.w0
    public void z(Object obj) {
        this.f47251d.resumeWith(AbstractC3072y.a(obj));
    }
}
