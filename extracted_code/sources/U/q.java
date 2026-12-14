package U;

import A.s0;

/* loaded from: classes3.dex */
public final class q implements u1.u {

    /* renamed from: a, reason: collision with root package name */
    public final s0 f15951a;

    /* renamed from: b, reason: collision with root package name */
    public q1.r f15952b;

    /* renamed from: c, reason: collision with root package name */
    public q1.t f15953c;

    /* renamed from: d, reason: collision with root package name */
    public q1.r f15954d;

    /* renamed from: e, reason: collision with root package name */
    public q1.n f15955e;

    public q(s0 s0Var) {
        this.f15951a = s0Var;
    }

    @Override // u1.u
    public final long n(q1.p pVar, long j10, q1.t tVar, long j11) {
        q1.n nVar = this.f15955e;
        if (nVar != null) {
            q1.r rVar = this.f15952b;
            if ((rVar == null ? false : q1.r.a(rVar.f54258a, j10)) && this.f15953c == tVar) {
                q1.r rVar2 = this.f15954d;
                if (rVar2 != null ? q1.r.a(rVar2.f54258a, j11) : false) {
                    return nVar.f54252a;
                }
            }
        }
        long n = this.f15951a.n(pVar, j10, tVar, j11);
        this.f15952b = new q1.r(j10);
        this.f15953c = tVar;
        this.f15954d = new q1.r(j11);
        this.f15955e = new q1.n(n);
        return n;
    }
}
