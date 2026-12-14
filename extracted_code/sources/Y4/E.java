package y4;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public abstract class E {
    public static int a(ViewGroup viewGroup, int i10) {
        return viewGroup.getChildDrawingOrder(i10);
    }

    public static void b(ViewGroup viewGroup, boolean z5) {
        viewGroup.suppressLayout(z5);
    }
}
