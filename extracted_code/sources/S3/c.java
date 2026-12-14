package S3;

import C2.P;
import java.math.RoundingMode;
import k3.F;
import k3.o;
import k3.p;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final p f14968a;

    /* renamed from: b, reason: collision with root package name */
    public final F f14969b;

    /* renamed from: c, reason: collision with root package name */
    public final e f14970c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.common.b f14971d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14972e;

    /* renamed from: f, reason: collision with root package name */
    public long f14973f;

    /* renamed from: g, reason: collision with root package name */
    public int f14974g;

    /* renamed from: h, reason: collision with root package name */
    public long f14975h;

    public c(p pVar, F f6, e eVar, String str, int i10) {
        this.f14968a = pVar;
        this.f14969b = f6;
        this.f14970c = eVar;
        int i11 = eVar.f14984b;
        int i12 = eVar.f14985c;
        int i13 = (eVar.f14987e * i11) / 8;
        int i14 = eVar.f14986d;
        if (i14 != i13) {
            throw z2.F.a(null, "Expected block size: " + i13 + "; got: " + i14);
        }
        int i15 = i12 * i13;
        int i16 = i15 * 8;
        int max = Math.max(i13, i15 / 10);
        this.f14972e = max;
        C5387m c5387m = new C5387m();
        c5387m.f58926l = E.p("audio/wav");
        c5387m.m = E.p(str);
        c5387m.f58922h = i16;
        c5387m.f58923i = i16;
        c5387m.n = max;
        c5387m.f58905E = i11;
        c5387m.f58906F = i12;
        c5387m.f58907G = i10;
        this.f14971d = new androidx.media3.common.b(c5387m);
    }

    @Override // S3.b
    public final void a(int i10, long j10) {
        h hVar = new h(this.f14970c, 1, i10, j10);
        this.f14968a.q(hVar);
        androidx.media3.common.b bVar = this.f14971d;
        F f6 = this.f14969b;
        f6.b(bVar);
        f6.e(hVar.f14997e);
    }

    @Override // S3.b
    public final void b(long j10) {
        this.f14973f = j10;
        this.f14974g = 0;
        this.f14975h = 0L;
    }

    @Override // S3.b
    public final boolean c(o oVar, long j10) {
        int i10;
        int i11;
        long j11 = j10;
        while (j11 > 0 && (i10 = this.f14974g) < (i11 = this.f14972e)) {
            int a2 = this.f14969b.a(oVar, (int) Math.min(i11 - i10, j11), true);
            if (a2 == -1) {
                j11 = 0;
            } else {
                this.f14974g += a2;
                j11 -= a2;
            }
        }
        e eVar = this.f14970c;
        int i12 = eVar.f14986d;
        int i13 = this.f14974g / i12;
        if (i13 > 0) {
            long j12 = this.f14973f;
            long j13 = this.f14975h;
            long j14 = eVar.f14985c;
            String str = P.f2293a;
            long Z10 = j12 + P.Z(j13, 1000000L, j14, RoundingMode.DOWN);
            int i14 = i13 * i12;
            int i15 = this.f14974g - i14;
            this.f14969b.d(Z10, 1, i14, i15, null);
            this.f14975h += i13;
            this.f14974g = i15;
        }
        return j11 <= 0;
    }
}
