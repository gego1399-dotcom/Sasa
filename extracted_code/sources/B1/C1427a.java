package b1;

import A0.F;
import A0.M;
import E6.m;
import S0.C0859b0;
import S0.C0871h0;
import S0.s0;
import T0.D0;
import T0.RunnableC0934w;
import Uj.o0;
import android.os.Handler;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.bumptech.glide.d;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import j0.e;
import kotlin.jvm.functions.Function0;
import q1.n;
import q1.o;
import t0.AbstractC4821b;
import y.C5248F;
import y.z;
import z0.C5363a;

/* renamed from: b1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1427a {

    /* renamed from: a, reason: collision with root package name */
    public final m f22617a;

    /* renamed from: b, reason: collision with root package name */
    public final b f22618b;

    /* renamed from: c, reason: collision with root package name */
    public final C5248F f22619c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f22620d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f22621e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f22622f;

    /* renamed from: g, reason: collision with root package name */
    public RunnableC0934w f22623g;

    /* renamed from: h, reason: collision with root package name */
    public long f22624h;

    /* renamed from: i, reason: collision with root package name */
    public final o0 f22625i;

    /* renamed from: j, reason: collision with root package name */
    public final C5363a f22626j;

    public C1427a() {
        m mVar = new m();
        mVar.f4071b = new long[192];
        mVar.f4072c = new long[192];
        this.f22617a = mVar;
        this.f22618b = new b();
        this.f22619c = new C5248F();
        this.f22624h = -1L;
        this.f22625i = new o0(7, this);
        this.f22626j = new C5363a();
    }

    public static long a(NodeCoordinator nodeCoordinator, long j10) {
        float[] b7;
        int g8;
        s0 s0Var = nodeCoordinator.f20989J;
        if (s0Var == null || (g8 = d.g((b7 = ((D0) s0Var).b()))) == 3) {
            return j10;
        }
        if ((g8 & 2) == 0) {
            return 9223372034707292159L;
        }
        return o.g(F.b((Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32), b7));
    }

    public static long h(LayoutNode layoutNode) {
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        long j10 = 0;
        for (NodeCoordinator nodeCoordinator = (androidx.compose.ui.node.a) layoutNode.f20938E.f14817d; nodeCoordinator != null && nodeCoordinator != outerCoordinator$ui_release; nodeCoordinator = nodeCoordinator.f20992r) {
            long a2 = a(nodeCoordinator, j10);
            if (n.a(a2, 9223372034707292159L)) {
                return 9223372034707292159L;
            }
            j10 = n.c(a2, nodeCoordinator.f20980A);
        }
        return j10;
    }

    public static void i(LayoutNode layoutNode) {
        long j10;
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        long a2 = a(outerCoordinator$ui_release, 0L);
        long j11 = 9223372034707292159L;
        if (!d.h(a2)) {
            layoutNode.f20952c = 9223372034707292159L;
            return;
        }
        long c2 = n.c(a2, outerCoordinator$ui_release.f20980A);
        LayoutNode v10 = layoutNode.v();
        if (v10 != null) {
            if (!d.h(v10.f20952c)) {
                i(v10);
            }
            long j12 = v10.f20952c;
            if (d.h(j12)) {
                if (v10.f20955f) {
                    j10 = h(v10);
                    v10.f20954e = j10;
                    v10.f20955f = false;
                } else {
                    j10 = v10.f20954e;
                }
                if (d.h(j10)) {
                    j11 = n.c(n.c(j12, j10), c2);
                }
            }
        } else {
            j11 = c2;
        }
        layoutNode.f20952c = j11;
    }

    public final void b() {
        boolean z5;
        long j10;
        long j11;
        long j12;
        Handler handler = AbstractC4821b.f54970a;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z6 = this.f22620d;
        boolean z10 = z6 || this.f22621e;
        m mVar = this.f22617a;
        b bVar = this.f22618b;
        if (z6) {
            this.f22620d = false;
            C5248F c5248f = this.f22619c;
            j10 = 128;
            Object[] objArr = c5248f.f57893a;
            int i10 = c5248f.f57894b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((Function0) objArr[i11]).invoke();
            }
            long[] jArr = (long[]) mVar.f4071b;
            int i12 = mVar.f4070a;
            j11 = 255;
            for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
                long j13 = jArr[i13 + 2];
                if ((((int) (j13 >> 61)) & 1) != 0) {
                    long j14 = jArr[i13];
                    long j15 = jArr[i13 + 1];
                    if (bVar.f22627a.b(((int) j13) & 67108863) != null) {
                        throw new ClassCastException();
                    }
                }
            }
            j12 = -9187201950435737472L;
            z zVar = bVar.f22627a;
            Object[] objArr2 = zVar.f57936c;
            long[] jArr2 = zVar.f57934a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i14 = 0;
                while (true) {
                    long j16 = jArr2[i14];
                    z5 = z10;
                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j16 & 255) < 128 && objArr2[(i14 << 3) + i16] != null) {
                                throw new ClassCastException();
                            }
                            j16 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        }
                    }
                    if (i14 == length) {
                        break;
                    }
                    i14++;
                    z10 = z5;
                }
            } else {
                z5 = z10;
            }
            long[] jArr3 = (long[]) mVar.f4071b;
            int i17 = mVar.f4070a;
            for (int i18 = 0; i18 < jArr3.length - 2 && i18 < i17; i18 += 3) {
                int i19 = i18 + 2;
                jArr3[i19] = jArr3[i19] & (-2305843009213693953L);
            }
        } else {
            z5 = z10;
            j10 = 128;
            j11 = 255;
            j12 = -9187201950435737472L;
        }
        if (this.f22621e) {
            this.f22621e = false;
            z zVar2 = bVar.f22627a;
            Object[] objArr3 = zVar2.f57936c;
            long[] jArr4 = zVar2.f57934a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i20 = 0;
                while (true) {
                    long j17 = jArr4[i20];
                    if ((((~j17) << 7) & j17 & j12) != j12) {
                        int i21 = 8 - ((~(i20 - length2)) >>> 31);
                        for (int i22 = 0; i22 < i21; i22++) {
                            if ((j17 & j11) < j10 && objArr3[(i20 << 3) + i22] != null) {
                                throw new ClassCastException();
                            }
                            j17 >>= 8;
                        }
                        if (i21 != 8) {
                            break;
                        }
                    }
                    if (i20 == length2) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
        }
        if (z5) {
            bVar.getClass();
        }
        if (this.f22622f) {
            this.f22622f = false;
            long[] jArr5 = (long[]) mVar.f4071b;
            int i23 = mVar.f4070a;
            long[] jArr6 = (long[]) mVar.f4072c;
            int i24 = 0;
            for (int i25 = 0; i25 < jArr5.length - 2 && i24 < jArr6.length - 2 && i25 < i23; i25 += 3) {
                int i26 = i25 + 2;
                if (jArr5[i26] != 2305843009213693951L) {
                    jArr6[i24] = jArr5[i25];
                    jArr6[i24 + 1] = jArr5[i25 + 1];
                    jArr6[i24 + 2] = jArr5[i26];
                    i24 += 3;
                }
            }
            mVar.f4070a = i24;
            mVar.f4071b = jArr6;
            mVar.f4072c = jArr5;
        }
        if (bVar.f22628b > currentTimeMillis) {
            return;
        }
        z zVar3 = bVar.f22627a;
        Object[] objArr4 = zVar3.f57936c;
        long[] jArr7 = zVar3.f57934a;
        int length3 = jArr7.length - 2;
        if (length3 >= 0) {
            int i27 = 0;
            while (true) {
                long j18 = jArr7[i27];
                if ((((~j18) << 7) & j18 & j12) != j12) {
                    int i28 = 8 - ((~(i27 - length3)) >>> 31);
                    for (int i29 = 0; i29 < i28; i29++) {
                        if ((j18 & j11) < j10 && objArr4[(i27 << 3) + i29] != null) {
                            throw new ClassCastException();
                        }
                        j18 >>= 8;
                    }
                    if (i28 != 8) {
                        break;
                    }
                }
                if (i27 == length3) {
                    break;
                } else {
                    i27++;
                }
            }
        }
        bVar.f22628b = -1L;
    }

    public final void c(LayoutNode layoutNode, boolean z5) {
        char c2;
        boolean z6;
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        C0871h0 c0871h0 = layoutNode.f20938E;
        C0859b0 c0859b0 = layoutNode.f20939F.f14690p;
        int X10 = c0859b0.X();
        float W5 = c0859b0.W();
        C5363a c5363a = this.f22626j;
        c5363a.f58654a = BitmapDescriptorFactory.HUE_RED;
        c5363a.f58655b = BitmapDescriptorFactory.HUE_RED;
        c5363a.f58656c = X10;
        c5363a.f58657d = W5;
        while (true) {
            c2 = ' ';
            if (outerCoordinator$ui_release == null) {
                break;
            }
            s0 s0Var = outerCoordinator$ui_release.f20989J;
            if (s0Var != null) {
                float[] b7 = ((D0) s0Var).b();
                if (!M.o(b7)) {
                    F.c(b7, c5363a);
                }
            }
            long j10 = outerCoordinator$ui_release.f20980A;
            long floatToRawIntBits = (Float.floatToRawIntBits((int) (j10 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L);
            float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits));
            c5363a.f58654a += intBitsToFloat;
            c5363a.f58655b += intBitsToFloat2;
            c5363a.f58656c += intBitsToFloat;
            c5363a.f58657d += intBitsToFloat2;
            outerCoordinator$ui_release = outerCoordinator$ui_release.f20992r;
        }
        int i10 = (int) c5363a.f58654a;
        int i11 = (int) c5363a.f58655b;
        int i12 = (int) c5363a.f58656c;
        int i13 = (int) c5363a.f58657d;
        int i14 = layoutNode.f20951b;
        m mVar = this.f22617a;
        if (!z5) {
            int i15 = i14 & 67108863;
            long[] jArr = (long[]) mVar.f4071b;
            int i16 = mVar.f4070a;
            int i17 = 0;
            while (i17 < jArr.length - 2 && i17 < i16) {
                int i18 = i17 + 2;
                char c4 = c2;
                m mVar2 = mVar;
                long j11 = jArr[i18];
                z6 = true;
                if ((((int) j11) & 67108863) == i15) {
                    jArr[i17] = (i10 << c4) | (i11 & 4294967295L);
                    jArr[i17 + 1] = (i12 << c4) | (i13 & 4294967295L);
                    jArr[i18] = 2305843009213693952L | j11;
                    break;
                } else {
                    i17 += 3;
                    c2 = c4;
                    mVar = mVar2;
                }
            }
        }
        m mVar3 = mVar;
        z6 = true;
        LayoutNode v10 = layoutNode.v();
        mVar3.j(i14, i10, i11, i12, i13, v10 != null ? v10.f20951b : -1, c0871h0.n(1024), c0871h0.n(16));
        this.f22620d = z6;
    }

    public final void d(LayoutNode layoutNode) {
        e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            c(layoutNode2, false);
            d(layoutNode2);
        }
    }

    public final void e(LayoutNode layoutNode) {
        this.f22620d = true;
        int i10 = layoutNode.f20951b & 67108863;
        m mVar = this.f22617a;
        long[] jArr = (long[]) mVar.f4071b;
        int i11 = mVar.f4070a;
        int i12 = 0;
        while (true) {
            if (i12 >= jArr.length - 2 || i12 >= i11) {
                break;
            }
            int i13 = i12 + 2;
            long j10 = jArr[i13];
            if ((((int) j10) & 67108863) == i10) {
                jArr[i13] = 2305843009213693952L | j10;
                break;
            }
            i12 += 3;
        }
        RunnableC0934w runnableC0934w = this.f22623g;
        boolean z5 = runnableC0934w != null;
        long j11 = this.f22618b.f22628b;
        if (j11 >= 0 || !z5) {
            if (this.f22624h == j11 && z5) {
                return;
            }
            if (runnableC0934w != null) {
                Handler handler = AbstractC4821b.f54970a;
                AbstractC4821b.f54970a.removeCallbacks(runnableC0934w);
            }
            Handler handler2 = AbstractC4821b.f54970a;
            long currentTimeMillis = System.currentTimeMillis();
            long max = Math.max(j11, 16 + currentTimeMillis);
            this.f22624h = max;
            RunnableC0934w runnableC0934w2 = new RunnableC0934w(2, this.f22625i);
            AbstractC4821b.f54970a.postDelayed(runnableC0934w2, max - currentTimeMillis);
            this.f22623g = runnableC0934w2;
        }
    }

    public final void f(LayoutNode layoutNode) {
        long h6 = h(layoutNode);
        if (!d.h(h6)) {
            d(layoutNode);
            return;
        }
        layoutNode.f20954e = h6;
        layoutNode.f20955f = false;
        e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            g((LayoutNode) objArr[i11], false);
        }
        e(layoutNode);
    }

    public final void g(LayoutNode layoutNode, boolean z5) {
        long j10;
        char c2;
        C0859b0 c0859b0 = layoutNode.f20939F.f14690p;
        int X10 = c0859b0.X();
        int W5 = c0859b0.W();
        long j11 = layoutNode.f20952c;
        long j12 = layoutNode.f20953d;
        int i10 = (int) (j12 >> 32);
        int i11 = (int) (j12 & 4294967295L);
        i(layoutNode);
        long j13 = layoutNode.f20952c;
        if (!d.h(j13)) {
            c(layoutNode, z5);
            return;
        }
        layoutNode.f20953d = (W5 & 4294967295L) | (X10 << 32);
        int i12 = (int) (j13 >> 32);
        int i13 = (int) (j13 & 4294967295L);
        int i14 = i12 + X10;
        int i15 = i13 + W5;
        if (!z5 && n.a(j13, j11) && i10 == X10 && i11 == W5) {
            return;
        }
        int i16 = layoutNode.f20951b;
        C0871h0 c0871h0 = layoutNode.f20938E;
        m mVar = this.f22617a;
        if (!z5) {
            int i17 = i16 & 67108863;
            long[] jArr = (long[]) mVar.f4071b;
            int i18 = mVar.f4070a;
            int i19 = 0;
            while (i19 < jArr.length - 2 && i19 < i18) {
                int i20 = i19 + 2;
                int i21 = i19;
                long j14 = jArr[i20];
                if ((((int) j14) & 67108863) == i17) {
                    long j15 = jArr[i21];
                    jArr[i21] = (i12 << 32) | (i13 & 4294967295L);
                    jArr[i21 + 1] = (i14 << 32) | (i15 & 4294967295L);
                    long j16 = 2305843009213693952L;
                    jArr[i20] = j14 | 2305843009213693952L;
                    if ((i12 - ((int) (j15 >> 32)) != 0) | (i13 - ((int) j15) != 0)) {
                        long j17 = -4503599560261633L;
                        char c4 = 26;
                        long[] jArr2 = (long[]) mVar.f4071b;
                        long[] jArr3 = (long[]) mVar.f4072c;
                        int i22 = mVar.f4070a / 3;
                        jArr3[0] = (j14 & (-4503599560261633L)) | (((i21 + 3) & 67108863) << 26);
                        int i23 = 1;
                        while (i23 > 0) {
                            i23--;
                            long j18 = jArr3[i23];
                            int i24 = ((int) j18) & 67108863;
                            char c10 = c4;
                            long j19 = j17;
                            int i25 = ((int) (j18 >> c10)) & 67108863;
                            char c11 = '4';
                            int i26 = (int) (j18 >> 52);
                            char c12 = 511;
                            int i27 = i26 & 511;
                            int i28 = i27 == 511 ? i22 : i27 + i25;
                            if (i25 < 0) {
                                break;
                            }
                            while (i25 < jArr2.length - 2 && i25 < i28) {
                                int i29 = i25 + 2;
                                long j20 = jArr2[i29];
                                char c13 = c11;
                                int i30 = i28;
                                if ((((int) (j20 >> c10)) & 67108863) == i24) {
                                    long j21 = jArr2[i25];
                                    int i31 = i25 + 1;
                                    j10 = j16;
                                    long j22 = jArr2[i31];
                                    jArr2[i25] = ((((int) j21) + r10) & 4294967295L) | ((((int) (j21 >> 32)) + r7) << 32);
                                    jArr2[i31] = ((((int) j22) + r10) & 4294967295L) | ((((int) (j22 >> 32)) + r7) << 32);
                                    jArr2[i29] = j20 | j10;
                                    c2 = 511;
                                    if ((((int) (j20 >> c13)) & 511) > 0) {
                                        jArr3[i23] = (((i25 + 3) & 67108863) << c10) | (j20 & j19);
                                        i23++;
                                    }
                                } else {
                                    j10 = j16;
                                    c2 = c12;
                                }
                                i25 += 3;
                                c12 = c2;
                                c11 = c13;
                                i28 = i30;
                                j16 = j10;
                            }
                            c4 = c10;
                            j17 = j19;
                            j16 = j16;
                        }
                    }
                    this.f22620d = true;
                }
                i19 = i21 + 3;
            }
        }
        LayoutNode v10 = layoutNode.v();
        mVar.j(i16, i12, i13, i14, i15, v10 != null ? v10.f20951b : -1, c0871h0.n(1024), c0871h0.n(16));
        this.f22620d = true;
    }

    public final void j(LayoutNode layoutNode) {
        int i10 = layoutNode.f20951b & 67108863;
        m mVar = this.f22617a;
        long[] jArr = (long[]) mVar.f4071b;
        int i11 = mVar.f4070a;
        int i12 = 0;
        while (true) {
            if (i12 >= jArr.length - 2 || i12 >= i11) {
                break;
            }
            int i13 = i12 + 2;
            if ((((int) jArr[i13]) & 67108863) == i10) {
                jArr[i12] = -1;
                jArr[i12 + 1] = -1;
                jArr[i13] = 2305843009213693951L;
                break;
            }
            i12 += 3;
        }
        this.f22620d = true;
        this.f22622f = true;
    }
}
