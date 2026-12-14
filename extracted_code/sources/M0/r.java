package M0;

import S0.AbstractC0882q;
import T0.AbstractC0931u0;
import T0.C0930u;

/* loaded from: classes3.dex */
public final class r extends AbstractC0590i {
    @Override // M0.AbstractC0590i
    public final void L0(t tVar) {
        u uVar = (u) AbstractC0882q.e(this, AbstractC0931u0.u);
        if (uVar != null) {
            C0930u c0930u = (C0930u) uVar;
            if (tVar == null) {
                t.f10021a.getClass();
                tVar = v.f10022a;
            }
            T0.L.f15261a.a(c0930u.f15461b, tVar);
        }
    }

    @Override // M0.AbstractC0590i
    public final boolean N0(int i10) {
        return (i10 == 3 || i10 == 4) ? false : true;
    }

    @Override // S0.I0
    public final /* bridge */ /* synthetic */ Object g() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }
}
