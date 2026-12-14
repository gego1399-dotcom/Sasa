package He;

/* loaded from: classes.dex */
public final class L implements Je.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6342a;

    /* renamed from: b, reason: collision with root package name */
    public final Je.d f6343b;

    public /* synthetic */ L(Je.d dVar, int i10) {
        this.f6342a = i10;
        this.f6343b = dVar;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f6342a) {
            case 0:
                return new K((W) this.f6343b.get());
            default:
                return new Z((f0) this.f6343b.get());
        }
    }
}
