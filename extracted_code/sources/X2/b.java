package X2;

import C2.P;
import C2.x;
import C2.y;
import W2.l;
import k3.AbstractC4011b;
import k3.F;
import k3.p;

/* loaded from: classes3.dex */
public final class b implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18161a;

    /* renamed from: c, reason: collision with root package name */
    public F f18163c;

    /* renamed from: d, reason: collision with root package name */
    public int f18164d;

    /* renamed from: f, reason: collision with root package name */
    public long f18166f;

    /* renamed from: g, reason: collision with root package name */
    public long f18167g;

    /* renamed from: b, reason: collision with root package name */
    public final x f18162b = new x();

    /* renamed from: e, reason: collision with root package name */
    public long f18165e = -9223372036854775807L;

    public b(l lVar) {
        this.f18161a = lVar;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18165e = j10;
        this.f18167g = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 1);
        this.f18163c = B10;
        B10.b(this.f18161a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        int z6 = yVar.z() & 3;
        int z10 = yVar.z() & 255;
        long O6 = kc.d.O(this.f18161a.f17374b, this.f18167g, j10, this.f18165e);
        if (z6 != 0) {
            if (z6 == 1 || z6 == 2) {
                int i11 = this.f18164d;
                if (i11 > 0) {
                    F f6 = this.f18163c;
                    String str = P.f2293a;
                    f6.d(this.f18166f, 1, i11, 0, null);
                    this.f18164d = 0;
                }
            } else if (z6 != 3) {
                throw new IllegalArgumentException(String.valueOf(z6));
            }
            int a2 = yVar.a();
            F f10 = this.f18163c;
            f10.getClass();
            f10.c(a2, yVar);
            int i12 = this.f18164d + a2;
            this.f18164d = i12;
            this.f18166f = O6;
            if (z5 && z6 == 3) {
                F f11 = this.f18163c;
                String str2 = P.f2293a;
                f11.d(O6, 1, i12, 0, null);
                this.f18164d = 0;
                return;
            }
            return;
        }
        int i13 = this.f18164d;
        if (i13 > 0) {
            F f12 = this.f18163c;
            String str3 = P.f2293a;
            f12.d(this.f18166f, 1, i13, 0, null);
            this.f18164d = 0;
        }
        if (z10 == 1) {
            int a10 = yVar.a();
            F f13 = this.f18163c;
            f13.getClass();
            f13.c(a10, yVar);
            F f14 = this.f18163c;
            String str4 = P.f2293a;
            f14.d(O6, 1, a10, 0, null);
            return;
        }
        byte[] bArr = yVar.f2399a;
        x xVar = this.f18162b;
        xVar.getClass();
        xVar.o(bArr.length, bArr);
        xVar.u(2);
        long j11 = O6;
        for (int i14 = 0; i14 < z10; i14++) {
            S3.e w6 = AbstractC4011b.w(xVar);
            int i15 = w6.f14985c;
            F f15 = this.f18163c;
            f15.getClass();
            f15.c(i15, yVar);
            F f16 = this.f18163c;
            String str5 = P.f2293a;
            f16.d(j11, 1, w6.f14985c, 0, null);
            j11 += (w6.f14986d / w6.f14983a) * 1000000;
            xVar.u(i15);
        }
    }

    @Override // X2.i
    public final void d(long j10) {
        P4.y.x(this.f18165e == -9223372036854775807L);
        this.f18165e = j10;
    }
}
