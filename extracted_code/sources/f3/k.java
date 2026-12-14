package F3;

import C2.AbstractC0209b;
import C2.C0216i;
import hd.J;
import io.flutter.plugin.platform.y;
import java.util.ArrayList;
import java.util.Arrays;
import k3.AbstractC4011b;
import z2.C5387m;
import z2.D;
import z2.E;
import z2.F;

/* loaded from: classes3.dex */
public final class k extends j {
    public C0216i n;

    /* renamed from: o, reason: collision with root package name */
    public int f4937o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4938p;

    /* renamed from: q, reason: collision with root package name */
    public A1.e f4939q;

    /* renamed from: r, reason: collision with root package name */
    public y f4940r;

    public static boolean h(C2.y yVar) {
        try {
            return AbstractC4011b.V(1, yVar, true);
        } catch (F unused) {
            return false;
        }
    }

    @Override // F3.j
    public final void b(long j10) {
        this.f4931g = j10;
        this.f4938p = j10 != 0;
        A1.e eVar = this.f4939q;
        this.f4937o = eVar != null ? eVar.f408e : 0;
    }

    @Override // F3.j
    public final long c(C2.y yVar) {
        byte b7 = yVar.f2399a[0];
        if ((b7 & 1) == 1) {
            return -1L;
        }
        C0216i c0216i = this.n;
        c0216i.getClass();
        int i10 = c0216i.f2345a;
        A1.e eVar = (A1.e) c0216i.f2346b;
        int i11 = !((Jf.b[]) c0216i.f2349e)[(b7 >> 1) & (255 >>> (8 - i10))].f8489a ? eVar.f408e : eVar.f409f;
        long j10 = this.f4938p ? (this.f4937o + i11) / 4 : 0;
        byte[] bArr = yVar.f2399a;
        int length = bArr.length;
        int i12 = yVar.f2401c + 4;
        if (length < i12) {
            byte[] copyOf = Arrays.copyOf(bArr, i12);
            yVar.K(copyOf.length, copyOf);
        } else {
            yVar.L(i12);
        }
        byte[] bArr2 = yVar.f2399a;
        int i13 = yVar.f2401c;
        bArr2[i13 - 4] = (byte) (j10 & 255);
        bArr2[i13 - 3] = (byte) ((j10 >>> 8) & 255);
        bArr2[i13 - 2] = (byte) ((j10 >>> 16) & 255);
        bArr2[i13 - 1] = (byte) ((j10 >>> 24) & 255);
        this.f4938p = true;
        this.f4937o = i11;
        return j10;
    }

    @Override // F3.j
    public final boolean e(C2.y yVar, long j10, Y.i iVar) {
        C0216i c0216i;
        A1.e eVar;
        long j11;
        if (this.n != null) {
            ((androidx.media3.common.b) iVar.f18534a).getClass();
            return false;
        }
        A1.e eVar2 = this.f4939q;
        int i10 = 4;
        if (eVar2 == null) {
            AbstractC4011b.V(1, yVar, false);
            yVar.r();
            int z5 = yVar.z();
            int r5 = yVar.r();
            int o3 = yVar.o();
            int i11 = o3 <= 0 ? -1 : o3;
            int o10 = yVar.o();
            int i12 = o10 <= 0 ? -1 : o10;
            yVar.o();
            int z6 = yVar.z();
            int pow = (int) Math.pow(2.0d, z6 & 15);
            int pow2 = (int) Math.pow(2.0d, (z6 & 240) >> 4);
            yVar.z();
            this.f4939q = new A1.e(z5, r5, i11, i12, pow, pow2, Arrays.copyOf(yVar.f2399a, yVar.f2401c));
        } else {
            y yVar2 = this.f4940r;
            if (yVar2 == null) {
                this.f4940r = AbstractC4011b.T(yVar, true, true);
            } else {
                int i13 = yVar.f2401c;
                byte[] bArr = new byte[i13];
                System.arraycopy(yVar.f2399a, 0, bArr, 0, i13);
                int i14 = eVar2.f404a;
                int i15 = 5;
                AbstractC4011b.V(5, yVar, false);
                int z10 = yVar.z() + 1;
                I3.g gVar = new I3.g(yVar.f2399a);
                int i16 = 8;
                gVar.c(yVar.f2400b * 8);
                int i17 = 0;
                while (true) {
                    int i18 = i16;
                    int i19 = 16;
                    if (i17 >= z10) {
                        A1.e eVar3 = eVar2;
                        int i20 = 6;
                        int b7 = gVar.b(6) + 1;
                        for (int i21 = 0; i21 < b7; i21++) {
                            if (gVar.b(16) != 0) {
                                throw F.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i22 = 1;
                        int b8 = gVar.b(6) + 1;
                        int i23 = 0;
                        while (true) {
                            int i24 = 3;
                            if (i23 < b8) {
                                int b10 = gVar.b(i19);
                                if (b10 == 0) {
                                    int i25 = i18;
                                    gVar.c(i25);
                                    gVar.c(16);
                                    gVar.c(16);
                                    gVar.c(6);
                                    gVar.c(i25);
                                    int b11 = gVar.b(4) + 1;
                                    int i26 = 0;
                                    while (i26 < b11) {
                                        gVar.c(i25);
                                        i26++;
                                        i25 = 8;
                                    }
                                } else {
                                    if (b10 != i22) {
                                        throw F.a(null, "floor type greater than 1 not decodable: " + b10);
                                    }
                                    int b12 = gVar.b(5);
                                    int[] iArr = new int[b12];
                                    int i27 = -1;
                                    for (int i28 = 0; i28 < b12; i28++) {
                                        int b13 = gVar.b(4);
                                        iArr[i28] = b13;
                                        if (b13 > i27) {
                                            i27 = b13;
                                        }
                                    }
                                    int i29 = i27 + 1;
                                    int[] iArr2 = new int[i29];
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        iArr2[i30] = gVar.b(i24) + 1;
                                        int b14 = gVar.b(2);
                                        int i31 = i18;
                                        if (b14 > 0) {
                                            gVar.c(i31);
                                        }
                                        int i32 = i29;
                                        int i33 = 0;
                                        for (int i34 = 1; i33 < (i34 << b14); i34 = 1) {
                                            gVar.c(i31);
                                            i33++;
                                            i31 = 8;
                                        }
                                        i30++;
                                        i29 = i32;
                                        i18 = 8;
                                        i24 = 3;
                                    }
                                    gVar.c(2);
                                    int b15 = gVar.b(4);
                                    int i35 = 0;
                                    int i36 = 0;
                                    for (int i37 = 0; i37 < b12; i37++) {
                                        i35 += iArr2[iArr[i37]];
                                        while (i36 < i35) {
                                            gVar.c(b15);
                                            i36++;
                                        }
                                    }
                                }
                                i23++;
                                i18 = 8;
                                i20 = 6;
                                i22 = 1;
                                i19 = 16;
                            } else {
                                int b16 = gVar.b(i20) + 1;
                                int i38 = 0;
                                while (i38 < b16) {
                                    if (gVar.b(16) > 2) {
                                        throw F.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    gVar.c(24);
                                    gVar.c(24);
                                    gVar.c(24);
                                    int b17 = gVar.b(i20) + 1;
                                    int i39 = 8;
                                    gVar.c(8);
                                    int[] iArr3 = new int[b17];
                                    for (int i40 = 0; i40 < b17; i40++) {
                                        iArr3[i40] = ((gVar.a() ? gVar.b(5) : 0) * 8) + gVar.b(3);
                                    }
                                    int i41 = 0;
                                    while (i41 < b17) {
                                        int i42 = 0;
                                        while (i42 < i39) {
                                            if ((iArr3[i41] & (1 << i42)) != 0) {
                                                gVar.c(i39);
                                            }
                                            i42++;
                                            i39 = 8;
                                        }
                                        i41++;
                                        i39 = 8;
                                    }
                                    i38++;
                                    i20 = 6;
                                }
                                int b18 = gVar.b(i20) + 1;
                                for (int i43 = 0; i43 < b18; i43++) {
                                    int b19 = gVar.b(16);
                                    if (b19 != 0) {
                                        AbstractC0209b.c("VorbisUtil", "mapping type other than 0 not supported: " + b19);
                                    } else {
                                        int b20 = gVar.a() ? gVar.b(4) + 1 : 1;
                                        if (gVar.a()) {
                                            int b21 = gVar.b(8) + 1;
                                            for (int i44 = 0; i44 < b21; i44++) {
                                                int i45 = i14 - 1;
                                                int i46 = 0;
                                                for (int i47 = i45; i47 > 0; i47 >>>= 1) {
                                                    i46++;
                                                }
                                                gVar.c(i46);
                                                int i48 = 0;
                                                while (i45 > 0) {
                                                    i48++;
                                                    i45 >>>= 1;
                                                }
                                                gVar.c(i48);
                                            }
                                        }
                                        if (gVar.b(2) != 0) {
                                            throw F.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (b20 > 1) {
                                            for (int i49 = 0; i49 < i14; i49++) {
                                                gVar.c(4);
                                            }
                                        }
                                        for (int i50 = 0; i50 < b20; i50++) {
                                            gVar.c(8);
                                            gVar.c(8);
                                            gVar.c(8);
                                        }
                                    }
                                }
                                int b22 = gVar.b(6);
                                int i51 = b22 + 1;
                                Jf.b[] bVarArr = new Jf.b[i51];
                                for (int i52 = 0; i52 < i51; i52++) {
                                    boolean a2 = gVar.a();
                                    gVar.b(16);
                                    gVar.b(16);
                                    gVar.b(8);
                                    bVarArr[i52] = new Jf.b(a2);
                                }
                                if (!gVar.a()) {
                                    throw F.a(null, "framing bit after modes not set as expected");
                                }
                                int i53 = 0;
                                while (b22 > 0) {
                                    i53++;
                                    b22 >>>= 1;
                                }
                                c0216i = new C0216i(eVar3, yVar2, bArr, bVarArr, i53);
                            }
                        }
                    } else {
                        if (gVar.b(24) != 5653314) {
                            throw F.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((gVar.f7453c * 8) + gVar.f7454d));
                        }
                        int b23 = gVar.b(16);
                        int b24 = gVar.b(24);
                        if (gVar.a()) {
                            gVar.c(i15);
                            int i54 = 0;
                            while (i54 < b24) {
                                int i55 = 0;
                                for (int i56 = b24 - i54; i56 > 0; i56 >>>= 1) {
                                    i55++;
                                }
                                i54 += gVar.b(i55);
                            }
                        } else {
                            boolean a10 = gVar.a();
                            for (int i57 = 0; i57 < b24; i57++) {
                                if (!a10) {
                                    gVar.c(i15);
                                } else if (gVar.a()) {
                                    gVar.c(i15);
                                }
                            }
                        }
                        int b25 = gVar.b(i10);
                        if (b25 > 2) {
                            throw F.a(null, "lookup type greater than 2 not decodable: " + b25);
                        }
                        if (b25 == 1 || b25 == 2) {
                            gVar.c(32);
                            gVar.c(32);
                            int b26 = gVar.b(i10) + 1;
                            gVar.c(1);
                            if (b25 != 1) {
                                eVar = eVar2;
                                j11 = b23 * b24;
                            } else if (b23 != 0) {
                                eVar = eVar2;
                                j11 = (long) Math.floor(Math.pow(b24, 1.0d / b23));
                            } else {
                                eVar = eVar2;
                                j11 = 0;
                            }
                            gVar.c((int) (j11 * b26));
                        } else {
                            eVar = eVar2;
                        }
                        i17++;
                        i16 = i18;
                        eVar2 = eVar;
                        i10 = 4;
                        i15 = 5;
                    }
                }
            }
        }
        c0216i = null;
        this.n = c0216i;
        if (c0216i == null) {
            return true;
        }
        A1.e eVar4 = (A1.e) c0216i.f2346b;
        ArrayList arrayList = new ArrayList();
        arrayList.add((byte[]) eVar4.f410g);
        arrayList.add((byte[]) c0216i.f2348d);
        D L10 = AbstractC4011b.L(J.E((String[]) ((y) c0216i.f2347c).f47495b));
        C5387m c5387m = new C5387m();
        c5387m.f58926l = E.p("audio/ogg");
        c5387m.m = E.p("audio/vorbis");
        c5387m.f58922h = eVar4.f407d;
        c5387m.f58923i = eVar4.f406c;
        c5387m.f58905E = eVar4.f404a;
        c5387m.f58906F = eVar4.f405b;
        c5387m.f58928p = arrayList;
        c5387m.f58925k = L10;
        iVar.f18534a = new androidx.media3.common.b(c5387m);
        return true;
    }

    @Override // F3.j
    public final void f(boolean z5) {
        super.f(z5);
        if (z5) {
            this.n = null;
            this.f4939q = null;
            this.f4940r = null;
        }
        this.f4937o = 0;
        this.f4938p = false;
    }
}
