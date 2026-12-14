package com.google.android.material.appbar;

import R1.C0747b;
import S1.f;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes3.dex */
public final class b extends C0747b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f31125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f31126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f31127f;

    public b(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f31127f = baseBehavior;
        this.f31125d = appBarLayout;
        this.f31126e = coordinatorLayout;
    }

    @Override // R1.C0747b
    public final void e(View view, f fVar) {
        this.f13131a.onInitializeAccessibilityNodeInfo(view, fVar.f14924a);
        fVar.i(ScrollView.class.getName());
        AppBarLayout appBarLayout = this.f31125d;
        if (appBarLayout.getTotalScrollRange() == 0) {
            return;
        }
        CoordinatorLayout coordinatorLayout = this.f31126e;
        AppBarLayout.BaseBehavior baseBehavior = this.f31127f;
        View B10 = AppBarLayout.BaseBehavior.B(baseBehavior, coordinatorLayout);
        if (B10 == null) {
            return;
        }
        int childCount = appBarLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((Ac.c) appBarLayout.getChildAt(i10).getLayoutParams()).f725a != 0) {
                if (baseBehavior.y() != (-appBarLayout.getTotalScrollRange())) {
                    fVar.b(S1.c.f14913h);
                    fVar.n(true);
                }
                if (baseBehavior.y() != 0) {
                    if (!B10.canScrollVertically(-1)) {
                        fVar.b(S1.c.f14914i);
                        fVar.n(true);
                        return;
                    } else {
                        if ((-appBarLayout.getDownNestedPreScrollRange()) != 0) {
                            fVar.b(S1.c.f14914i);
                            fVar.n(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // R1.C0747b
    public final boolean h(View view, int i10, Bundle bundle) {
        AppBarLayout appBarLayout = this.f31125d;
        if (i10 == 4096) {
            appBarLayout.setExpanded(false);
            return true;
        }
        if (i10 != 8192) {
            return super.h(view, i10, bundle);
        }
        AppBarLayout.BaseBehavior baseBehavior = this.f31127f;
        if (baseBehavior.y() != 0) {
            CoordinatorLayout coordinatorLayout = this.f31126e;
            View B10 = AppBarLayout.BaseBehavior.B(baseBehavior, coordinatorLayout);
            if (!B10.canScrollVertically(-1)) {
                appBarLayout.setExpanded(true);
                return true;
            }
            int i11 = -appBarLayout.getDownNestedPreScrollRange();
            if (i11 != 0) {
                baseBehavior.E(coordinatorLayout, this.f31125d, B10, i11, new int[]{0, 0});
                return true;
            }
        }
        return false;
    }
}
