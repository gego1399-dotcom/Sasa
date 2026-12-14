package k3;

import C2.P;

/* renamed from: k3.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4015f {

    /* renamed from: a, reason: collision with root package name */
    public final long f50451a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50452b;

    /* renamed from: c, reason: collision with root package name */
    public final long f50453c;

    /* renamed from: d, reason: collision with root package name */
    public long f50454d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f50455e;

    /* renamed from: f, reason: collision with root package name */
    public long f50456f;

    /* renamed from: g, reason: collision with root package name */
    public long f50457g;

    /* renamed from: h, reason: collision with root package name */
    public long f50458h;

    public C4015f(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f50451a = j10;
        this.f50452b = j11;
        this.f50455e = j12;
        this.f50456f = j13;
        this.f50457g = j14;
        this.f50453c = j15;
        this.f50458h = a(j11, 0L, j12, j13, j14, j15);
    }

    public static long a(long j10, long j11, long j12, long j13, long j14, long j15) {
        if (j13 + 1 >= j14 || j11 + 1 >= j12) {
            return j13;
        }
        long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
        return P.k(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
    }
}
