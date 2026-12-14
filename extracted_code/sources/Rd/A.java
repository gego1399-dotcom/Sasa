package Rd;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public String f13929a;

    /* renamed from: b, reason: collision with root package name */
    public String f13930b;

    /* renamed from: c, reason: collision with root package name */
    public int f13931c;

    /* renamed from: d, reason: collision with root package name */
    public String f13932d;

    /* renamed from: e, reason: collision with root package name */
    public String f13933e;

    /* renamed from: f, reason: collision with root package name */
    public String f13934f;

    /* renamed from: g, reason: collision with root package name */
    public String f13935g;

    /* renamed from: h, reason: collision with root package name */
    public String f13936h;

    /* renamed from: i, reason: collision with root package name */
    public String f13937i;

    /* renamed from: j, reason: collision with root package name */
    public T0 f13938j;

    /* renamed from: k, reason: collision with root package name */
    public z0 f13939k;

    /* renamed from: l, reason: collision with root package name */
    public w0 f13940l;
    public byte m;

    public final B a() {
        if (this.m == 1 && this.f13929a != null && this.f13930b != null && this.f13932d != null && this.f13936h != null && this.f13937i != null) {
            return new B(this.f13929a, this.f13930b, this.f13931c, this.f13932d, this.f13933e, this.f13934f, this.f13935g, this.f13936h, this.f13937i, this.f13938j, this.f13939k, this.f13940l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f13929a == null) {
            sb2.append(" sdkVersion");
        }
        if (this.f13930b == null) {
            sb2.append(" gmpAppId");
        }
        if ((1 & this.m) == 0) {
            sb2.append(" platform");
        }
        if (this.f13932d == null) {
            sb2.append(" installationUuid");
        }
        if (this.f13936h == null) {
            sb2.append(" buildVersion");
        }
        if (this.f13937i == null) {
            sb2.append(" displayVersion");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }
}
