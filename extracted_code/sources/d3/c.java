package D3;

import C2.P;
import android.util.Pair;
import k3.x;
import k3.z;
import y3.C5303m;

/* loaded from: classes3.dex */
public final class c implements i {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f3244a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f3245b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3246c;

    public c(long j10, long[] jArr, long[] jArr2) {
        this.f3244a = jArr;
        this.f3245b = jArr2;
        this.f3246c = j10 == -9223372036854775807L ? P.Q(jArr2[jArr2.length - 1]) : j10;
    }

    public static c h(long j10, C5303m c5303m, long j11) {
        int length = c5303m.f58232e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += c5303m.f58230c + r0[i12];
            j12 += c5303m.f58231d + c5303m.f58233f[i12];
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(j11, jArr, jArr2);
    }

    public static Pair i(long j10, long[] jArr, long[] jArr2) {
        int f6 = P.f(jArr, j10, true);
        long j11 = jArr[f6];
        long j12 = jArr2[f6];
        int i10 = f6 + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((jArr[i10] == j11 ? 0.0d : (j10 - j11) / (r6 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // D3.i
    public final long a(long j10) {
        return P.Q(((Long) i(j10, this.f3244a, this.f3245b).second).longValue());
    }

    @Override // k3.y
    public final x c(long j10) {
        Pair i10 = i(P.e0(P.k(j10, 0L, this.f3246c)), this.f3245b, this.f3244a);
        z zVar = new z(P.Q(((Long) i10.first).longValue()), ((Long) i10.second).longValue());
        return new x(zVar, zVar);
    }

    @Override // D3.i
    public final long d() {
        return -1L;
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // D3.i
    public final int f() {
        return -2147483647;
    }

    @Override // k3.y
    public final long g() {
        return this.f3246c;
    }
}
