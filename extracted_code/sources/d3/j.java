package D3;

import C2.AbstractC0209b;
import C2.P;
import C2.y;
import k3.x;
import k3.z;

/* loaded from: classes3.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f3272a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f3273b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3274c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3275d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3276e;

    public j(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.f3272a = jArr;
        this.f3273b = jArr2;
        this.f3274c = j10;
        this.f3275d = j12;
        this.f3276e = i10;
    }

    public static j h(long j10, long j11, Lh.d dVar, y yVar) {
        int z5;
        yVar.N(6);
        long j12 = j11 + dVar.f9849c;
        long m = yVar.m() + j12;
        int m6 = yVar.m();
        if (m6 <= 0) {
            return null;
        }
        long X10 = P.X(dVar.f9850d, (m6 * dVar.f9853g) - 1);
        int G5 = yVar.G();
        int G10 = yVar.G();
        int G11 = yVar.G();
        yVar.N(2);
        long j13 = j11 + dVar.f9849c;
        long[] jArr = new long[G5];
        long[] jArr2 = new long[G5];
        int i10 = 0;
        while (i10 < G5) {
            long j14 = X10;
            long[] jArr3 = jArr2;
            jArr[i10] = (i10 * j14) / G5;
            jArr3[i10] = j13;
            if (G11 == 1) {
                z5 = yVar.z();
            } else if (G11 == 2) {
                z5 = yVar.G();
            } else if (G11 == 3) {
                z5 = yVar.C();
            } else {
                if (G11 != 4) {
                    return null;
                }
                z5 = yVar.D();
            }
            j13 += z5 * G10;
            i10++;
            jArr2 = jArr3;
            X10 = j14;
            G11 = G11;
        }
        long j15 = X10;
        long[] jArr4 = jArr2;
        if (j10 != -1 && j10 != m) {
            StringBuilder n = j0.f.n("VBRI data size mismatch: ", j10, ", ");
            n.append(m);
            AbstractC0209b.g("VbriSeeker", n.toString());
        }
        if (m != j13) {
            StringBuilder n3 = j0.f.n("VBRI bytes and ToC mismatch (using max): ", m, ", ");
            n3.append(j13);
            n3.append("\nSeeking will be inaccurate.");
            AbstractC0209b.g("VbriSeeker", n3.toString());
            m = Math.max(m, j13);
        }
        return new j(jArr, jArr4, j15, j12, m, dVar.f9852f);
    }

    @Override // D3.i
    public final long a(long j10) {
        return this.f3272a[P.f(this.f3273b, j10, true)];
    }

    @Override // k3.y
    public final x c(long j10) {
        long[] jArr = this.f3272a;
        int f6 = P.f(jArr, j10, true);
        long j11 = jArr[f6];
        long[] jArr2 = this.f3273b;
        z zVar = new z(j11, jArr2[f6]);
        if (j11 >= j10 || f6 == jArr.length - 1) {
            return new x(zVar, zVar);
        }
        int i10 = f6 + 1;
        return new x(zVar, new z(jArr[i10], jArr2[i10]));
    }

    @Override // D3.i
    public final long d() {
        return this.f3275d;
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // D3.i
    public final int f() {
        return this.f3276e;
    }

    @Override // k3.y
    public final long g() {
        return this.f3274c;
    }
}
