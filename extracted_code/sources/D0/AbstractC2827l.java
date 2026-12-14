package d0;

import Rh.C;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: d0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2827l {
    public static final C2822g a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof C2822g) {
                return (C2822g) childAt;
            }
        }
        C2822g c2822g = new C2822g(viewGroup.getContext());
        viewGroup.addView(c2822g);
        return c2822g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewParent] */
    public static final ViewGroup b(View view) {
        while (!(view instanceof ViewGroup)) {
            ?? parent = view.getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(C.q("Couldn't find a valid parent for ", ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?", view).toString());
            }
            view = parent;
        }
        return (ViewGroup) view;
    }
}
