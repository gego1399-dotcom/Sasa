package Rd;

/* renamed from: Rd.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0804h0 {

    /* renamed from: a, reason: collision with root package name */
    public Double f14165a;

    /* renamed from: b, reason: collision with root package name */
    public int f14166b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14167c;

    /* renamed from: d, reason: collision with root package name */
    public int f14168d;

    /* renamed from: e, reason: collision with root package name */
    public long f14169e;

    /* renamed from: f, reason: collision with root package name */
    public long f14170f;

    /* renamed from: g, reason: collision with root package name */
    public byte f14171g;

    public final C0806i0 a() {
        if (this.f14171g == 31) {
            return new C0806i0(this.f14165a, this.f14166b, this.f14167c, this.f14168d, this.f14169e, this.f14170f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f14171g & 1) == 0) {
            sb2.append(" batteryVelocity");
        }
        if ((this.f14171g & 2) == 0) {
            sb2.append(" proximityOn");
        }
        if ((this.f14171g & 4) == 0) {
            sb2.append(" orientation");
        }
        if ((this.f14171g & 8) == 0) {
            sb2.append(" ramUsed");
        }
        if ((this.f14171g & 16) == 0) {
            sb2.append(" diskUsed");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(Double d7) {
        this.f14165a = d7;
    }

    public final void c(int i10) {
        this.f14166b = i10;
        this.f14171g = (byte) (this.f14171g | 1);
    }

    public final void d(long j10) {
        this.f14170f = j10;
        this.f14171g = (byte) (this.f14171g | 16);
    }

    public final void e(int i10) {
        this.f14168d = i10;
        this.f14171g = (byte) (this.f14171g | 4);
    }

    public final void f(boolean z5) {
        this.f14167c = z5;
        this.f14171g = (byte) (this.f14171g | 2);
    }

    public final void g(long j10) {
        this.f14169e = j10;
        this.f14171g = (byte) (this.f14171g | 8);
    }
}
