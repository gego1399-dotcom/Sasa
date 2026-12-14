package com.google.android.material.transformation;

import C1.b;
import R1.W;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;

@Deprecated
/* loaded from: classes3.dex */
public abstract class ExpandableBehavior extends b {
    public ExpandableBehavior() {
    }

    @Override // C1.b
    public abstract boolean f(View view, View view2);

    @Override // C1.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        view2.getClass();
        throw new ClassCastException();
    }

    @Override // C1.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        WeakHashMap weakHashMap = W.f13115a;
        if (!view.isLaidOut()) {
            ArrayList d7 = coordinatorLayout.d(view);
            int size = d7.size();
            for (int i11 = 0; i11 < size; i11++) {
                f(view, (View) d7.get(i11));
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
