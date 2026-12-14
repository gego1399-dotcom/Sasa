package Rd;

/* loaded from: classes3.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public String f14087a;

    /* renamed from: b, reason: collision with root package name */
    public String f14088b;

    /* renamed from: c, reason: collision with root package name */
    public long f14089c;

    /* renamed from: d, reason: collision with root package name */
    public byte f14090d;

    public final C0790a0 a() {
        String str;
        String str2;
        if (this.f14090d == 1 && (str = this.f14087a) != null && (str2 = this.f14088b) != null) {
            return new C0790a0(str, this.f14089c, str2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f14087a == null) {
            sb2.append(" name");
        }
        if (this.f14088b == null) {
            sb2.append(" code");
        }
        if ((1 & this.f14090d) == 0) {
            sb2.append(" address");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(long j10) {
        this.f14089c = j10;
        this.f14090d = (byte) (this.f14090d | 1);
    }

    public final void c(String str) {
        if (str == null) {
            throw new NullPointerException("Null code");
        }
        this.f14088b = str;
    }

    public final void d(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f14087a = str;
    }
}
