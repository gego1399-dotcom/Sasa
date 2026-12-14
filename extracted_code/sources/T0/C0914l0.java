package T0;

import M0.C0585d;
import android.view.ViewGroup;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import t0.AbstractC4836q;
import z0.C5365c;

/* renamed from: T0.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0914l0 extends AbstractC4836q implements X0.a {

    /* renamed from: o, reason: collision with root package name */
    public ViewGroup f15399o;

    @Override // X0.a
    public final Object m0(NodeCoordinator nodeCoordinator, C0585d c0585d, Cj.c cVar) {
        long O6 = nodeCoordinator.O(0L);
        C5365c c5365c = (C5365c) c0585d.invoke();
        C5365c h6 = c5365c != null ? c5365c.h(O6) : null;
        if (h6 != null) {
            this.f15399o.requestRectangleOnScreen(A0.M.v(h6), false);
        }
        return Unit.INSTANCE;
    }
}
