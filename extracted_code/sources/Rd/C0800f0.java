package Rd;

/* renamed from: Rd.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0800f0 {

    /* renamed from: a, reason: collision with root package name */
    public String f14147a;

    /* renamed from: b, reason: collision with root package name */
    public int f14148b;

    /* renamed from: c, reason: collision with root package name */
    public int f14149c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14150d;

    /* renamed from: e, reason: collision with root package name */
    public byte f14151e;

    public final C0802g0 a() {
        String str;
        if (this.f14151e == 7 && (str = this.f14147a) != null) {
            return new C0802g0(str, this.f14148b, this.f14149c, this.f14150d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f14147a == null) {
            sb2.append(" processName");
        }
        if ((this.f14151e & 1) == 0) {
            sb2.append(" pid");
        }
        if ((this.f14151e & 2) == 0) {
            sb2.append(" importance");
        }
        if ((this.f14151e & 4) == 0) {
            sb2.append(" defaultProcess");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }
}
