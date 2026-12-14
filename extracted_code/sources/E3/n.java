package E3;

import B5.K;
import C2.AbstractC0209b;
import C2.C0210c;
import C2.M;
import C2.P;
import O4.C0640g;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import hd.J;
import hd.l0;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;
import k3.C;
import k3.F;
import ud.C4922b;
import z2.C5387m;
import z2.E;

/* loaded from: classes.dex */
public final class n implements k3.n {

    /* renamed from: P, reason: collision with root package name */
    public static final byte[] f3830P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: Q, reason: collision with root package name */
    public static final androidx.media3.common.b f3831Q;

    /* renamed from: A, reason: collision with root package name */
    public long f3832A;

    /* renamed from: B, reason: collision with root package name */
    public long f3833B;

    /* renamed from: C, reason: collision with root package name */
    public long f3834C;

    /* renamed from: D, reason: collision with root package name */
    public m f3835D;

    /* renamed from: E, reason: collision with root package name */
    public int f3836E;

    /* renamed from: F, reason: collision with root package name */
    public int f3837F;

    /* renamed from: G, reason: collision with root package name */
    public int f3838G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f3839H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f3840I;

    /* renamed from: J, reason: collision with root package name */
    public k3.p f3841J;

    /* renamed from: K, reason: collision with root package name */
    public F[] f3842K;

    /* renamed from: L, reason: collision with root package name */
    public F[] f3843L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f3844M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f3845N;

    /* renamed from: O, reason: collision with root package name */
    public long f3846O;

    /* renamed from: a, reason: collision with root package name */
    public final H3.k f3847a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3848b;

    /* renamed from: c, reason: collision with root package name */
    public final x f3849c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3850d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f3851e;

    /* renamed from: f, reason: collision with root package name */
    public final C2.y f3852f;

    /* renamed from: g, reason: collision with root package name */
    public final C2.y f3853g;

    /* renamed from: h, reason: collision with root package name */
    public final C2.y f3854h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f3855i;

    /* renamed from: j, reason: collision with root package name */
    public final C2.y f3856j;

    /* renamed from: k, reason: collision with root package name */
    public final M f3857k;

    /* renamed from: l, reason: collision with root package name */
    public final C4922b f3858l;
    public final C2.y m;
    public final ArrayDeque n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayDeque f3859o;

    /* renamed from: p, reason: collision with root package name */
    public final C0210c f3860p;

    /* renamed from: q, reason: collision with root package name */
    public final F f3861q;

    /* renamed from: r, reason: collision with root package name */
    public final C0640g f3862r;

    /* renamed from: s, reason: collision with root package name */
    public l0 f3863s;

    /* renamed from: t, reason: collision with root package name */
    public int f3864t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public long f3865v;

    /* renamed from: w, reason: collision with root package name */
    public int f3866w;

    /* renamed from: x, reason: collision with root package name */
    public C2.y f3867x;

    /* renamed from: y, reason: collision with root package name */
    public long f3868y;

    /* renamed from: z, reason: collision with root package name */
    public int f3869z;

    static {
        C5387m c5387m = new C5387m();
        c5387m.m = E.p("application/x-emsg");
        f3831Q = new androidx.media3.common.b(c5387m);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(H3.k kVar, int i10) {
        this(kVar, i10, null, null, l0.f46302e, null);
        hd.F f6 = J.f46228b;
    }

    public static DrmInitData g(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            D2.e eVar = (D2.e) list.get(i10);
            if (eVar.f3168a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = eVar.f3167b.f2399a;
                UUID T7 = io.sentry.config.a.T(bArr);
                if (T7 == null) {
                    AbstractC0209b.g("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(T7, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static void h(C2.y yVar, int i10, z zVar) {
        yVar.M(i10 + 8);
        int m = yVar.m();
        byte[] bArr = h.f3802a;
        if ((m & 1) != 0) {
            throw z2.F.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z5 = (m & 2) != 0;
        int D10 = yVar.D();
        if (D10 == 0) {
            Arrays.fill(zVar.f3949l, 0, zVar.f3942e, false);
            return;
        }
        if (D10 != zVar.f3942e) {
            StringBuilder l10 = j0.f.l(D10, "Senc sample count ", " is different from fragment sample count");
            l10.append(zVar.f3942e);
            throw z2.F.a(null, l10.toString());
        }
        Arrays.fill(zVar.f3949l, 0, D10, z5);
        zVar.c(yVar.a());
        zVar.a(yVar);
    }

    public static Pair i(long j10, C2.y yVar) {
        long F5;
        long F8;
        C2.y yVar2 = yVar;
        yVar2.M(8);
        int d7 = h.d(yVar2.m());
        yVar2.N(4);
        long B10 = yVar2.B();
        if (d7 == 0) {
            F5 = yVar2.B();
            F8 = yVar2.B();
        } else {
            F5 = yVar2.F();
            F8 = yVar2.F();
        }
        long j11 = F8 + j10;
        String str = P.f2293a;
        long Z10 = P.Z(F5, 1000000L, B10, RoundingMode.DOWN);
        yVar2.N(2);
        int G5 = yVar2.G();
        int[] iArr = new int[G5];
        long[] jArr = new long[G5];
        long[] jArr2 = new long[G5];
        long[] jArr3 = new long[G5];
        long j12 = j11;
        long j13 = Z10;
        int i10 = 0;
        while (i10 < G5) {
            int m = yVar2.m();
            if ((Integer.MIN_VALUE & m) != 0) {
                throw z2.F.a(null, "Unhandled indirect reference");
            }
            long B11 = yVar2.B();
            iArr[i10] = m & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = j13;
            F5 += B11;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long Z11 = P.Z(F5, 1000000L, B10, RoundingMode.DOWN);
            jArr4[i10] = Z11 - jArr5[i10];
            yVar2.N(4);
            j12 += iArr[i10];
            i10++;
            G5 = G5;
            yVar2 = yVar;
            j13 = Z11;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(Z10), new k3.j(iArr, jArr, jArr2, jArr3));
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        SparseArray sparseArray = this.f3851e;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) sparseArray.valueAt(i10)).k();
        }
        this.f3859o.clear();
        this.f3869z = 0;
        ((PriorityQueue) this.f3860p.f2326e).clear();
        this.f3832A = j11;
        this.n.clear();
        f();
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        int i10;
        String str;
        int i11 = this.f3848b;
        this.f3841J = (i11 & 32) == 0 ? new A2.d(pVar, this.f3847a) : pVar;
        f();
        F[] fArr = new F[2];
        this.f3842K = fArr;
        F f6 = this.f3861q;
        if (f6 != null) {
            fArr[0] = f6;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((i11 & 4) != 0) {
            fArr[i10] = this.f3841J.B(100, 5);
            i12 = 101;
            i10++;
        }
        F[] fArr2 = (F[]) P.S(i10, this.f3842K);
        this.f3842K = fArr2;
        for (F f10 : fArr2) {
            f10.b(f3831Q);
        }
        List list = this.f3850d;
        this.f3843L = new F[list.size()];
        int i13 = 0;
        while (i13 < this.f3843L.length) {
            F B10 = this.f3841J.B(i12, 3);
            B10.b((androidx.media3.common.b) list.get(i13));
            this.f3843L[i13] = B10;
            i13++;
            i12++;
        }
        x xVar = this.f3849c;
        if (xVar != null) {
            androidx.media3.common.b bVar = xVar.f3927g;
            C5387m a2 = bVar.a();
            String str2 = bVar.n;
            if (E.o(str2)) {
                str = "video/mp4";
            } else if (E.k(str2)) {
                str = "audio/mp4";
            } else {
                if (E.m(str2)) {
                    if (Objects.equals(str2, "image/heic")) {
                        str = "image/heif";
                    } else if (Objects.equals(str2, "image/avif")) {
                        str = "image/avif";
                    }
                }
                str = "application/mp4";
            }
            a2.f58926l = E.p(str);
            this.f3851e.put(0, new m(this.f3841J.B(0, xVar.f3922b), new A(this.f3849c, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new i(0, 0, 0, 0), new androidx.media3.common.b(a2)));
            this.f3841J.y();
        }
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        l0 l0Var;
        C j10 = w.j(oVar, true, false);
        if (j10 != null) {
            l0Var = J.H(j10);
        } else {
            hd.F f6 = J.f46228b;
            l0Var = l0.f46302e;
        }
        this.f3863s = l0Var;
        return j10 == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x067b, code lost:
    
        throw z2.F.c("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x00b2, code lost:
    
        r9 = "video/avc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x00ba, code lost:
    
        if (r31.f3864t != 3) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x00bc, code lost:
    
        r31.f3836E = r2.f();
        r5 = r2.f3821d.f3767a.f3927g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x00ce, code lost:
    
        if (java.util.Objects.equals(r5.n, "video/avc") == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x00d2, code lost:
    
        if ((r4 & 64) == 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x00d4, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x00e7, code lost:
    
        r31.f3839H = !r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x00ef, code lost:
    
        if (r2.f3823f >= r2.f3826i) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x00f1, code lost:
    
        r32.z(r31.f3836E);
        r2.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x00fd, code lost:
    
        if (r2.h() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x00ff, code lost:
    
        r31.f3835D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0101, code lost:
    
        r31.f3864t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0104, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x010d, code lost:
    
        if (r2.f3821d.f3767a.f3928h != r21) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x010f, code lost:
    
        r31.f3836E -= 8;
        r32.z(r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0128, code lost:
    
        if ("audio/ac4".equals(r2.f3821d.f3767a.f3927g.n) == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x012a, code lost:
    
        r31.f3837F = r2.i(r31.f3836E, 7);
        k3.AbstractC4011b.h(r31.f3836E, r8);
        r2.f3818a.c(7, r8);
        r31.f3837F += 7;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x014f, code lost:
    
        r31.f3836E += r31.f3837F;
        r31.f3864t = 4;
        r31.f3838G = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0145, code lost:
    
        r5 = 0;
        r31.f3837F = r2.i(r31.f3836E, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x00d7, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x00e0, code lost:
    
        if (java.util.Objects.equals(r5.n, "video/hevc") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x00e4, code lost:
    
        if ((r4 & 128) == 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x015a, code lost:
    
        r4 = r2.f3821d.f3767a;
        r5 = r2.f3818a;
        r12 = r2.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0164, code lost:
    
        if (r14 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0166, code lost:
    
        r12 = r14.a(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x016a, code lost:
    
        r8 = r4.f3931k;
        r4 = r4.f3927g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x016e, code lost:
    
        if (r8 == 0) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0170, code lost:
    
        r15 = r31.f3853g;
        r11 = r15.f2399a;
        r11[0] = 0;
        r11[1] = 0;
        r11[r20] = 0;
        r10 = 4 - r8;
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0182, code lost:
    
        r17 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0188, code lost:
    
        if (r31.f3837F >= r31.f3836E) goto L494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x018a, code lost:
    
        r2 = r31.f3838G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x018c, code lost:
    
        if (r2 != 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0191, code lost:
    
        if (r31.f3843L.length > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0195, code lost:
    
        if (r31.f3839H != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x01ac, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x01ad, code lost:
    
        r32.readFully(r11, r10, r17 + r2);
        r15.M(0);
        r19 = r15.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x01ba, code lost:
    
        if (r19 < 0) goto L495;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x01bc, code lost:
    
        r31.f3838G = r19 - r2;
        r8 = r31.f3852f;
        r22 = r10;
        r8.M(0);
        r5.c(4, r8);
        r31.f3837F += 4;
        r31.f3836E += r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x01da, code lost:
    
        if (r31.f3843L.length <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x01dc, code lost:
    
        if (r2 <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x01de, code lost:
    
        r8 = r11[4];
        r10 = D2.r.c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x01e8, code lost:
    
        if (java.util.Objects.equals(r10, r9) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x01ea, code lost:
    
        r20 = r8;
        r24 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x01f1, code lost:
    
        if ((r20 & 31) == 6) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0208, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x020d, code lost:
    
        r31.f3840I = r8;
        r5.c(r2, r15);
        r31.f3837F += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0217, code lost:
    
        if (r2 <= 0) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x021b, code lost:
    
        if (r31.f3839H != false) goto L498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0221, code lost:
    
        if (D2.r.d(r11, r2, r4) == false) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0223, code lost:
    
        r31.f3839H = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0226, code lost:
    
        r8 = r17;
        r10 = r22;
        r9 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x01fc, code lost:
    
        if (java.util.Objects.equals(r10, "video/hevc") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0206, code lost:
    
        if (((r20 & 126) >> 1) != 39) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x020c, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x01f4, code lost:
    
        r20 = r8;
        r24 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x020a, code lost:
    
        r24 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0235, code lost:
    
        throw z2.F.a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0197, code lost:
    
        r2 = D2.r.e(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x01a7, code lost:
    
        if ((r17 + r2) > (r31.f3836E - r31.f3837F)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x01a9, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0236, code lost:
    
        r24 = r9;
        r22 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x023c, code lost:
    
        if (r31.f3840I == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x023e, code lost:
    
        r8 = r31.f3854h;
        r8.J(r2);
        r32.readFully(r8.f2399a, 0, r31.f3838G);
        r5.c(r31.f3838G, r8);
        r2 = r31.f3838G;
        r2 = D2.r.m(r8.f2401c, r8.f2399a);
        r8.M(0);
        r8.L(r2);
        r2 = r4.f21810p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0265, code lost:
    
        if (r2 != (-1)) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0269, code lost:
    
        if (r7.f2322a == 0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x026b, code lost:
    
        r7.e(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0276, code lost:
    
        r7.a(r12, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0280, code lost:
    
        if ((r16.c() & 4) == 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0282, code lost:
    
        r7.b(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0285, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x028e, code lost:
    
        r31.f3837F += r2;
        r31.f3838G -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0271, code lost:
    
        if (r7.f2322a == r2) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0273, code lost:
    
        r7.e(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0288, code lost:
    
        r2 = r5.a(r32, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x02ad, code lost:
    
        r1 = r16.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x02b3, code lost:
    
        if (r31.f3839H != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x02b5, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x02b8, code lost:
    
        r27 = r1;
        r1 = r16.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x02be, code lost:
    
        if (r1 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x02c0, code lost:
    
        r30 = r1.f3935c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x02c7, code lost:
    
        r25 = r12;
        r5.d(r25, r27, r31.f3836E, 0, r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x02d8, code lost:
    
        if (r3.isEmpty() != false) goto L501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x02da, code lost:
    
        r1 = (E3.l) r3.removeFirst();
        r31.f3869z -= r1.f3817c;
        r4 = r1.f3815a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x02eb, code lost:
    
        if (r1.f3816b == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x02ed, code lost:
    
        r4 = r4 + r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x02ef, code lost:
    
        if (r14 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x02f1, code lost:
    
        r4 = r14.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x02f5, code lost:
    
        r7 = r4;
        r2 = r31.f3842K;
        r4 = r2.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x02fa, code lost:
    
        if (r5 >= r4) goto L504;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x02fc, code lost:
    
        r2[r5].d(r7, 1, r1.f3817c, r31.f3869z, null);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x030e, code lost:
    
        if (r16.h() != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0310, code lost:
    
        r31.f3835D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0313, code lost:
    
        r31.f3864t = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0318, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x02c5, code lost:
    
        r30 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0299, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x029b, code lost:
    
        r2 = r31.f3837F;
        r4 = r31.f3836E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x029f, code lost:
    
        if (r2 >= r4) goto L505;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x02a1, code lost:
    
        r31.f3837F += r5.a(r32, r4 - r2, false);
     */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r32, fe.C3304a r33) {
        /*
            Method dump skipped, instructions count: 2166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.n.d(k3.o, fe.a):int");
    }

    @Override // k3.n
    public final List e() {
        return this.f3863s;
    }

    public final void f() {
        this.f3864t = 0;
        this.f3866w = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:396:0x0782, code lost:
    
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0785, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0412, code lost:
    
        if ((C2.P.Z(r42, 1000000, r5, r48) + C2.P.Z(r6[0], 1000000, r2.f3923c, r48)) >= r2.f3925e) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(long r56) {
        /*
            Method dump skipped, instructions count: 1926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.n.j(long):void");
    }

    @Override // k3.n
    public final void release() {
    }

    public n(H3.k kVar, int i10, M m, x xVar, List list, L2.p pVar) {
        this.f3847a = kVar;
        this.f3848b = i10;
        this.f3857k = m;
        this.f3849c = xVar;
        this.f3850d = Collections.unmodifiableList(list);
        this.f3861q = pVar;
        this.f3858l = new C4922b();
        this.m = new C2.y(16);
        this.f3852f = new C2.y(D2.r.f3226a);
        this.f3853g = new C2.y(6);
        this.f3854h = new C2.y();
        byte[] bArr = new byte[16];
        this.f3855i = bArr;
        this.f3856j = new C2.y(bArr);
        this.n = new ArrayDeque();
        this.f3859o = new ArrayDeque();
        this.f3851e = new SparseArray();
        hd.F f6 = J.f46228b;
        this.f3863s = l0.f46302e;
        this.f3833B = -9223372036854775807L;
        this.f3832A = -9223372036854775807L;
        this.f3834C = -9223372036854775807L;
        this.f3841J = k3.p.f50485F0;
        this.f3842K = new F[0];
        this.f3843L = new F[0];
        this.f3860p = new C0210c(new K(1, this));
        this.f3862r = new C0640g(4);
        this.f3846O = -1L;
    }
}
