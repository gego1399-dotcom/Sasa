package Rd;

/* renamed from: Rd.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0810k0 {

    /* renamed from: a, reason: collision with root package name */
    public C0814m0 f14209a;

    /* renamed from: b, reason: collision with root package name */
    public String f14210b;

    /* renamed from: c, reason: collision with root package name */
    public String f14211c;

    /* renamed from: d, reason: collision with root package name */
    public long f14212d;

    /* renamed from: e, reason: collision with root package name */
    public byte f14213e;

    public final C0812l0 a() {
        C0814m0 c0814m0;
        String str;
        String str2;
        if (this.f14213e == 1 && (c0814m0 = this.f14209a) != null && (str = this.f14210b) != null && (str2 = this.f14211c) != null) {
            return new C0812l0(c0814m0, str, str2, this.f14212d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f14209a == null) {
            sb2.append(" rolloutVariant");
        }
        if (this.f14210b == null) {
            sb2.append(" parameterKey");
        }
        if (this.f14211c == null) {
            sb2.append(" parameterValue");
        }
        if ((1 & this.f14213e) == 0) {
            sb2.append(" templateVersion");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f14210b = str;
    }

    public final void c(String str) {
        if (str == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f14211c = str;
    }

    public final void d(long j10) {
        this.f14212d = j10;
        this.f14213e = (byte) (this.f14213e | 1);
    }
}
