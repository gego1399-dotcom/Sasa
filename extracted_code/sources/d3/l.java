package D3;

import C2.P;
import k3.x;
import k3.z;

/* loaded from: classes3.dex */
public final class l implements i {

    /* renamed from: a, reason: collision with root package name */
    public final long f3284a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3285b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3286c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3287d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3288e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3289f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f3290g;

    public l(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f3284a = j10;
        this.f3285b = i10;
        this.f3286c = j11;
        this.f3287d = i11;
        this.f3288e = j12;
        this.f3290g = jArr;
        this.f3289f = j12 != -1 ? j10 + j12 : -1L;
    }

    public static l h(k kVar, long j10) {
        long a2 = kVar.a();
        if (a2 == -9223372036854775807L) {
            return null;
        }
        Lh.d dVar = kVar.f3277a;
        return new l(j10, dVar.f9849c, a2, dVar.f9852f, kVar.f3279c, kVar.f3283g);
    }

    @Override // D3.i
    public final long a(long j10) {
        long j11 = j10 - this.f3284a;
        if (!e() || j11 <= this.f3285b) {
            return 0L;
        }
        long[] jArr = this.f3290g;
        jArr.getClass();
        double d7 = (j11 * 256.0d) / this.f3288e;
        int f6 = P.f(jArr, (long) d7, true);
        long j12 = this.f3286c;
        long j13 = (f6 * j12) / 100;
        long j14 = jArr[f6];
        int i10 = f6 + 1;
        long j15 = (j12 * i10) / 100;
        return Math.round((j14 == (f6 == 99 ? 256L : jArr[i10]) ? 0.0d : (d7 - j14) / (r0 - j14)) * (j15 - j13)) + j13;
    }

    @Override // k3.y
    public final x c(long j10) {
        double d7;
        double d8;
        boolean e10 = e();
        int i10 = this.f3285b;
        long j11 = this.f3284a;
        if (!e10) {
            z zVar = new z(0L, j11 + i10);
            return new x(zVar, zVar);
        }
        long k10 = P.k(j10, 0L, this.f3286c);
        double d10 = (k10 * 100.0d) / this.f3286c;
        double d11 = 0.0d;
        if (d10 <= 0.0d) {
            d7 = 256.0d;
        } else if (d10 >= 100.0d) {
            d7 = 256.0d;
            d11 = 256.0d;
        } else {
            int i11 = (int) d10;
            long[] jArr = this.f3290g;
            jArr.getClass();
            double d12 = jArr[i11];
            if (i11 == 99) {
                d7 = 256.0d;
                d8 = 256.0d;
            } else {
                d7 = 256.0d;
                d8 = jArr[i11 + 1];
            }
            d11 = ((d8 - d12) * (d10 - i11)) + d12;
        }
        long j12 = this.f3288e;
        z zVar2 = new z(k10, j11 + P.k(Math.round((d11 / d7) * j12), i10, j12 - 1));
        return new x(zVar2, zVar2);
    }

    @Override // D3.i
    public final long d() {
        return this.f3289f;
    }

    @Override // k3.y
    public final boolean e() {
        return this.f3290g != null;
    }

    @Override // D3.i
    public final int f() {
        return this.f3287d;
    }

    @Override // k3.y
    public final long g() {
        return this.f3286c;
    }
}
