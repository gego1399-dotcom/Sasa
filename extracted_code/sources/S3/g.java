package S3;

import A.B;
import C2.AbstractC0209b;
import C2.P;
import C2.y;
import android.util.Pair;
import java.util.Arrays;
import k3.o;
import z2.F;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f14991a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f14992b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(o oVar) {
        y yVar = new y(8);
        int i10 = f.a(oVar, yVar).f14990b;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        oVar.b(0, 4, yVar.f2399a);
        yVar.M(0);
        int m = yVar.m();
        if (m == 1463899717) {
            return true;
        }
        AbstractC0209b.c("WavHeaderReader", "Unsupported form type: " + m);
        return false;
    }

    public static e b(o oVar) {
        byte[] bArr;
        y yVar = new y(16);
        long j10 = d(1718449184, oVar, yVar).f14989a;
        P4.y.x(j10 >= 16);
        oVar.b(0, 16, yVar.f2399a);
        yVar.M(0);
        int s6 = yVar.s();
        int s10 = yVar.s();
        int r5 = yVar.r();
        yVar.r();
        int s11 = yVar.s();
        int s12 = yVar.s();
        int i10 = ((int) j10) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            oVar.b(0, i10, bArr);
            if (s6 == 65534 && i10 == 24) {
                y yVar2 = new y(bArr);
                yVar2.s();
                int s13 = yVar2.s();
                if (s13 != 0 && s13 != s12) {
                    throw F.c("validBits ( " + s13 + ")  != bitsPerSample( " + s12 + ") are not supported");
                }
                int r6 = yVar2.r();
                if ((r6 >> 18) != 0) {
                    throw F.c("invalid channel mask " + r6);
                }
                if (r6 != 0 && Integer.bitCount(r6) != s10) {
                    throw F.c("invalid number of channels (" + Integer.bitCount(r6) + ") in channel mask " + r6);
                }
                s6 = yVar2.s();
                byte[] bArr2 = new byte[14];
                yVar2.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, f14991a) && !Arrays.equals(bArr2, f14992b)) {
                    throw F.c("invalid wav format extension guid");
                }
            }
        } else {
            bArr = P.f2294b;
        }
        byte[] bArr3 = bArr;
        int i11 = s6;
        oVar.z((int) (oVar.u() - oVar.getPosition()));
        return new e(i11, s10, r5, s11, s12, bArr3);
    }

    public static long c(o oVar) {
        y yVar = new y(8);
        f a2 = f.a(oVar, yVar);
        if (a2.f14990b != 1685272116) {
            oVar.p();
            return -1L;
        }
        oVar.w(8);
        yVar.M(0);
        oVar.b(0, 8, yVar.f2399a);
        long p10 = yVar.p();
        oVar.z(((int) a2.f14989a) + 8);
        return p10;
    }

    public static f d(int i10, o oVar, y yVar) {
        f a2 = f.a(oVar, yVar);
        while (true) {
            int i11 = a2.f14990b;
            if (i11 == i10) {
                return a2;
            }
            B.s(i11, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j10 = a2.f14989a;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw F.c("Chunk is too large (~2GB+) to skip; id: " + i11);
            }
            oVar.z((int) j11);
            a2 = f.a(oVar, yVar);
        }
    }

    public static Pair e(o oVar) {
        oVar.p();
        f d7 = d(1684108385, oVar, new y(8));
        oVar.z(8);
        return Pair.create(Long.valueOf(oVar.getPosition()), Long.valueOf(d7.f14989a));
    }
}
