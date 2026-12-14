package R3;

import B.a1;
import C2.P;
import androidx.room.I;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import k3.AbstractC4011b;
import z2.C5387m;

/* renamed from: R3.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0787f implements h {

    /* renamed from: a, reason: collision with root package name */
    public final C2.y f13522a;

    /* renamed from: c, reason: collision with root package name */
    public final String f13524c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13525d;

    /* renamed from: f, reason: collision with root package name */
    public String f13527f;

    /* renamed from: g, reason: collision with root package name */
    public k3.F f13528g;

    /* renamed from: i, reason: collision with root package name */
    public int f13530i;

    /* renamed from: j, reason: collision with root package name */
    public int f13531j;

    /* renamed from: k, reason: collision with root package name */
    public long f13532k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.media3.common.b f13533l;
    public int m;
    public int n;

    /* renamed from: h, reason: collision with root package name */
    public int f13529h = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f13536q = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f13523b = new AtomicInteger();

    /* renamed from: o, reason: collision with root package name */
    public int f13534o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f13535p = -1;

    /* renamed from: e, reason: collision with root package name */
    public final String f13526e = "video/mp2t";

    public C0787f(String str, int i10, int i11) {
        this.f13522a = new C2.y(new byte[i11]);
        this.f13524c = str;
        this.f13525d = i10;
    }

    @Override // R3.h
    public final void a(C2.y yVar) {
        int i10;
        byte b7;
        int i11;
        byte b8;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j10;
        int i18;
        long j11;
        int i19;
        int i20;
        int i21;
        int i22;
        this.f13528g.getClass();
        while (yVar.a() > 0) {
            int i23 = this.f13529h;
            C2.y yVar2 = this.f13522a;
            switch (i23) {
                case 0:
                    while (true) {
                        if (yVar.a() > 0) {
                            int i24 = this.f13531j << 8;
                            this.f13531j = i24;
                            int z5 = i24 | yVar.z();
                            this.f13531j = z5;
                            int m = AbstractC4011b.m(z5);
                            this.n = m;
                            if (m != 0) {
                                byte[] bArr = yVar2.f2399a;
                                int i25 = this.f13531j;
                                bArr[0] = (byte) ((i25 >> 24) & 255);
                                bArr[1] = (byte) ((i25 >> 16) & 255);
                                bArr[2] = (byte) ((i25 >> 8) & 255);
                                bArr[3] = (byte) (i25 & 255);
                                this.f13530i = 4;
                                this.f13531j = 0;
                                if (m != 3 && m != 4) {
                                    if (m == 1) {
                                        this.f13529h = 1;
                                        break;
                                    } else {
                                        this.f13529h = 2;
                                        break;
                                    }
                                } else {
                                    this.f13529h = 4;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!b(yVar, yVar2.f2399a, 18)) {
                        break;
                    } else {
                        byte[] bArr2 = yVar2.f2399a;
                        if (this.f13533l == null) {
                            String str = this.f13527f;
                            C2.x n = AbstractC4011b.n(bArr2);
                            n.t(60);
                            int i26 = AbstractC4011b.f50413h[n.i(6)];
                            int i27 = AbstractC4011b.f50414i[n.i(4)];
                            int i28 = n.i(5);
                            int i29 = i28 >= 29 ? -1 : (AbstractC4011b.f50415j[i28] * 1000) / 2;
                            n.t(10);
                            int i30 = i26 + (n.i(2) > 0 ? 1 : 0);
                            C5387m c5387m = new C5387m();
                            c5387m.f58915a = str;
                            c5387m.f58926l = z2.E.p(this.f13526e);
                            c5387m.m = z2.E.p("audio/vnd.dts");
                            c5387m.f58922h = i29;
                            c5387m.f58905E = i30;
                            c5387m.f58906F = i27;
                            c5387m.f58929q = null;
                            c5387m.f58918d = this.f13524c;
                            c5387m.f58920f = this.f13525d;
                            androidx.media3.common.b bVar = new androidx.media3.common.b(c5387m);
                            this.f13533l = bVar;
                            this.f13528g.b(bVar);
                        }
                        this.m = AbstractC4011b.i(bArr2);
                        byte b10 = bArr2[0];
                        if (b10 != -2) {
                            if (b10 == -1) {
                                i10 = (bArr2[4] & 7) << 4;
                                b8 = bArr2[7];
                            } else if (b10 != 31) {
                                i10 = (bArr2[4] & 1) << 6;
                                b7 = bArr2[5];
                            } else {
                                i10 = (bArr2[5] & 7) << 4;
                                b8 = bArr2[6];
                            }
                            i11 = b8 & 60;
                            this.f13532k = I.R(P.X(this.f13533l.f21787G, (((i11 >> 2) | i10) + 1) * 32));
                            yVar2.M(0);
                            this.f13528g.c(18, yVar2);
                            this.f13529h = 6;
                            break;
                        } else {
                            i10 = (bArr2[5] & 1) << 6;
                            b7 = bArr2[4];
                        }
                        i11 = b7 & 252;
                        this.f13532k = I.R(P.X(this.f13533l.f21787G, (((i11 >> 2) | i10) + 1) * 32));
                        yVar2.M(0);
                        this.f13528g.c(18, yVar2);
                        this.f13529h = 6;
                    }
                case 2:
                    if (b(yVar, yVar2.f2399a, 7)) {
                        C2.x n3 = AbstractC4011b.n(yVar2.f2399a);
                        n3.t(42);
                        this.f13534o = n3.i(n3.h() ? 12 : 8) + 1;
                        this.f13529h = 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    int i31 = 8;
                    if (b(yVar, yVar2.f2399a, this.f13534o)) {
                        C2.x n10 = AbstractC4011b.n(yVar2.f2399a);
                        n10.t(40);
                        int i32 = n10.i(2);
                        if (n10.h()) {
                            i12 = 20;
                            i13 = 12;
                        } else {
                            i12 = 16;
                            i13 = 8;
                        }
                        n10.t(i13);
                        int i33 = n10.i(i12) + 1;
                        boolean h6 = n10.h();
                        if (h6) {
                            i14 = n10.i(2);
                            i15 = (n10.i(3) + 1) * 512;
                            if (n10.h()) {
                                n10.t(36);
                            }
                            int i34 = n10.i(3) + 1;
                            int i35 = n10.i(3) + 1;
                            if (i34 != 1 || i35 != 1) {
                                throw z2.F.c("Multiple audio presentations or assets not supported");
                            }
                            int i36 = i32 + 1;
                            int i37 = n10.i(i36);
                            int i38 = 0;
                            while (i38 < i36) {
                                if (((i37 >> i38) & 1) == 1) {
                                    n10.t(i31);
                                }
                                i38++;
                                i31 = 8;
                            }
                            if (n10.h()) {
                                n10.t(2);
                                int i39 = (n10.i(2) + 1) << 2;
                                int i40 = n10.i(2) + 1;
                                for (int i41 = 0; i41 < i40; i41++) {
                                    n10.t(i39);
                                }
                            }
                        } else {
                            i14 = -1;
                            i15 = 0;
                        }
                        n10.t(i12);
                        n10.t(12);
                        if (h6) {
                            if (n10.h()) {
                                n10.t(4);
                            }
                            if (n10.h()) {
                                n10.t(24);
                            }
                            if (n10.h()) {
                                n10.u(n10.i(10) + 1);
                            }
                            n10.t(5);
                            i17 = AbstractC4011b.f50416k[n10.i(4)];
                            i16 = n10.i(8) + 1;
                        } else {
                            i16 = -1;
                            i17 = -2147483647;
                        }
                        if (h6) {
                            if (i14 == 0) {
                                i18 = 32000;
                            } else if (i14 == 1) {
                                i18 = 44100;
                            } else {
                                if (i14 != 2) {
                                    throw z2.F.a(null, "Unsupported reference clock code in DTS HD header: " + i14);
                                }
                                i18 = 48000;
                            }
                            String str2 = P.f2293a;
                            j10 = P.Z(i15, 1000000L, i18, RoundingMode.DOWN);
                        } else {
                            j10 = -9223372036854775807L;
                        }
                        g(new a1("audio/vnd.dts.hd;profile=lbr", i16, i17, i33, j10));
                        this.m = i33;
                        this.f13532k = j10 == -9223372036854775807L ? 0L : j10;
                        yVar2.M(0);
                        this.f13528g.c(this.f13534o, yVar2);
                        this.f13529h = 6;
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if (b(yVar, yVar2.f2399a, 6)) {
                        C2.x n11 = AbstractC4011b.n(yVar2.f2399a);
                        n11.t(32);
                        int K5 = AbstractC4011b.K(n11, AbstractC4011b.f50419p) + 1;
                        this.f13535p = K5;
                        int i42 = this.f13530i;
                        if (i42 > K5) {
                            int i43 = i42 - K5;
                            this.f13530i = i42 - i43;
                            yVar.M(yVar.f2400b - i43);
                        }
                        this.f13529h = 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (b(yVar, yVar2.f2399a, this.f13535p)) {
                        byte[] bArr3 = yVar2.f2399a;
                        C2.x n12 = AbstractC4011b.n(bArr3);
                        int i44 = n12.i(32) == 1078008818 ? 1 : 0;
                        int K9 = AbstractC4011b.K(n12, AbstractC4011b.f50417l);
                        int i45 = K9 + 1;
                        if (i44 == 0) {
                            j11 = -9223372036854775807L;
                            i19 = -2147483647;
                        } else {
                            if (!n12.h()) {
                                throw z2.F.c("Only supports full channel mask-based audio presentation");
                            }
                            int i46 = K9 - 1;
                            int i47 = ((bArr3[i46] << 8) & 65535) | (bArr3[K9] & 255);
                            String str3 = P.f2293a;
                            int i48 = 65535;
                            for (int i49 = 0; i49 < i46; i49++) {
                                byte b11 = bArr3[i49];
                                int[] iArr = P.f2304l;
                                int i50 = (iArr[(((b11 & 255) >> 4) ^ ((i48 >> 12) & 255)) & 255] ^ ((i48 << 4) & 65535)) & 65535;
                                i48 = (iArr[((b11 & 15) ^ ((i50 >> 12) & 255)) & 255] ^ ((i50 << 4) & 65535)) & 65535;
                            }
                            if (i47 != i48) {
                                throw z2.F.a(null, "CRC check failed");
                            }
                            int i51 = n12.i(2);
                            if (i51 != 0) {
                                if (i51 == 1) {
                                    i21 = 480;
                                } else {
                                    if (i51 != 2) {
                                        throw z2.F.a(null, "Unsupported base duration index in DTS UHD header: " + i51);
                                    }
                                    i21 = 384;
                                }
                                i20 = 3;
                            } else {
                                i20 = 3;
                                i21 = 512;
                            }
                            int i52 = (n12.i(i20) + 1) * i21;
                            int i53 = n12.i(2);
                            if (i53 == 0) {
                                i22 = 32000;
                            } else if (i53 == 1) {
                                i22 = 44100;
                            } else {
                                if (i53 != 2) {
                                    throw z2.F.a(null, "Unsupported clock rate index in DTS UHD header: " + i53);
                                }
                                i22 = 48000;
                            }
                            if (n12.h()) {
                                n12.t(36);
                            }
                            int i54 = i22 * (1 << n12.i(2));
                            j11 = P.Z(i52, 1000000L, i22, RoundingMode.DOWN);
                            i19 = i54;
                        }
                        int i55 = 0;
                        for (int i56 = 0; i56 < i44; i56++) {
                            i55 += AbstractC4011b.K(n12, AbstractC4011b.m);
                        }
                        AtomicInteger atomicInteger = this.f13523b;
                        if (i44 != 0) {
                            atomicInteger.set(AbstractC4011b.K(n12, AbstractC4011b.n));
                        }
                        int K10 = i55 + (atomicInteger.get() != 0 ? AbstractC4011b.K(n12, AbstractC4011b.f50418o) : 0) + i45;
                        a1 a1Var = new a1("audio/vnd.dts.uhd;profile=p2", 2, i19, K10, j11);
                        if (this.n == 3) {
                            g(a1Var);
                        }
                        this.m = K10;
                        this.f13532k = j11 == -9223372036854775807L ? 0L : j11;
                        yVar2.M(0);
                        this.f13528g.c(this.f13535p, yVar2);
                        this.f13529h = 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(yVar.a(), this.m - this.f13530i);
                    this.f13528g.c(min, yVar);
                    int i57 = this.f13530i + min;
                    this.f13530i = i57;
                    if (i57 != this.m) {
                        break;
                    } else {
                        P4.y.x(this.f13536q != -9223372036854775807L);
                        this.f13528g.d(this.f13536q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.f13536q += this.f13532k;
                        this.f13529h = 0;
                        break;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public final boolean b(C2.y yVar, byte[] bArr, int i10) {
        int min = Math.min(yVar.a(), i10 - this.f13530i);
        yVar.k(this.f13530i, min, bArr);
        int i11 = this.f13530i + min;
        this.f13530i = i11;
        return i11 == i10;
    }

    @Override // R3.h
    public final void c() {
        this.f13529h = 0;
        this.f13530i = 0;
        this.f13531j = 0;
        this.f13536q = -9223372036854775807L;
        this.f13523b.set(0);
    }

    @Override // R3.h
    public final void d(boolean z5) {
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13527f = f6.f13472e;
        f6.d();
        this.f13528g = pVar.B(f6.f13471d, 1);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.f13536q = j10;
    }

    public final void g(a1 a1Var) {
        int i10 = a1Var.f1118b;
        String str = (String) a1Var.f1120d;
        int i11 = a1Var.f1119c;
        if (i10 == -2147483647 || i11 == -1) {
            return;
        }
        androidx.media3.common.b bVar = this.f13533l;
        if (bVar != null && i11 == bVar.f21786F && i10 == bVar.f21787G && str.equals(bVar.n)) {
            return;
        }
        androidx.media3.common.b bVar2 = this.f13533l;
        C5387m c5387m = bVar2 == null ? new C5387m() : bVar2.a();
        c5387m.f58915a = this.f13527f;
        c5387m.f58926l = z2.E.p(this.f13526e);
        c5387m.m = z2.E.p(str);
        c5387m.f58905E = i11;
        c5387m.f58906F = i10;
        c5387m.f58918d = this.f13524c;
        c5387m.f58920f = this.f13525d;
        androidx.media3.common.b bVar3 = new androidx.media3.common.b(c5387m);
        this.f13533l = bVar3;
        this.f13528g.b(bVar3);
    }
}
