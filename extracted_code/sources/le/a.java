package le;

/* loaded from: classes3.dex */
public final class a extends n {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f51387c;

    public a(Boolean bool, r rVar) {
        super(rVar);
        this.f51387c = bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f51387c == aVar.f51387c && this.f51410a.equals(aVar.f51410a);
    }

    @Override // le.n
    public final int f(n nVar) {
        boolean z5 = ((a) nVar).f51387c;
        boolean z6 = this.f51387c;
        if (z6 == z5) {
            return 0;
        }
        return z6 ? 1 : -1;
    }

    @Override // le.r
    public final Object getValue() {
        return Boolean.valueOf(this.f51387c);
    }

    public final int hashCode() {
        return this.f51410a.hashCode() + (this.f51387c ? 1 : 0);
    }

    @Override // le.n
    public final int n() {
        return 2;
    }

    @Override // le.r
    public final String q(int i10) {
        return r(i10) + "boolean:" + this.f51387c;
    }

    @Override // le.r
    public final r z0(r rVar) {
        return new a(Boolean.valueOf(this.f51387c), rVar);
    }
}
