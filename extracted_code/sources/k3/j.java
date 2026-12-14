package k3;

import C2.P;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class j implements y {

    /* renamed from: a, reason: collision with root package name */
    public final int f50463a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f50464b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f50465c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f50466d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f50467e;

    /* renamed from: f, reason: collision with root package name */
    public final long f50468f;

    public j(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f50464b = iArr;
        this.f50465c = jArr;
        this.f50466d = jArr2;
        this.f50467e = jArr3;
        int length = iArr.length;
        this.f50463a = length;
        if (length > 0) {
            this.f50468f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f50468f = 0L;
        }
    }

    @Override // k3.y
    public final x c(long j10) {
        long[] jArr = this.f50467e;
        int f6 = P.f(jArr, j10, true);
        long j11 = jArr[f6];
        long[] jArr2 = this.f50465c;
        z zVar = new z(j11, jArr2[f6]);
        if (j11 >= j10 || f6 == this.f50463a - 1) {
            return new x(zVar, zVar);
        }
        int i10 = f6 + 1;
        return new x(zVar, new z(jArr[i10], jArr2[i10]));
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // k3.y
    public final long g() {
        return this.f50468f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f50463a + ", sizes=" + Arrays.toString(this.f50464b) + ", offsets=" + Arrays.toString(this.f50465c) + ", timeUs=" + Arrays.toString(this.f50467e) + ", durationsUs=" + Arrays.toString(this.f50466d) + ")";
    }
}
