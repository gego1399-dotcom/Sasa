package C3;

import A.B;
import C2.P;
import C2.y;
import D2.r;
import H3.k;
import android.util.SparseArray;
import fe.C3304a;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import k3.AbstractC4011b;
import k3.n;
import k3.o;
import k3.p;
import z2.C5387m;
import z2.E;
import z2.F;

/* loaded from: classes.dex */
public final class g implements n {

    /* renamed from: k0, reason: collision with root package name */
    public static final byte[] f2476k0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: l0, reason: collision with root package name */
    public static final byte[] f2477l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final byte[] f2478m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final byte[] f2479n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final UUID f2480o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final Map f2481p0;

    /* renamed from: A, reason: collision with root package name */
    public int f2482A;

    /* renamed from: B, reason: collision with root package name */
    public long f2483B;

    /* renamed from: C, reason: collision with root package name */
    public final SparseArray f2484C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f2485D;

    /* renamed from: E, reason: collision with root package name */
    public long f2486E;

    /* renamed from: F, reason: collision with root package name */
    public int f2487F;

    /* renamed from: G, reason: collision with root package name */
    public long f2488G;

    /* renamed from: H, reason: collision with root package name */
    public long f2489H;

    /* renamed from: I, reason: collision with root package name */
    public int f2490I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2491J;

    /* renamed from: K, reason: collision with root package name */
    public long f2492K;

    /* renamed from: L, reason: collision with root package name */
    public long f2493L;

    /* renamed from: M, reason: collision with root package name */
    public long f2494M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f2495N;

    /* renamed from: O, reason: collision with root package name */
    public int f2496O;

    /* renamed from: P, reason: collision with root package name */
    public long f2497P;

    /* renamed from: Q, reason: collision with root package name */
    public long f2498Q;

    /* renamed from: R, reason: collision with root package name */
    public int f2499R;

    /* renamed from: S, reason: collision with root package name */
    public int f2500S;

    /* renamed from: T, reason: collision with root package name */
    public int[] f2501T;

    /* renamed from: U, reason: collision with root package name */
    public int f2502U;

    /* renamed from: V, reason: collision with root package name */
    public int f2503V;

    /* renamed from: W, reason: collision with root package name */
    public int f2504W;

    /* renamed from: X, reason: collision with root package name */
    public int f2505X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f2506Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f2507Z;

    /* renamed from: a, reason: collision with root package name */
    public final b f2508a;

    /* renamed from: a0, reason: collision with root package name */
    public int f2509a0;

    /* renamed from: b, reason: collision with root package name */
    public final i f2510b;
    public int b0;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f2511c;
    public int c0;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2512d;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f2513d0;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2514e;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f2515e0;

    /* renamed from: f, reason: collision with root package name */
    public final k f2516f;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f2517f0;

    /* renamed from: g, reason: collision with root package name */
    public final y f2518g;

    /* renamed from: g0, reason: collision with root package name */
    public int f2519g0;

    /* renamed from: h, reason: collision with root package name */
    public final y f2520h;

    /* renamed from: h0, reason: collision with root package name */
    public byte f2521h0;

    /* renamed from: i, reason: collision with root package name */
    public final y f2522i;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f2523i0;

    /* renamed from: j, reason: collision with root package name */
    public final y f2524j;

    /* renamed from: j0, reason: collision with root package name */
    public p f2525j0;

    /* renamed from: k, reason: collision with root package name */
    public final y f2526k;

    /* renamed from: l, reason: collision with root package name */
    public final y f2527l;
    public final y m;
    public final y n;

    /* renamed from: o, reason: collision with root package name */
    public final y f2528o;

    /* renamed from: p, reason: collision with root package name */
    public final y f2529p;

    /* renamed from: q, reason: collision with root package name */
    public ByteBuffer f2530q;

    /* renamed from: r, reason: collision with root package name */
    public long f2531r;

    /* renamed from: s, reason: collision with root package name */
    public long f2532s;

    /* renamed from: t, reason: collision with root package name */
    public long f2533t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public long f2534v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2535w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f2536x;

    /* renamed from: y, reason: collision with root package name */
    public f f2537y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2538z;

    static {
        String str = P.f2293a;
        f2477l0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f2478m0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f2479n0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f2480o0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        B.t(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        B.t(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f2481p0 = Collections.unmodifiableMap(hashMap);
    }

    public g(k kVar, int i10) {
        b bVar = new b();
        this.f2532s = -1L;
        this.f2533t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.f2534v = -9223372036854775807L;
        this.f2486E = -9223372036854775807L;
        this.f2487F = -1;
        this.f2488G = -1L;
        this.f2489H = -1L;
        this.f2490I = -1;
        this.f2492K = -1L;
        this.f2493L = -1L;
        this.f2494M = -9223372036854775807L;
        this.f2508a = bVar;
        bVar.f2414d = new c(this);
        this.f2516f = kVar;
        this.f2484C = new SparseArray();
        this.f2512d = (i10 & 1) == 0;
        this.f2514e = (i10 & 2) == 0;
        this.f2510b = new i();
        this.f2511c = new SparseArray();
        this.f2522i = new y(4);
        this.f2524j = new y(ByteBuffer.allocate(4).putInt(-1).array());
        this.f2526k = new y(4);
        this.f2518g = new y(r.f3226a);
        this.f2520h = new y(4);
        this.f2527l = new y();
        this.m = new y();
        this.n = new y(8);
        this.f2528o = new y();
        this.f2529p = new y();
        this.f2501T = new int[1];
        this.f2536x = true;
    }

    public static byte[] i(String str, long j10, long j11) {
        P4.y.k(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (i10 * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (i11 * 60000000);
        int i12 = (int) (j13 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (i12 * 1000000)) / j11)));
        String str2 = P.f2293a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f2494M = -9223372036854775807L;
        int i10 = 0;
        this.f2496O = 0;
        b bVar = this.f2508a;
        bVar.f2415e = 0;
        bVar.f2412b.clear();
        i iVar = bVar.f2413c;
        iVar.f2544b = 0;
        iVar.f2545c = 0;
        i iVar2 = this.f2510b;
        iVar2.f2544b = 0;
        iVar2.f2545c = 0;
        m();
        this.f2485D = false;
        this.f2486E = -9223372036854775807L;
        this.f2487F = -1;
        this.f2488G = -1L;
        this.f2489H = -1L;
        if (!this.f2538z) {
            this.f2484C.clear();
        }
        while (true) {
            SparseArray sparseArray = this.f2511c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            ((f) sparseArray.valueAt(i10)).j();
            i10++;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        if (this.f2514e) {
            pVar = new A2.d(pVar, this.f2516f);
        }
        this.f2525j0 = pVar;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        return new h(0).g((k3.k) oVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x090d, code lost:
    
        throw z2.F.a(null, "EBML lacing sample size out of range.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x04dd, code lost:
    
        r4 = true;
     */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r46, fe.C3304a r47) {
        /*
            Method dump skipped, instructions count: 4508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C3.g.d(k3.o, fe.a):int");
    }

    public final void f(int i10) {
        if (this.f2485D) {
            return;
        }
        throw F.a(null, "Element " + i10 + " must be in a Cues");
    }

    public final void g(int i10) {
        if (this.f2537y != null) {
            return;
        }
        throw F.a(null, "Element " + i10 + " must be in a TrackEntry");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(C3.f r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C3.g.h(C3.f, long, int, int, int):void");
    }

    public final void j() {
        if (!this.f2536x) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f2511c;
            if (i10 >= sparseArray.size()) {
                p pVar = this.f2525j0;
                pVar.getClass();
                pVar.y();
                this.f2536x = false;
                return;
            }
            if (((f) sparseArray.valueAt(i10)).f2448W) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final boolean k(C3304a c3304a, long j10) {
        if (this.f2491J) {
            this.f2493L = j10;
            c3304a.f44676a = this.f2492K;
            this.f2491J = false;
            return true;
        }
        if (this.f2538z) {
            long j11 = this.f2493L;
            if (j11 != -1) {
                c3304a.f44676a = j11;
                this.f2493L = -1L;
                return true;
            }
        }
        return false;
    }

    public final void l(o oVar, int i10) {
        y yVar = this.f2522i;
        if (yVar.f2401c >= i10) {
            return;
        }
        byte[] bArr = yVar.f2399a;
        if (bArr.length < i10) {
            yVar.c(Math.max(bArr.length * 2, i10));
        }
        byte[] bArr2 = yVar.f2399a;
        int i11 = yVar.f2401c;
        oVar.readFully(bArr2, i11, i10 - i11);
        yVar.L(i10);
    }

    public final void m() {
        this.f2509a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.f2513d0 = false;
        this.f2515e0 = false;
        this.f2517f0 = false;
        this.f2519g0 = 0;
        this.f2521h0 = (byte) 0;
        this.f2523i0 = false;
        this.f2527l.J(0);
    }

    public final long n(long j10) {
        long j11 = this.f2533t;
        if (j11 == -9223372036854775807L) {
            throw F.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = P.f2293a;
        return P.Z(j10, j11, 1000L, RoundingMode.DOWN);
    }

    public final int o(o oVar, f fVar, int i10, boolean z5) {
        int a2;
        int a10;
        int i11;
        if ("S_TEXT/UTF8".equals(fVar.f2455c)) {
            p(oVar, f2476k0, i10);
            int i12 = this.b0;
            m();
            return i12;
        }
        if ("S_TEXT/ASS".equals(fVar.f2455c) || "S_TEXT/SSA".equals(fVar.f2455c)) {
            p(oVar, f2478m0, i10);
            int i13 = this.b0;
            m();
            return i13;
        }
        if ("S_TEXT/WEBVTT".equals(fVar.f2455c)) {
            p(oVar, f2479n0, i10);
            int i14 = this.b0;
            m();
            return i14;
        }
        if (fVar.f2448W) {
            fVar.b0.getClass();
            if (AbstractC4011b.s(oVar, i10)) {
                C5387m a11 = fVar.b0.a();
                a11.m = E.p("audio/vnd.dts.hd");
                fVar.b0 = new androidx.media3.common.b(a11);
            }
            fVar.f2453a0.b(fVar.b0);
            fVar.f2448W = false;
            j();
        }
        k3.F f6 = fVar.f2453a0;
        boolean z6 = this.f2513d0;
        y yVar = this.f2527l;
        if (!z6) {
            boolean z10 = fVar.f2461i;
            y yVar2 = this.f2522i;
            if (z10) {
                this.f2504W &= -1073741825;
                if (!this.f2515e0) {
                    oVar.readFully(yVar2.f2399a, 0, 1);
                    this.f2509a0++;
                    byte b7 = yVar2.f2399a[0];
                    if ((b7 & 128) == 128) {
                        throw F.a(null, "Extension bit is set in signal byte");
                    }
                    this.f2521h0 = b7;
                    this.f2515e0 = true;
                }
                byte b8 = this.f2521h0;
                if ((b8 & 1) == 1) {
                    boolean z11 = (b8 & 2) == 2;
                    this.f2504W |= 1073741824;
                    if (!this.f2523i0) {
                        y yVar3 = this.n;
                        oVar.readFully(yVar3.f2399a, 0, 8);
                        this.f2509a0 += 8;
                        this.f2523i0 = true;
                        yVar2.f2399a[0] = (byte) ((z11 ? 128 : 0) | 8);
                        yVar2.M(0);
                        f6.f(yVar2, 1, 1);
                        this.b0++;
                        yVar3.M(0);
                        f6.f(yVar3, 8, 1);
                        this.b0 += 8;
                    }
                    if (z11) {
                        if (!this.f2517f0) {
                            oVar.readFully(yVar2.f2399a, 0, 1);
                            this.f2509a0++;
                            yVar2.M(0);
                            this.f2519g0 = yVar2.z();
                            this.f2517f0 = true;
                        }
                        int i15 = this.f2519g0 * 4;
                        yVar2.J(i15);
                        oVar.readFully(yVar2.f2399a, 0, i15);
                        this.f2509a0 += i15;
                        short s6 = (short) ((this.f2519g0 / 2) + 1);
                        int i16 = (s6 * 6) + 2;
                        ByteBuffer byteBuffer = this.f2530q;
                        if (byteBuffer == null || byteBuffer.capacity() < i16) {
                            this.f2530q = ByteBuffer.allocate(i16);
                        }
                        this.f2530q.position(0);
                        this.f2530q.putShort(s6);
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i11 = this.f2519g0;
                            if (i17 >= i11) {
                                break;
                            }
                            int D10 = yVar2.D();
                            if (i17 % 2 == 0) {
                                this.f2530q.putShort((short) (D10 - i18));
                            } else {
                                this.f2530q.putInt(D10 - i18);
                            }
                            i17++;
                            i18 = D10;
                        }
                        int i19 = (i10 - this.f2509a0) - i18;
                        if (i11 % 2 == 1) {
                            this.f2530q.putInt(i19);
                        } else {
                            this.f2530q.putShort((short) i19);
                            this.f2530q.putInt(0);
                        }
                        byte[] array = this.f2530q.array();
                        y yVar4 = this.f2528o;
                        yVar4.K(i16, array);
                        f6.f(yVar4, i16, 1);
                        this.b0 += i16;
                    }
                }
            } else {
                byte[] bArr = fVar.f2462j;
                if (bArr != null) {
                    yVar.K(bArr.length, bArr);
                }
            }
            if (f.f(fVar, z5)) {
                this.f2504W |= 268435456;
                this.f2529p.J(0);
                int i20 = (yVar.f2401c + i10) - this.f2509a0;
                yVar2.J(4);
                byte[] bArr2 = yVar2.f2399a;
                bArr2[0] = (byte) ((i20 >> 24) & 255);
                bArr2[1] = (byte) ((i20 >> 16) & 255);
                bArr2[2] = (byte) ((i20 >> 8) & 255);
                bArr2[3] = (byte) (i20 & 255);
                f6.f(yVar2, 4, 2);
                this.b0 += 4;
            }
            this.f2513d0 = true;
        }
        int i21 = i10 + yVar.f2401c;
        if (!"V_MPEG4/ISO/AVC".equals(fVar.f2455c) && !"V_MPEGH/ISO/HEVC".equals(fVar.f2455c)) {
            if (fVar.f2447V != null) {
                P4.y.x(yVar.f2401c == 0);
                fVar.f2447V.d(oVar);
            }
            while (true) {
                int i22 = this.f2509a0;
                if (i22 >= i21) {
                    break;
                }
                int i23 = i21 - i22;
                int a12 = yVar.a();
                if (a12 > 0) {
                    a10 = Math.min(i23, a12);
                    f6.c(a10, yVar);
                } else {
                    a10 = f6.a(oVar, i23, false);
                }
                this.f2509a0 += a10;
                this.b0 += a10;
            }
        } else {
            y yVar5 = this.f2520h;
            byte[] bArr3 = yVar5.f2399a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i24 = fVar.c0;
            int i25 = 4 - i24;
            while (this.f2509a0 < i21) {
                int i26 = this.c0;
                if (i26 == 0) {
                    int min = Math.min(i24, yVar.a());
                    oVar.readFully(bArr3, i25 + min, i24 - min);
                    if (min > 0) {
                        yVar.k(i25, min, bArr3);
                    }
                    this.f2509a0 += i24;
                    yVar5.M(0);
                    this.c0 = yVar5.D();
                    y yVar6 = this.f2518g;
                    yVar6.M(0);
                    f6.c(4, yVar6);
                    this.b0 += 4;
                } else {
                    int a13 = yVar.a();
                    if (a13 > 0) {
                        a2 = Math.min(i26, a13);
                        f6.c(a2, yVar);
                    } else {
                        a2 = f6.a(oVar, i26, false);
                    }
                    this.f2509a0 += a2;
                    this.b0 += a2;
                    this.c0 -= a2;
                }
            }
        }
        if ("A_VORBIS".equals(fVar.f2455c)) {
            y yVar7 = this.f2524j;
            yVar7.M(0);
            f6.c(4, yVar7);
            this.b0 += 4;
        }
        int i27 = this.b0;
        m();
        return i27;
    }

    public final void p(o oVar, byte[] bArr, int i10) {
        int length = bArr.length + i10;
        y yVar = this.m;
        byte[] bArr2 = yVar.f2399a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i10);
            yVar.getClass();
            yVar.K(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        oVar.readFully(yVar.f2399a, bArr.length, i10);
        yVar.M(0);
        yVar.L(length);
    }

    @Override // k3.n
    public final void release() {
    }
}
