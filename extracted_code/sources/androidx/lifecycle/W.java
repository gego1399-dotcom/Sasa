package androidx.lifecycle;

/* loaded from: classes.dex */
public final class W implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f21693a;

    public W(a0 a0Var) {
        this.f21693a = a0Var;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        if (enumC1342p == EnumC1342p.ON_CREATE) {
            interfaceC1349x.getLifecycle().c(this);
            this.f21693a.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC1342p).toString());
        }
    }
}
