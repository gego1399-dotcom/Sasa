package G6;

import B.W0;
import E6.E;
import E6.o;

/* loaded from: classes3.dex */
public final class f extends W0 {

    /* renamed from: d, reason: collision with root package name */
    public o f5567d;

    @Override // B.W0
    public final int d(Object obj) {
        E e10 = (E) obj;
        if (e10 == null) {
            return 1;
        }
        return e10.getSize();
    }

    @Override // B.W0
    public final void e(Object obj, Object obj2) {
        E e10 = (E) obj2;
        o oVar = this.f5567d;
        if (oVar == null || e10 == null) {
            return;
        }
        oVar.f4080e.i(e10, true);
    }
}
