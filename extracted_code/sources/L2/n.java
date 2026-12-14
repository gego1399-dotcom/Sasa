package L2;

import C2.P;
import c3.e0;
import ud.C4922b;

/* loaded from: classes3.dex */
public final class n implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.common.b f9640a;

    /* renamed from: c, reason: collision with root package name */
    public long[] f9642c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9643d;

    /* renamed from: e, reason: collision with root package name */
    public M2.g f9644e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9645f;

    /* renamed from: g, reason: collision with root package name */
    public int f9646g;

    /* renamed from: b, reason: collision with root package name */
    public final C4922b f9641b = new C4922b();

    /* renamed from: h, reason: collision with root package name */
    public long f9647h = -9223372036854775807L;

    public n(M2.g gVar, androidx.media3.common.b bVar, boolean z5) {
        this.f9640a = bVar;
        this.f9644e = gVar;
        this.f9642c = gVar.f10091b;
        b(gVar, z5);
    }

    @Override // c3.e0
    public final void a() {
    }

    public final void b(M2.g gVar, boolean z5) {
        int i10 = this.f9646g;
        long j10 = -9223372036854775807L;
        long j11 = i10 == 0 ? -9223372036854775807L : this.f9642c[i10 - 1];
        this.f9643d = z5;
        this.f9644e = gVar;
        long[] jArr = gVar.f10091b;
        this.f9642c = jArr;
        long j12 = this.f9647h;
        if (j12 == -9223372036854775807L) {
            if (j11 != -9223372036854775807L) {
                this.f9646g = P.b(jArr, j11, false);
            }
        } else {
            int b7 = P.b(jArr, j12, true);
            this.f9646g = b7;
            if (this.f9643d && b7 == this.f9642c.length) {
                j10 = j12;
            }
            this.f9647h = j10;
        }
    }

    @Override // c3.e0
    public final boolean isReady() {
        return true;
    }

    @Override // c3.e0
    public final int m(long j10) {
        int max = Math.max(this.f9646g, P.b(this.f9642c, j10, true));
        int i10 = max - this.f9646g;
        this.f9646g = max;
        return i10;
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        int i11 = this.f9646g;
        boolean z5 = i11 == this.f9642c.length;
        if (z5 && !this.f9643d) {
            fVar.f5727a = 4;
            return -4;
        }
        if ((i10 & 2) != 0 || !this.f9645f) {
            bVar.f49153c = this.f9640a;
            this.f9645f = true;
            return -5;
        }
        if (z5) {
            return -3;
        }
        if ((i10 & 1) == 0) {
            this.f9646g = i11 + 1;
        }
        if ((i10 & 4) == 0) {
            byte[] b7 = this.f9641b.b(this.f9644e.f10090a[i11]);
            fVar.m(b7.length);
            fVar.f6104d.put(b7);
        }
        fVar.f6106f = this.f9642c[i11];
        fVar.f5727a = 1;
        return -4;
    }
}
