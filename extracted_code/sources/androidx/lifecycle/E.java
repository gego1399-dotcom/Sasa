package androidx.lifecycle;

/* loaded from: classes3.dex */
public final class E extends F implements InterfaceC1347v {

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1349x f21656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ G f21657f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(G g8, InterfaceC1349x interfaceC1349x, K k10) {
        super(g8, k10);
        this.f21657f = g8;
        this.f21656e = interfaceC1349x;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        InterfaceC1349x interfaceC1349x2 = this.f21656e;
        EnumC1343q b7 = interfaceC1349x2.getLifecycle().b();
        if (b7 == EnumC1343q.f21740a) {
            this.f21657f.removeObserver(this.f21658a);
            return;
        }
        EnumC1343q enumC1343q = null;
        while (enumC1343q != b7) {
            b(e());
            enumC1343q = b7;
            b7 = interfaceC1349x2.getLifecycle().b();
        }
    }

    @Override // androidx.lifecycle.F
    public final void c() {
        this.f21656e.getLifecycle().c(this);
    }

    @Override // androidx.lifecycle.F
    public final boolean d(InterfaceC1349x interfaceC1349x) {
        return this.f21656e == interfaceC1349x;
    }

    @Override // androidx.lifecycle.F
    public final boolean e() {
        return this.f21656e.getLifecycle().b().compareTo(EnumC1343q.f21743d) >= 0;
    }
}
