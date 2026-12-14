package le;

import g0.AbstractC3328c;
import h1.AbstractC3533l;

/* loaded from: classes3.dex */
public final class v extends n {

    /* renamed from: c, reason: collision with root package name */
    public final String f51423c;

    public v(String str, r rVar) {
        super(rVar);
        this.f51423c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f51423c.equals(vVar.f51423c) && this.f51410a.equals(vVar.f51410a);
    }

    @Override // le.n
    public final int f(n nVar) {
        return this.f51423c.compareTo(((v) nVar).f51423c);
    }

    @Override // le.r
    public final Object getValue() {
        return this.f51423c;
    }

    public final int hashCode() {
        return this.f51410a.hashCode() + this.f51423c.hashCode();
    }

    @Override // le.n
    public final int n() {
        return 4;
    }

    @Override // le.r
    public final String q(int i10) {
        int d7 = AbstractC3328c.d(i10);
        String str = this.f51423c;
        if (d7 == 0) {
            return r(i10) + "string:" + str;
        }
        if (d7 != 1) {
            throw new IllegalArgumentException("Invalid hash version for string node: ".concat(AbstractC3533l.D(i10)));
        }
        return r(i10) + "string:" + ge.k.f(str);
    }

    @Override // le.r
    public final r z0(r rVar) {
        return new v(this.f51423c, rVar);
    }
}
