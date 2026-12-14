package com.google.android.material.floatingactionbutton;

import C1.b;
import C1.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public class FloatingActionButton$BaseBehavior<T> extends b {
    public FloatingActionButton$BaseBehavior() {
    }

    @Override // C1.b
    public final boolean e(View view) {
        throw new ClassCastException();
    }

    @Override // C1.b
    public final void g(e eVar) {
        if (eVar.f2219h == 0) {
            eVar.f2219h = 80;
        }
    }

    @Override // C1.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        throw new ClassCastException();
    }

    @Override // C1.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        throw new ClassCastException();
    }

    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58503j);
        obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
    }
}
