package q3;

import A.B;
import D2.r;
import j0.f;
import ji.y;
import k3.C4013d;
import k3.F;
import z2.C5387m;
import z2.E;

/* renamed from: q3.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4642e extends y {

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f54291c;

    /* renamed from: d, reason: collision with root package name */
    public final C2.y f54292d;

    /* renamed from: e, reason: collision with root package name */
    public int f54293e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f54294f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f54295g;

    /* renamed from: h, reason: collision with root package name */
    public int f54296h;

    public C4642e(F f6) {
        super(f6);
        this.f54291c = new C2.y(r.f3226a);
        this.f54292d = new C2.y(4);
    }

    public final boolean C(C2.y yVar) {
        int z5 = yVar.z();
        int i10 = (z5 >> 4) & 15;
        int i11 = z5 & 15;
        if (i11 != 7) {
            throw new C4641d(f.f(i11, "Video format not supported: "));
        }
        this.f54296h = i10;
        return i10 != 5;
    }

    public final boolean D(long j10, C2.y yVar) {
        F f6 = (F) this.f50144b;
        int z5 = yVar.z();
        yVar.f(3);
        byte[] bArr = yVar.f2399a;
        int i10 = yVar.f2400b;
        int i11 = i10 + 1;
        yVar.f2400b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        yVar.f2400b = i10 + 2;
        int i13 = ((bArr[i11] & 255) << 8) | i12;
        yVar.f2400b = i10 + 3;
        long j11 = (((bArr[r7] & 255) | i13) * 1000) + j10;
        if (z5 == 0 && !this.f54294f) {
            byte[] bArr2 = new byte[yVar.a()];
            C2.y yVar2 = new C2.y(bArr2);
            yVar.k(0, yVar.a(), bArr2);
            C4013d a2 = C4013d.a(yVar2);
            this.f54293e = a2.f50434b;
            C5387m c5387m = new C5387m();
            c5387m.f58926l = E.p("video/x-flv");
            c5387m.m = E.p("video/avc");
            c5387m.f58924j = a2.f50444l;
            c5387m.f58932t = a2.f50435c;
            c5387m.u = a2.f50436d;
            c5387m.f58937z = a2.f50443k;
            c5387m.f58928p = a2.f50433a;
            B.A(c5387m, f6);
            this.f54294f = true;
            return false;
        }
        if (z5 == 1 && this.f54294f) {
            int i14 = this.f54296h == 1 ? 1 : 0;
            if (this.f54295g || i14 != 0) {
                C2.y yVar3 = this.f54292d;
                byte[] bArr3 = yVar3.f2399a;
                bArr3[0] = 0;
                bArr3[1] = 0;
                bArr3[2] = 0;
                int i15 = 4 - this.f54293e;
                int i16 = 0;
                while (yVar.a() > 0) {
                    yVar.k(i15, this.f54293e, yVar3.f2399a);
                    yVar3.M(0);
                    int D10 = yVar3.D();
                    C2.y yVar4 = this.f54291c;
                    yVar4.M(0);
                    f6.c(4, yVar4);
                    f6.c(D10, yVar);
                    i16 = i16 + 4 + D10;
                }
                ((F) this.f50144b).d(j11, i14, i16, 0, null);
                this.f54295g = true;
                return true;
            }
        }
        return false;
    }
}
