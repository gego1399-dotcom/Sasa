package Rd;

/* loaded from: classes3.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public long f14067a;

    /* renamed from: b, reason: collision with root package name */
    public long f14068b;

    /* renamed from: c, reason: collision with root package name */
    public String f14069c;

    /* renamed from: d, reason: collision with root package name */
    public String f14070d;

    /* renamed from: e, reason: collision with root package name */
    public byte f14071e;

    public final W a() {
        String str;
        if (this.f14071e == 3 && (str = this.f14069c) != null) {
            return new W(this.f14067a, this.f14068b, str, this.f14070d);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f14071e & 1) == 0) {
            sb2.append(" baseAddress");
        }
        if ((this.f14071e & 2) == 0) {
            sb2.append(" size");
        }
        if (this.f14069c == null) {
            sb2.append(" name");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(long j10) {
        this.f14067a = j10;
        this.f14071e = (byte) (this.f14071e | 1);
    }

    public final void c(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f14069c = str;
    }

    public final void d(long j10) {
        this.f14068b = j10;
        this.f14071e = (byte) (this.f14071e | 2);
    }

    public final void e(String str) {
        this.f14070d = str;
    }
}
