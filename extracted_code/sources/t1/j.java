package t1;

import S0.AbstractC0880o;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.node.LayoutNode;
import t0.AbstractC4836q;
import y0.x;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final i f55056a = new i();

    public static final boolean a(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect b(y0.j jVar, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        x c2 = y0.g.c(((y0.l) jVar).f57996c);
        C5365c d7 = c2 != null ? y0.g.d(c2) : null;
        if (d7 == null) {
            return null;
        }
        int i10 = (int) d7.f58660a;
        int i11 = iArr[0];
        int i12 = iArr2[0];
        int i13 = (int) d7.f58661b;
        int i14 = iArr[1];
        int i15 = iArr2[1];
        return new Rect((i10 + i11) - i12, (i13 + i14) - i15, (((int) d7.f58662c) + i11) - i12, (((int) d7.f58663d) + i14) - i15);
    }

    public static final View c(AbstractC4836q abstractC4836q) {
        q qVar = AbstractC0880o.g(abstractC4836q.f54998a).n;
        View interopView = qVar != null ? qVar.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    public static final void d(q qVar, LayoutNode layoutNode) {
        long O6 = ((androidx.compose.ui.node.a) layoutNode.f20938E.f14817d).O(0L);
        int round = Math.round(Float.intBitsToFloat((int) (O6 >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (O6 & 4294967295L)));
        qVar.layout(round, round2, qVar.getMeasuredWidth() + round, qVar.getMeasuredHeight() + round2);
    }
}
