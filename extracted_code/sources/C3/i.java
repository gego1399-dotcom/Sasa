package C3;

import k3.o;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f2542d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f2543a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public int f2544b;

    /* renamed from: c, reason: collision with root package name */
    public int f2545c;

    public static long a(int i10, byte[] bArr, boolean z5) {
        long j10 = bArr[0] & 255;
        if (z5) {
            j10 &= ~f2542d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (bArr[i11] & 255);
        }
        return j10;
    }

    public final long b(o oVar, boolean z5, boolean z6, int i10) {
        int i11;
        int i12 = this.f2544b;
        byte[] bArr = this.f2543a;
        if (i12 == 0) {
            if (!oVar.r(bArr, 0, 1, z5)) {
                return -1L;
            }
            int i13 = bArr[0] & 255;
            int i14 = 0;
            while (true) {
                if (i14 >= 8) {
                    i11 = -1;
                    break;
                }
                if ((f2542d[i14] & i13) != 0) {
                    i11 = i14 + 1;
                    break;
                }
                i14++;
            }
            this.f2545c = i11;
            if (i11 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f2544b = 1;
        }
        int i15 = this.f2545c;
        if (i15 > i10) {
            this.f2544b = 0;
            return -2L;
        }
        if (i15 != 1) {
            oVar.readFully(bArr, 1, i15 - 1);
        }
        this.f2544b = 0;
        return a(this.f2545c, bArr, z6);
    }
}
