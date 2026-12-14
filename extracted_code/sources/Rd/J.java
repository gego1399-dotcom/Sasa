package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public String f13984a;

    /* renamed from: b, reason: collision with root package name */
    public String f13985b;

    /* renamed from: c, reason: collision with root package name */
    public String f13986c;

    /* renamed from: d, reason: collision with root package name */
    public long f13987d;

    /* renamed from: e, reason: collision with root package name */
    public Long f13988e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13989f;

    /* renamed from: g, reason: collision with root package name */
    public B0 f13990g;

    /* renamed from: h, reason: collision with root package name */
    public S0 f13991h;

    /* renamed from: i, reason: collision with root package name */
    public R0 f13992i;

    /* renamed from: j, reason: collision with root package name */
    public C0 f13993j;

    /* renamed from: k, reason: collision with root package name */
    public List f13994k;

    /* renamed from: l, reason: collision with root package name */
    public int f13995l;
    public byte m;

    public final K a() {
        String str;
        String str2;
        B0 b0;
        if (this.m == 7 && (str = this.f13984a) != null && (str2 = this.f13985b) != null && (b0 = this.f13990g) != null) {
            return new K(str, str2, this.f13986c, this.f13987d, this.f13988e, this.f13989f, b0, this.f13991h, this.f13992i, this.f13993j, this.f13994k, this.f13995l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f13984a == null) {
            sb2.append(" generator");
        }
        if (this.f13985b == null) {
            sb2.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb2.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb2.append(" crashed");
        }
        if (this.f13990g == null) {
            sb2.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb2.append(" generatorType");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }
}
