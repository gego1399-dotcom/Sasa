package S0;

import androidx.compose.ui.node.LayoutNode;
import mi.AbstractC4307q;
import q1.AbstractC4635g;
import q1.C4634f;

/* loaded from: classes3.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final C4634f f14676a = AbstractC4635g.a();

    public static final u0 a(LayoutNode layoutNode) {
        u0 u0Var = layoutNode.m;
        if (u0Var != null) {
            return u0Var;
        }
        throw AbstractC4307q.j("LayoutNode should be attached to an owner");
    }
}
