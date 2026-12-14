package af;

/* renamed from: af.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1151a {

    /* renamed from: a, reason: collision with root package name */
    public final double f19934a;

    /* renamed from: b, reason: collision with root package name */
    public final double f19935b;

    /* renamed from: c, reason: collision with root package name */
    public final double f19936c;

    /* renamed from: d, reason: collision with root package name */
    public final double f19937d;

    /* renamed from: e, reason: collision with root package name */
    public final double f19938e;

    /* renamed from: f, reason: collision with root package name */
    public final double f19939f;

    public C1151a(double d7, double d8, double d10, double d11) {
        this.f19934a = d7;
        this.f19935b = d8;
        this.f19936c = d10;
        this.f19937d = d11;
        double d12 = d7 + d8;
        double d13 = 2;
        this.f19938e = d12 / d13;
        this.f19939f = (d10 + d11) / d13;
    }

    public final boolean a(double d7, double d8) {
        return this.f19934a <= d7 && d7 <= this.f19935b && this.f19936c <= d8 && d8 <= this.f19937d;
    }

    public final boolean b(C1151a c1151a) {
        return c1151a.f19934a < this.f19935b && this.f19934a < c1151a.f19935b && c1151a.f19936c < this.f19937d && this.f19936c < c1151a.f19937d;
    }
}
