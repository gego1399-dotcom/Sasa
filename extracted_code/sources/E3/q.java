package E3;

/* loaded from: classes.dex */
public final class q implements k3.y {

    /* renamed from: a, reason: collision with root package name */
    public final long f3874a;

    /* renamed from: b, reason: collision with root package name */
    public final r[] f3875b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3876c;

    public q(long j10, r[] rVarArr, int i10) {
        this.f3874a = j10;
        this.f3875b = rVarArr;
        this.f3876c = i10;
    }

    @Override // k3.y
    public final k3.x c(long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        int b7;
        long j16 = j10;
        r[] rVarArr = this.f3875b;
        int length = rVarArr.length;
        k3.z zVar = k3.z.f50524c;
        if (length == 0) {
            return new k3.x(zVar);
        }
        int i10 = this.f3876c;
        int i11 = -1;
        if (i10 != -1) {
            A a2 = rVarArr[i10].f3878b;
            int a10 = a2.a(j16);
            if (a10 == -1) {
                a10 = a2.b(j16);
            }
            long[] jArr = a2.f3769c;
            long[] jArr2 = a2.f3772f;
            if (a10 == -1) {
                return new k3.x(zVar);
            }
            long j17 = jArr2[a10];
            j11 = jArr[a10];
            if (j17 >= j16 || a10 >= a2.f3768b - 1 || (b7 = a2.b(j16)) == -1 || b7 == a10) {
                j15 = -1;
                j13 = -9223372036854775807L;
            } else {
                j13 = jArr2[b7];
                j15 = jArr[b7];
            }
            j12 = j15;
            j16 = j17;
        } else {
            j11 = Long.MAX_VALUE;
            j12 = -1;
            j13 = -9223372036854775807L;
        }
        int i12 = 0;
        long j18 = j11;
        while (i12 < rVarArr.length) {
            if (i12 != i10) {
                A a11 = rVarArr[i12].f3878b;
                long[] jArr3 = a11.f3769c;
                int a12 = a11.a(j16);
                if (a12 == i11) {
                    a12 = a11.b(j16);
                }
                if (a12 == i11) {
                    j14 = j13;
                } else {
                    j14 = j13;
                    j18 = Math.min(jArr3[a12], j18);
                }
                if (j14 != -9223372036854775807L) {
                    long j19 = j14;
                    int a13 = a11.a(j19);
                    if (a13 == -1) {
                        a13 = a11.b(j19);
                    }
                    if (a13 == -1) {
                        j14 = j19;
                    } else {
                        j14 = j19;
                        j12 = Math.min(jArr3[a13], j12);
                    }
                }
            } else {
                j14 = j13;
            }
            i12++;
            j13 = j14;
            i11 = -1;
        }
        long j20 = j13;
        k3.z zVar2 = new k3.z(j16, j18);
        return j20 == -9223372036854775807L ? new k3.x(zVar2) : new k3.x(zVar2, new k3.z(j20, j12));
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // k3.y
    public final long g() {
        return this.f3874a;
    }
}
