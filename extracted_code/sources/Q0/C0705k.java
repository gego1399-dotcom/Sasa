package Q0;

import q1.C4631c;

/* renamed from: Q0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0705k implements L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12629a;

    /* renamed from: b, reason: collision with root package name */
    public final L f12630b;

    /* renamed from: c, reason: collision with root package name */
    public final Enum f12631c;

    /* renamed from: d, reason: collision with root package name */
    public final Enum f12632d;

    public /* synthetic */ C0705k(L l10, Enum r22, Enum r32, int i10) {
        this.f12629a = i10;
        this.f12630b = l10;
        this.f12631c = r22;
        this.f12632d = r32;
    }

    @Override // Q0.L
    public final int E(int i10) {
        switch (this.f12629a) {
        }
        return this.f12630b.E(i10);
    }

    @Override // Q0.L
    public final int I(int i10) {
        switch (this.f12629a) {
        }
        return this.f12630b.I(i10);
    }

    @Override // Q0.L
    public final b0 L(long j10) {
        switch (this.f12629a) {
            case 0:
                EnumC0712s enumC0712s = (EnumC0712s) this.f12631c;
                EnumC0713t enumC0713t = (EnumC0713t) this.f12632d;
                EnumC0713t enumC0713t2 = EnumC0713t.f12676a;
                L l10 = this.f12630b;
                if (enumC0713t == enumC0713t2) {
                    return new C0706l(enumC0712s == EnumC0712s.f12664b ? l10.I(C4631c.g(j10)) : l10.E(C4631c.g(j10)), C4631c.c(j10) ? C4631c.g(j10) : 32767, 0);
                }
                return new C0706l(C4631c.d(j10) ? C4631c.h(j10) : 32767, enumC0712s == EnumC0712s.f12664b ? l10.b(C4631c.h(j10)) : l10.x(C4631c.h(j10)), 0);
            case 1:
                P p10 = (P) this.f12631c;
                Q q5 = (Q) this.f12632d;
                Q q10 = Q.f12581a;
                L l11 = this.f12630b;
                if (q5 == q10) {
                    return new C0706l(p10 == P.f12579b ? l11.I(C4631c.g(j10)) : l11.E(C4631c.g(j10)), C4631c.c(j10) ? C4631c.g(j10) : 32767, 1);
                }
                return new C0706l(C4631c.d(j10) ? C4631c.h(j10) : 32767, p10 == P.f12579b ? l11.b(C4631c.h(j10)) : l11.x(C4631c.h(j10)), 1);
            default:
                S0.m0 m0Var = (S0.m0) this.f12631c;
                S0.n0 n0Var = (S0.n0) this.f12632d;
                S0.n0 n0Var2 = S0.n0.f14864a;
                L l12 = this.f12630b;
                if (n0Var == n0Var2) {
                    return new C0706l(m0Var == S0.m0.f14862b ? l12.I(C4631c.g(j10)) : l12.E(C4631c.g(j10)), C4631c.c(j10) ? C4631c.g(j10) : 32767, 2);
                }
                return new C0706l(C4631c.d(j10) ? C4631c.h(j10) : 32767, m0Var == S0.m0.f14862b ? l12.b(C4631c.h(j10)) : l12.x(C4631c.h(j10)), 2);
        }
    }

    @Override // Q0.L
    public final int b(int i10) {
        switch (this.f12629a) {
        }
        return this.f12630b.b(i10);
    }

    @Override // Q0.L
    public final Object j() {
        switch (this.f12629a) {
        }
        return this.f12630b.j();
    }

    @Override // Q0.L
    public final int x(int i10) {
        switch (this.f12629a) {
        }
        return this.f12630b.x(i10);
    }
}
