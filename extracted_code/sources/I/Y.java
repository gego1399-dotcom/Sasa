package I;

import S0.x0;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class Y extends AbstractC4836q implements x0 {

    /* renamed from: o, reason: collision with root package name */
    public float f6778o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6779p;

    @Override // S0.x0
    public final Object M(InterfaceC4633e interfaceC4633e, Object obj) {
        f0 f0Var = obj instanceof f0 ? (f0) obj : null;
        if (f0Var == null) {
            f0Var = new f0();
        }
        f0Var.f6810a = this.f6778o;
        f0Var.f6811b = this.f6779p;
        return f0Var;
    }
}
