package R3;

import C2.M;
import C2.P;

/* loaded from: classes.dex */
public final class C implements G {

    /* renamed from: a, reason: collision with root package name */
    public final B f13442a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.y f13443b = new C2.y(32);

    /* renamed from: c, reason: collision with root package name */
    public int f13444c;

    /* renamed from: d, reason: collision with root package name */
    public int f13445d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13446e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13447f;

    public C(B b7) {
        this.f13442a = b7;
    }

    @Override // R3.G
    public final void a(int i10, C2.y yVar) {
        boolean z5 = (i10 & 1) != 0;
        int z6 = z5 ? yVar.f2400b + yVar.z() : -1;
        if (this.f13447f) {
            if (!z5) {
                return;
            }
            this.f13447f = false;
            yVar.M(z6);
            this.f13445d = 0;
        }
        while (yVar.a() > 0) {
            int i11 = this.f13445d;
            C2.y yVar2 = this.f13443b;
            if (i11 < 3) {
                if (i11 == 0) {
                    int z10 = yVar.z();
                    yVar.M(yVar.f2400b - 1);
                    if (z10 == 255) {
                        this.f13447f = true;
                        return;
                    }
                }
                int min = Math.min(yVar.a(), 3 - this.f13445d);
                yVar.k(this.f13445d, min, yVar2.f2399a);
                int i12 = this.f13445d + min;
                this.f13445d = i12;
                if (i12 == 3) {
                    yVar2.M(0);
                    yVar2.L(3);
                    yVar2.N(1);
                    int z11 = yVar2.z();
                    int z12 = yVar2.z();
                    this.f13446e = (z11 & 128) != 0;
                    int i13 = (((z11 & 15) << 8) | z12) + 3;
                    this.f13444c = i13;
                    byte[] bArr = yVar2.f2399a;
                    if (bArr.length < i13) {
                        yVar2.c(Math.min(4098, Math.max(i13, bArr.length * 2)));
                    }
                }
            } else {
                int min2 = Math.min(yVar.a(), this.f13444c - this.f13445d);
                yVar.k(this.f13445d, min2, yVar2.f2399a);
                int i14 = this.f13445d + min2;
                this.f13445d = i14;
                int i15 = this.f13444c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f13446e) {
                        yVar2.L(i15);
                    } else {
                        if (P.p(yVar2.f2399a, 0, i15, -1) != 0) {
                            this.f13447f = true;
                            return;
                        }
                        yVar2.L(this.f13444c - 4);
                    }
                    yVar2.M(0);
                    this.f13442a.a(yVar2);
                    this.f13445d = 0;
                }
            }
        }
    }

    @Override // R3.G
    public final void b(M m, k3.p pVar, F f6) {
        this.f13442a.b(m, pVar, f6);
        this.f13447f = true;
    }

    @Override // R3.G
    public final void c() {
        this.f13447f = true;
    }
}
