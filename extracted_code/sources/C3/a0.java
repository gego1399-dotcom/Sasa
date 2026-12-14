package c3;

import android.media.MediaCodec;
import g3.C3352a;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final g3.b f23388a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23389b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f23390c;

    /* renamed from: d, reason: collision with root package name */
    public E3.d f23391d;

    /* renamed from: e, reason: collision with root package name */
    public E3.d f23392e;

    /* renamed from: f, reason: collision with root package name */
    public E3.d f23393f;

    /* renamed from: g, reason: collision with root package name */
    public long f23394g;

    public a0(g3.b bVar) {
        this.f23388a = bVar;
        int x10 = bVar.x();
        this.f23389b = x10;
        this.f23390c = new C2.y(32);
        E3.d dVar = new E3.d(0L, x10);
        this.f23391d = dVar;
        this.f23392e = dVar;
        this.f23393f = dVar;
    }

    public static E3.d c(E3.d dVar, long j10, ByteBuffer byteBuffer, int i10) {
        while (j10 >= dVar.f3793b) {
            dVar = (E3.d) dVar.f3795d;
        }
        while (i10 > 0) {
            int min = Math.min(i10, (int) (dVar.f3793b - j10));
            C3352a c3352a = (C3352a) dVar.f3794c;
            byteBuffer.put(c3352a.f45134a, ((int) (j10 - dVar.f3792a)) + c3352a.f45135b, min);
            i10 -= min;
            j10 += min;
            if (j10 == dVar.f3793b) {
                dVar = (E3.d) dVar.f3795d;
            }
        }
        return dVar;
    }

    public static E3.d d(E3.d dVar, long j10, byte[] bArr, int i10) {
        while (j10 >= dVar.f3793b) {
            dVar = (E3.d) dVar.f3795d;
        }
        int i11 = i10;
        while (i11 > 0) {
            int min = Math.min(i11, (int) (dVar.f3793b - j10));
            C3352a c3352a = (C3352a) dVar.f3794c;
            System.arraycopy(c3352a.f45134a, ((int) (j10 - dVar.f3792a)) + c3352a.f45135b, bArr, i10 - i11, min);
            i11 -= min;
            j10 += min;
            if (j10 == dVar.f3793b) {
                dVar = (E3.d) dVar.f3795d;
            }
        }
        return dVar;
    }

    public static E3.d e(E3.d dVar, H2.f fVar, S2.f fVar2, C2.y yVar) {
        if (fVar.b(1073741824)) {
            long j10 = fVar2.f14935b;
            int i10 = 1;
            yVar.J(1);
            E3.d d7 = d(dVar, j10, yVar.f2399a, 1);
            long j11 = j10 + 1;
            byte b7 = yVar.f2399a[0];
            boolean z5 = (b7 & 128) != 0;
            int i11 = b7 & Byte.MAX_VALUE;
            H2.b bVar = fVar.f6103c;
            byte[] bArr = bVar.f6092a;
            if (bArr == null) {
                bVar.f6092a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            dVar = d(d7, j11, bVar.f6092a, i11);
            long j12 = j11 + i11;
            if (z5) {
                yVar.J(2);
                dVar = d(dVar, j12, yVar.f2399a, 2);
                j12 += 2;
                i10 = yVar.G();
            }
            int[] iArr = bVar.f6095d;
            if (iArr == null || iArr.length < i10) {
                iArr = new int[i10];
            }
            int[] iArr2 = bVar.f6096e;
            if (iArr2 == null || iArr2.length < i10) {
                iArr2 = new int[i10];
            }
            if (z5) {
                int i12 = i10 * 6;
                yVar.J(i12);
                dVar = d(dVar, j12, yVar.f2399a, i12);
                j12 += i12;
                yVar.M(0);
                for (int i13 = 0; i13 < i10; i13++) {
                    iArr[i13] = yVar.G();
                    iArr2[i13] = yVar.D();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = fVar2.f14934a - ((int) (j12 - fVar2.f14935b));
            }
            k3.E e10 = (k3.E) fVar2.f14936c;
            String str = C2.P.f2293a;
            byte[] bArr2 = e10.f50394b;
            byte[] bArr3 = bVar.f6092a;
            int i14 = e10.f50393a;
            int i15 = e10.f50395c;
            int i16 = e10.f50396d;
            bVar.f6097f = i10;
            bVar.f6095d = iArr;
            bVar.f6096e = iArr2;
            bVar.f6093b = bArr2;
            bVar.f6092a = bArr3;
            bVar.f6094c = i14;
            bVar.f6098g = i15;
            bVar.f6099h = i16;
            MediaCodec.CryptoInfo cryptoInfo = bVar.f6100i;
            cryptoInfo.numSubSamples = i10;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i14;
            Ae.d dVar2 = bVar.f6101j;
            dVar2.getClass();
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) dVar2.f804b;
            pattern.set(i15, i16);
            ((MediaCodec.CryptoInfo) dVar2.f803a).setPattern(pattern);
            long j13 = fVar2.f14935b;
            int i17 = (int) (j12 - j13);
            fVar2.f14935b = j13 + i17;
            fVar2.f14934a -= i17;
        }
        if (!fVar.b(268435456)) {
            fVar.m(fVar2.f14934a);
            return c(dVar, fVar2.f14935b, fVar.f6104d, fVar2.f14934a);
        }
        yVar.J(4);
        E3.d d8 = d(dVar, fVar2.f14935b, yVar.f2399a, 4);
        int D10 = yVar.D();
        fVar2.f14935b += 4;
        fVar2.f14934a -= 4;
        fVar.m(D10);
        E3.d c2 = c(d8, fVar2.f14935b, fVar.f6104d, D10);
        fVar2.f14935b += D10;
        int i18 = fVar2.f14934a - D10;
        fVar2.f14934a = i18;
        ByteBuffer byteBuffer = fVar.f6107g;
        if (byteBuffer == null || byteBuffer.capacity() < i18) {
            fVar.f6107g = ByteBuffer.allocate(i18);
        } else {
            fVar.f6107g.clear();
        }
        return c(c2, fVar2.f14935b, fVar.f6107g, fVar2.f14934a);
    }

    public final void a(long j10) {
        E3.d dVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            dVar = this.f23391d;
            if (j10 < dVar.f3793b) {
                break;
            }
            this.f23388a.f((C3352a) dVar.f3794c);
            E3.d dVar2 = this.f23391d;
            dVar2.f3794c = null;
            E3.d dVar3 = (E3.d) dVar2.f3795d;
            dVar2.f3795d = null;
            this.f23391d = dVar3;
        }
        if (this.f23392e.f3792a < dVar.f3792a) {
            this.f23392e = dVar;
        }
    }

    public final int b(int i10) {
        E3.d dVar = this.f23393f;
        if (((C3352a) dVar.f3794c) == null) {
            C3352a e10 = this.f23388a.e();
            E3.d dVar2 = new E3.d(this.f23393f.f3793b, this.f23389b);
            dVar.f3794c = e10;
            dVar.f3795d = dVar2;
        }
        return Math.min(i10, (int) (this.f23393f.f3793b - this.f23394g));
    }
}
