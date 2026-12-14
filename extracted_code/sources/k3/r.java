package k3;

import C2.P;
import dc.C2912h0;

/* loaded from: classes3.dex */
public class r implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50487a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50488b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f50489c;

    public /* synthetic */ r(Object obj, long j10, int i10) {
        this.f50487a = i10;
        this.f50489c = obj;
        this.f50488b = j10;
    }

    @Override // k3.y
    public final x c(long j10) {
        switch (this.f50487a) {
            case 0:
                s sVar = (s) this.f50489c;
                sVar.f50500k.getClass();
                C2912h0 c2912h0 = sVar.f50500k;
                long[] jArr = (long[]) c2912h0.f42119b;
                long[] jArr2 = (long[]) c2912h0.f42120c;
                int f6 = P.f(jArr, P.k((sVar.f50494e * j10) / 1000000, 0L, sVar.f50499j - 1), false);
                long j11 = f6 == -1 ? 0L : jArr[f6];
                long j12 = f6 != -1 ? jArr2[f6] : 0L;
                int i10 = sVar.f50494e;
                long j13 = (j11 * 1000000) / i10;
                long j14 = this.f50488b;
                z zVar = new z(j13, j12 + j14);
                if (j13 == j10 || f6 == jArr.length - 1) {
                    return new x(zVar, zVar);
                }
                int i11 = f6 + 1;
                return new x(zVar, new z((jArr[i11] * 1000000) / i10, j14 + jArr2[i11]));
            case 1:
                return (x) this.f50489c;
            default:
                m3.b bVar = (m3.b) this.f50489c;
                x d7 = bVar.f51606i[0].d(j10);
                int i12 = 1;
                while (true) {
                    m3.e[] eVarArr = bVar.f51606i;
                    if (i12 >= eVarArr.length) {
                        return d7;
                    }
                    x d8 = eVarArr[i12].d(j10);
                    if (d8.f50522a.f50526b < d7.f50522a.f50526b) {
                        d7 = d8;
                    }
                    i12++;
                }
        }
    }

    @Override // k3.y
    public final boolean e() {
        switch (this.f50487a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // k3.y
    public final long g() {
        switch (this.f50487a) {
        }
        return this.f50488b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(long j10) {
        this(j10, 0L);
        this.f50487a = 1;
    }

    public r(long j10, long j11) {
        this.f50487a = 1;
        this.f50488b = j10;
        z zVar = j11 == 0 ? z.f50524c : new z(0L, j11);
        this.f50489c = new x(zVar, zVar);
    }
}
