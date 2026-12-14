package le;

import java.util.Map;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class h extends n {

    /* renamed from: c, reason: collision with root package name */
    public final Map f51402c;

    public h(Map map, r rVar) {
        super(rVar);
        this.f51402c = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f51402c.equals(hVar.f51402c) && this.f51410a.equals(hVar.f51410a);
    }

    @Override // le.n
    public final /* bridge */ /* synthetic */ int f(n nVar) {
        return 0;
    }

    @Override // le.r
    public final Object getValue() {
        return this.f51402c;
    }

    public final int hashCode() {
        return this.f51410a.hashCode() + this.f51402c.hashCode();
    }

    @Override // le.n
    public final int n() {
        return 1;
    }

    @Override // le.r
    public final String q(int i10) {
        return r(i10) + "deferredValue:" + this.f51402c;
    }

    @Override // le.r
    public final r z0(r rVar) {
        ge.k.c(AbstractC5192a.H(rVar));
        return new h(this.f51402c, rVar);
    }
}
