package Kg;

import Ig.E;
import Ig.r;
import Ig.x;
import Ig.y;

/* loaded from: classes4.dex */
public final class b extends r {
    public final r n;

    public b(r rVar) {
        this.n = rVar;
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        if (yVar.d() != x.f8067i) {
            return this.n.fromJson(yVar);
        }
        yVar.c();
        return null;
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        if (obj == null) {
            e10.h();
        } else {
            this.n.toJson(e10, obj);
        }
    }

    public final String toString() {
        return this.n + ".nullSafe()";
    }
}
