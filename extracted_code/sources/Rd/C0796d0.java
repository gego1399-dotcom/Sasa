package Rd;

/* renamed from: Rd.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0796d0 {

    /* renamed from: a, reason: collision with root package name */
    public long f14130a;

    /* renamed from: b, reason: collision with root package name */
    public String f14131b;

    /* renamed from: c, reason: collision with root package name */
    public String f14132c;

    /* renamed from: d, reason: collision with root package name */
    public long f14133d;

    /* renamed from: e, reason: collision with root package name */
    public int f14134e;

    /* renamed from: f, reason: collision with root package name */
    public byte f14135f;

    public final C0798e0 a() {
        String str;
        if (this.f14135f == 7 && (str = this.f14131b) != null) {
            return new C0798e0(this.f14130a, this.f14133d, str, this.f14132c, this.f14134e);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f14135f & 1) == 0) {
            sb2.append(" pc");
        }
        if (this.f14131b == null) {
            sb2.append(" symbol");
        }
        if ((this.f14135f & 2) == 0) {
            sb2.append(" offset");
        }
        if ((this.f14135f & 4) == 0) {
            sb2.append(" importance");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(String str) {
        this.f14132c = str;
    }

    public final void c(int i10) {
        this.f14134e = i10;
        this.f14135f = (byte) (this.f14135f | 4);
    }

    public final void d(long j10) {
        this.f14133d = j10;
        this.f14135f = (byte) (this.f14135f | 2);
    }

    public final void e(long j10) {
        this.f14130a = j10;
        this.f14135f = (byte) (this.f14135f | 1);
    }

    public final void f(String str) {
        if (str == null) {
            throw new NullPointerException("Null symbol");
        }
        this.f14131b = str;
    }
}
