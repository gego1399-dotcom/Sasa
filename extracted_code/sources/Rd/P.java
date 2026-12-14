package Rd;

/* loaded from: classes3.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public long f14033a;

    /* renamed from: b, reason: collision with root package name */
    public String f14034b;

    /* renamed from: c, reason: collision with root package name */
    public K0 f14035c;

    /* renamed from: d, reason: collision with root package name */
    public L0 f14036d;

    /* renamed from: e, reason: collision with root package name */
    public M0 f14037e;

    /* renamed from: f, reason: collision with root package name */
    public P0 f14038f;

    /* renamed from: g, reason: collision with root package name */
    public byte f14039g;

    public P() {
    }

    public final Q a() {
        String str;
        K0 k02;
        L0 l02;
        if (this.f14039g == 1 && (str = this.f14034b) != null && (k02 = this.f14035c) != null && (l02 = this.f14036d) != null) {
            return new Q(this.f14033a, str, k02, l02, this.f14037e, this.f14038f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((1 & this.f14039g) == 0) {
            sb2.append(" timestamp");
        }
        if (this.f14034b == null) {
            sb2.append(" type");
        }
        if (this.f14035c == null) {
            sb2.append(" app");
        }
        if (this.f14036d == null) {
            sb2.append(" device");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(T t9) {
        this.f14035c = t9;
    }

    public final void c(C0806i0 c0806i0) {
        this.f14036d = c0806i0;
    }

    public final void d(C0808j0 c0808j0) {
        this.f14037e = c0808j0;
    }

    public final void e(C0816n0 c0816n0) {
        this.f14038f = c0816n0;
    }

    public final void f(long j10) {
        this.f14033a = j10;
        this.f14039g = (byte) (this.f14039g | 1);
    }

    public final void g(String str) {
        if (str == null) {
            throw new NullPointerException("Null type");
        }
        this.f14034b = str;
    }

    public P(Q q5) {
        this.f14033a = q5.f14040a;
        this.f14034b = q5.f14041b;
        this.f14035c = q5.f14042c;
        this.f14036d = q5.f14043d;
        this.f14037e = q5.f14044e;
        this.f14038f = q5.f14045f;
        this.f14039g = (byte) 1;
    }
}
