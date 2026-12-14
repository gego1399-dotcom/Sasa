package Rd;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public int f14014a;

    /* renamed from: b, reason: collision with root package name */
    public String f14015b;

    /* renamed from: c, reason: collision with root package name */
    public int f14016c;

    /* renamed from: d, reason: collision with root package name */
    public long f14017d;

    /* renamed from: e, reason: collision with root package name */
    public long f14018e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14019f;

    /* renamed from: g, reason: collision with root package name */
    public int f14020g;

    /* renamed from: h, reason: collision with root package name */
    public String f14021h;

    /* renamed from: i, reason: collision with root package name */
    public String f14022i;

    /* renamed from: j, reason: collision with root package name */
    public byte f14023j;

    public final O a() {
        String str;
        String str2;
        String str3;
        if (this.f14023j == 63 && (str = this.f14015b) != null && (str2 = this.f14021h) != null && (str3 = this.f14022i) != null) {
            return new O(this.f14014a, str, this.f14016c, this.f14017d, this.f14018e, this.f14019f, this.f14020g, str2, str3);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f14023j & 1) == 0) {
            sb2.append(" arch");
        }
        if (this.f14015b == null) {
            sb2.append(" model");
        }
        if ((this.f14023j & 2) == 0) {
            sb2.append(" cores");
        }
        if ((this.f14023j & 4) == 0) {
            sb2.append(" ram");
        }
        if ((this.f14023j & 8) == 0) {
            sb2.append(" diskSpace");
        }
        if ((this.f14023j & 16) == 0) {
            sb2.append(" simulator");
        }
        if ((this.f14023j & 32) == 0) {
            sb2.append(" state");
        }
        if (this.f14021h == null) {
            sb2.append(" manufacturer");
        }
        if (this.f14022i == null) {
            sb2.append(" modelClass");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }
}
