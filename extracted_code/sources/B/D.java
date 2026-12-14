package B;

/* loaded from: classes3.dex */
public final class D implements B {

    /* renamed from: a, reason: collision with root package name */
    public final int f970a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0171y f971b;

    /* renamed from: c, reason: collision with root package name */
    public final long f972c;

    /* renamed from: d, reason: collision with root package name */
    public final long f973d;

    public D(int i10, int i11, InterfaceC0171y interfaceC0171y) {
        this.f970a = i10;
        this.f971b = interfaceC0171y;
        this.f972c = i10 * 1000000;
        this.f973d = i11 * 1000000;
    }

    @Override // B.B
    public final float c(long j10, float f6, float f10, float f11) {
        long j11 = j10 - this.f973d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j12 = this.f972c;
        if (j11 > j12) {
            j11 = j12;
        }
        float a2 = this.f971b.a(this.f970a == 0 ? 1.0f : j11 / j12);
        return (f10 * a2) + ((1 - a2) * f6);
    }

    @Override // B.B
    public final float d(long j10, float f6, float f10, float f11) {
        long j11 = j10 - this.f973d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j12 = this.f972c;
        long j13 = j11 > j12 ? j12 : j11;
        if (j13 == 0) {
            return f11;
        }
        return (c(j13, f6, f10, f11) - c(j13 - 1000000, f6, f10, f11)) * 1000.0f;
    }

    @Override // B.B
    public final long e(float f6, float f10, float f11) {
        return this.f973d + this.f972c;
    }
}
