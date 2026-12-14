package Kg;

import Ig.C0533t;
import Ig.E;
import Ig.r;
import Ig.x;
import Ig.y;

/* loaded from: classes4.dex */
public final class a extends r {
    public final r n;

    public a(r rVar) {
        this.n = rVar;
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        if (yVar.d() != x.f8067i) {
            return this.n.fromJson(yVar);
        }
        throw new C0533t("Unexpected null at " + yVar.a());
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        if (obj != null) {
            this.n.toJson(e10, obj);
        } else {
            throw new C0533t("Unexpected null at " + e10.f());
        }
    }

    public final String toString() {
        return this.n + ".nonNull()";
    }
}
