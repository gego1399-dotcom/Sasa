package V2;

import C2.P;

/* loaded from: classes3.dex */
public final class y implements G2.k {

    /* renamed from: a, reason: collision with root package name */
    public final m f16542a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16543b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16544c;

    /* renamed from: d, reason: collision with root package name */
    public long f16545d;

    /* renamed from: e, reason: collision with root package name */
    public int f16546e;

    public y(m mVar, long j10, int i10, long j11, int i11) {
        this.f16542a = mVar;
        this.f16543b = j10;
        this.f16544c = i10;
        this.f16545d = j11;
        this.f16546e = i11;
    }

    public final float a() {
        long j10 = this.f16543b;
        if (j10 != -1 && j10 != 0) {
            return P.U(this.f16545d, j10);
        }
        int i10 = this.f16544c;
        if (i10 != 0) {
            return P.U(this.f16546e, i10);
        }
        return -1.0f;
    }

    @Override // G2.k
    public final void b(long j10, long j11, long j12) {
        long j13 = this.f16545d + j12;
        this.f16545d = j13;
        this.f16542a.b(this.f16543b, j13, a());
    }
}
