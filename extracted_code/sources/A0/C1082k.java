package a0;

import t0.InterfaceC4824e;

/* renamed from: a0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1082k implements u1.u {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4824e f19556a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1083l f19557b;

    /* renamed from: c, reason: collision with root package name */
    public long f19558c = 0;

    public C1082k(InterfaceC4824e interfaceC4824e, InterfaceC1083l interfaceC1083l) {
        this.f19556a = interfaceC4824e;
        this.f19557b = interfaceC1083l;
    }

    @Override // u1.u
    public final long n(q1.p pVar, long j10, q1.t tVar, long j11) {
        long a2 = this.f19557b.a();
        if ((9223372034707292159L & a2) == 9205357640488583168L) {
            a2 = this.f19558c;
        }
        this.f19558c = a2;
        return q1.n.c(q1.n.c(pVar.c(), q1.o.g(a2)), this.f19556a.a(j11, 0L, tVar));
    }
}
