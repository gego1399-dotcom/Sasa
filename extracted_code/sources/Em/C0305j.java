package Em;

/* renamed from: Em.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0305j implements InterfaceC0304i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4448a;

    /* renamed from: b, reason: collision with root package name */
    public final C0307l f4449b;

    public /* synthetic */ C0305j(C0307l c0307l, int i10) {
        this.f4448a = i10;
        this.f4449b = c0307l;
    }

    @Override // Em.InterfaceC0304i
    public final void N(InterfaceC0301f interfaceC0301f, V v10) {
        switch (this.f4448a) {
            case 0:
                boolean b7 = v10.f4411a.b();
                C0307l c0307l = this.f4449b;
                if (!b7) {
                    c0307l.completeExceptionally(new r(v10));
                    break;
                } else {
                    c0307l.complete(v10.f4412b);
                    break;
                }
            default:
                this.f4449b.complete(v10);
                break;
        }
    }

    @Override // Em.InterfaceC0304i
    public final void T(InterfaceC0301f interfaceC0301f, Throwable th2) {
        switch (this.f4448a) {
            case 0:
                this.f4449b.completeExceptionally(th2);
                break;
            default:
                this.f4449b.completeExceptionally(th2);
                break;
        }
    }
}
