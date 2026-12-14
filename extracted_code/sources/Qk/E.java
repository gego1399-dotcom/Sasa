package Qk;

/* loaded from: classes4.dex */
public final class E extends r {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12980c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(F f6, int i10) {
        super(f6);
        this.f12980c = i10;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        switch (this.f12980c) {
            case 0:
                return new E(f6, 0);
            default:
                return new E(f6, 1);
        }
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    public final boolean y() {
        switch (this.f12980c) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
