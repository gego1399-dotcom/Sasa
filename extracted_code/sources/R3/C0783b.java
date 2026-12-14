package R3;

import java.util.Objects;
import k3.AbstractC4011b;
import z2.C5387m;

/* renamed from: R3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13476a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.x f13477b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f13478c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13479d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13480e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13481f;

    /* renamed from: g, reason: collision with root package name */
    public String f13482g;

    /* renamed from: h, reason: collision with root package name */
    public k3.F f13483h;

    /* renamed from: i, reason: collision with root package name */
    public int f13484i;

    /* renamed from: j, reason: collision with root package name */
    public int f13485j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13486k;

    /* renamed from: l, reason: collision with root package name */
    public long f13487l;
    public androidx.media3.common.b m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public long f13488o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0783b(String str) {
        this(0, null, 0, str);
        this.f13476a = 0;
    }

    private final void b(boolean z5) {
    }

    private final void g(boolean z5) {
    }

    @Override // R3.h
    public final void a(C2.y yVar) {
        switch (this.f13476a) {
            case 0:
                this.f13483h.getClass();
                while (yVar.a() > 0) {
                    int i10 = this.f13484i;
                    C2.y yVar2 = this.f13478c;
                    if (i10 == 0) {
                        while (true) {
                            if (yVar.a() <= 0) {
                                break;
                            }
                            if (this.f13486k) {
                                int z5 = yVar.z();
                                if (z5 == 119) {
                                    this.f13486k = false;
                                    this.f13484i = 1;
                                    byte[] bArr = yVar2.f2399a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f13485j = 2;
                                } else {
                                    this.f13486k = z5 == 11;
                                }
                            } else {
                                this.f13486k = yVar.z() == 11;
                            }
                        }
                    } else if (i10 == 1) {
                        byte[] bArr2 = yVar2.f2399a;
                        int min = Math.min(yVar.a(), 128 - this.f13485j);
                        yVar.k(this.f13485j, min, bArr2);
                        int i11 = this.f13485j + min;
                        this.f13485j = i11;
                        if (i11 == 128) {
                            C2.x xVar = this.f13477b;
                            xVar.q(0);
                            S3.e w6 = AbstractC4011b.w(xVar);
                            int i12 = w6.f14987e;
                            int i13 = w6.f14983a;
                            int i14 = w6.f14984b;
                            String str = (String) w6.f14988f;
                            androidx.media3.common.b bVar = this.m;
                            if (bVar == null || i14 != bVar.f21786F || i13 != bVar.f21787G || !Objects.equals(str, bVar.n)) {
                                C5387m c5387m = new C5387m();
                                c5387m.f58915a = this.f13482g;
                                c5387m.f58926l = z2.E.p(this.f13481f);
                                c5387m.m = z2.E.p(str);
                                c5387m.f58905E = i14;
                                c5387m.f58906F = i13;
                                c5387m.f58918d = this.f13479d;
                                c5387m.f58920f = this.f13480e;
                                c5387m.f58923i = i12;
                                if ("audio/ac3".equals(str)) {
                                    c5387m.f58922h = i12;
                                }
                                androidx.media3.common.b bVar2 = new androidx.media3.common.b(c5387m);
                                this.m = bVar2;
                                this.f13483h.b(bVar2);
                            }
                            this.n = w6.f14985c;
                            this.f13487l = (w6.f14986d * 1000000) / this.m.f21787G;
                            yVar2.M(0);
                            this.f13483h.c(128, yVar2);
                            this.f13484i = 2;
                        }
                    } else if (i10 == 2) {
                        int min2 = Math.min(yVar.a(), this.n - this.f13485j);
                        this.f13483h.c(min2, yVar);
                        int i15 = this.f13485j + min2;
                        this.f13485j = i15;
                        if (i15 == this.n) {
                            P4.y.x(this.f13488o != -9223372036854775807L);
                            this.f13483h.d(this.f13488o, 1, this.n, 0, null);
                            this.f13488o += this.f13487l;
                            this.f13484i = 0;
                        }
                    }
                }
                break;
            default:
                this.f13483h.getClass();
                while (yVar.a() > 0) {
                    int i16 = this.f13484i;
                    C2.y yVar3 = this.f13478c;
                    if (i16 == 0) {
                        while (yVar.a() > 0) {
                            if (this.f13486k) {
                                int z6 = yVar.z();
                                this.f13486k = z6 == 172;
                                if (z6 == 64 || z6 == 65) {
                                    boolean z10 = z6 == 65;
                                    this.f13484i = 1;
                                    byte[] bArr3 = yVar3.f2399a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (z10 ? 65 : 64);
                                    this.f13485j = 2;
                                }
                            } else {
                                this.f13486k = yVar.z() == 172;
                            }
                        }
                    } else if (i16 == 1) {
                        byte[] bArr4 = yVar3.f2399a;
                        int min3 = Math.min(yVar.a(), 16 - this.f13485j);
                        yVar.k(this.f13485j, min3, bArr4);
                        int i17 = this.f13485j + min3;
                        this.f13485j = i17;
                        if (i17 == 16) {
                            C2.x xVar2 = this.f13477b;
                            xVar2.q(0);
                            D2.j A9 = AbstractC4011b.A(xVar2);
                            int i18 = A9.f3176a;
                            androidx.media3.common.b bVar3 = this.m;
                            if (bVar3 == null || 2 != bVar3.f21786F || i18 != bVar3.f21787G || !"audio/ac4".equals(bVar3.n)) {
                                C5387m c5387m2 = new C5387m();
                                c5387m2.f58915a = this.f13482g;
                                c5387m2.f58926l = z2.E.p(this.f13481f);
                                c5387m2.m = z2.E.p("audio/ac4");
                                c5387m2.f58905E = 2;
                                c5387m2.f58906F = i18;
                                c5387m2.f58918d = this.f13479d;
                                c5387m2.f58920f = this.f13480e;
                                androidx.media3.common.b bVar4 = new androidx.media3.common.b(c5387m2);
                                this.m = bVar4;
                                this.f13483h.b(bVar4);
                            }
                            this.n = A9.f3177b;
                            this.f13487l = (A9.f3178c * 1000000) / this.m.f21787G;
                            yVar3.M(0);
                            this.f13483h.c(16, yVar3);
                            this.f13484i = 2;
                        }
                    } else if (i16 == 2) {
                        int min4 = Math.min(yVar.a(), this.n - this.f13485j);
                        this.f13483h.c(min4, yVar);
                        int i19 = this.f13485j + min4;
                        this.f13485j = i19;
                        if (i19 == this.n) {
                            P4.y.x(this.f13488o != -9223372036854775807L);
                            this.f13483h.d(this.f13488o, 1, this.n, 0, null);
                            this.f13488o += this.f13487l;
                            this.f13484i = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // R3.h
    public final void c() {
        switch (this.f13476a) {
            case 0:
                this.f13484i = 0;
                this.f13485j = 0;
                this.f13486k = false;
                this.f13488o = -9223372036854775807L;
                break;
            default:
                this.f13484i = 0;
                this.f13485j = 0;
                this.f13486k = false;
                this.f13488o = -9223372036854775807L;
                break;
        }
    }

    @Override // R3.h
    public final void d(boolean z5) {
        int i10 = this.f13476a;
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        switch (this.f13476a) {
            case 0:
                f6.a();
                this.f13482g = f6.b();
                this.f13483h = pVar.B(f6.c(), 1);
                break;
            default:
                f6.a();
                this.f13482g = f6.b();
                this.f13483h = pVar.B(f6.c(), 1);
                break;
        }
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        switch (this.f13476a) {
            case 0:
                this.f13488o = j10;
                break;
            default:
                this.f13488o = j10;
                break;
        }
    }

    public C0783b(int i10, String str, int i11, String str2) {
        this.f13476a = i11;
        switch (i11) {
            case 1:
                C2.x xVar = new C2.x(16, new byte[16]);
                this.f13477b = xVar;
                this.f13478c = new C2.y((byte[]) xVar.f2391b);
                this.f13484i = 0;
                this.f13485j = 0;
                this.f13486k = false;
                this.f13488o = -9223372036854775807L;
                this.f13479d = str;
                this.f13480e = i10;
                this.f13481f = str2;
                break;
            default:
                C2.x xVar2 = new C2.x(128, new byte[128]);
                this.f13477b = xVar2;
                this.f13478c = new C2.y((byte[]) xVar2.f2391b);
                this.f13484i = 0;
                this.f13488o = -9223372036854775807L;
                this.f13479d = str;
                this.f13480e = i10;
                this.f13481f = str2;
                break;
        }
    }
}
