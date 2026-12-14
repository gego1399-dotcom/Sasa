package I;

import S0.x0;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;
import t0.C4827h;

/* loaded from: classes3.dex */
public final class O extends AbstractC4836q implements x0 {

    /* renamed from: o, reason: collision with root package name */
    public C4827h f6753o;

    @Override // S0.x0
    public final Object M(InterfaceC4633e interfaceC4633e, Object obj) {
        f0 f0Var = obj instanceof f0 ? (f0) obj : null;
        if (f0Var == null) {
            f0Var = new f0();
        }
        f0Var.f6812c = new C0478v(this.f6753o);
        return f0Var;
    }
}
