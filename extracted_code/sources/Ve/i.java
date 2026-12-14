package ve;

/* loaded from: classes3.dex */
public final class i implements se.g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f56836a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f56837b = false;

    /* renamed from: c, reason: collision with root package name */
    public se.c f56838c;

    /* renamed from: d, reason: collision with root package name */
    public final g f56839d;

    public i(g gVar) {
        this.f56839d = gVar;
    }

    @Override // se.g
    public final se.g a(String str) {
        if (this.f56836a) {
            throw new se.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f56836a = true;
        this.f56839d.h(this.f56838c, str, this.f56837b);
        return this;
    }

    @Override // se.g
    public final se.g g(boolean z5) {
        if (this.f56836a) {
            throw new se.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f56836a = true;
        this.f56839d.g(this.f56838c, z5 ? 1 : 0, this.f56837b);
        return this;
    }
}
