package He;

/* loaded from: classes.dex */
public final class X implements Je.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6372a;

    /* renamed from: b, reason: collision with root package name */
    public final Je.d f6373b;

    /* renamed from: c, reason: collision with root package name */
    public final Je.d f6374c;

    public /* synthetic */ X(Je.d dVar, Je.d dVar2, int i10) {
        this.f6372a = i10;
        this.f6373b = dVar;
        this.f6374c = dVar2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f6372a) {
            case 0:
                return new W((j0) this.f6373b.get(), (k0) this.f6374c.get());
            default:
                return new Ke.l((Ke.r) this.f6373b.get(), (Ke.r) this.f6374c.get());
        }
    }
}
