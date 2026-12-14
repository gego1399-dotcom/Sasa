package F3;

import C2.P;
import java.math.BigInteger;
import k3.x;
import k3.y;
import k3.z;

/* loaded from: classes3.dex */
public final class a implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4890a;

    public a(b bVar) {
        this.f4890a = bVar;
    }

    @Override // k3.y
    public final x c(long j10) {
        b bVar = this.f4890a;
        long j11 = bVar.f4892b;
        BigInteger valueOf = BigInteger.valueOf((bVar.f4894d.f4933i * j10) / 1000000);
        long j12 = bVar.f4893c;
        z zVar = new z(j10, P.k((valueOf.multiply(BigInteger.valueOf(j12 - j11)).divide(BigInteger.valueOf(bVar.f4896f)).longValue() + j11) - 30000, bVar.f4892b, j12 - 1));
        return new x(zVar, zVar);
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // k3.y
    public final long g() {
        return (this.f4890a.f4896f * 1000000) / r0.f4894d.f4933i;
    }
}
