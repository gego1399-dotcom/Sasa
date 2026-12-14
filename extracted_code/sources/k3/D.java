package k3;

import F.S0;

/* loaded from: classes3.dex */
public final class D extends t {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f50391b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0 f50392c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(S0 s02, y yVar, y yVar2) {
        super(yVar);
        this.f50392c = s02;
        this.f50391b = yVar2;
    }

    @Override // k3.t, k3.y
    public final x c(long j10) {
        x c2 = this.f50391b.c(j10);
        z zVar = c2.f50522a;
        long j11 = zVar.f50525a;
        long j12 = zVar.f50526b;
        long j13 = this.f50392c.f4600b;
        z zVar2 = new z(j11, j12 + j13);
        z zVar3 = c2.f50523b;
        return new x(zVar2, new z(zVar3.f50525a, zVar3.f50526b + j13));
    }
}
