package dl;

/* loaded from: classes.dex */
public final class O0 extends AbstractC3026C {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f42959b = 0;

    static {
        new O0();
    }

    @Override // dl.AbstractC3026C
    public final AbstractC3026C R(int i10) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        S0 s02 = (S0) kVar.get(S0.f42966b);
        if (s02 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        s02.f42967a = true;
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
