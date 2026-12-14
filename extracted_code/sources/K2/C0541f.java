package K2;

/* renamed from: K2.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0541f {

    /* renamed from: d, reason: collision with root package name */
    public static final C0541f f8987d = new E3.f().b();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8988a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8989b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8990c;

    public C0541f(E3.f fVar) {
        this.f8988a = fVar.f3796a;
        this.f8989b = fVar.f3797b;
        this.f8990c = fVar.f3798c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0541f.class != obj.getClass()) {
            return false;
        }
        C0541f c0541f = (C0541f) obj;
        return this.f8988a == c0541f.f8988a && this.f8989b == c0541f.f8989b && this.f8990c == c0541f.f8990c;
    }

    public final int hashCode() {
        return ((this.f8988a ? 1 : 0) << 2) + ((this.f8989b ? 1 : 0) << 1) + (this.f8990c ? 1 : 0);
    }
}
