package le;

/* loaded from: classes3.dex */
public final class o extends n {

    /* renamed from: c, reason: collision with root package name */
    public final long f51412c;

    public o(Long l10, r rVar) {
        super(rVar);
        this.f51412c = l10.longValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f51412c == oVar.f51412c && this.f51410a.equals(oVar.f51410a);
    }

    @Override // le.n
    public final int f(n nVar) {
        long j10 = ((o) nVar).f51412c;
        char[] cArr = ge.k.f45331a;
        long j11 = this.f51412c;
        if (j11 < j10) {
            return -1;
        }
        return j11 == j10 ? 0 : 1;
    }

    @Override // le.r
    public final Object getValue() {
        return Long.valueOf(this.f51412c);
    }

    public final int hashCode() {
        long j10 = this.f51412c;
        return this.f51410a.hashCode() + ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // le.n
    public final int n() {
        return 3;
    }

    @Override // le.r
    public final String q(int i10) {
        StringBuilder m = j0.f.m(j0.f.h(r(i10), "number:"));
        m.append(ge.k.a(this.f51412c));
        return m.toString();
    }

    @Override // le.r
    public final r z0(r rVar) {
        return new o(Long.valueOf(this.f51412c), rVar);
    }
}
