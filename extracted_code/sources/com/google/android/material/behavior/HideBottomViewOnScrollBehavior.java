package com.google.android.material.behavior;

import Bc.a;
import C1.b;
import Ol.d;
import Rh.C;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.talabat.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* renamed from: b, reason: collision with root package name */
    public int f31129b;

    /* renamed from: c, reason: collision with root package name */
    public int f31130c;

    /* renamed from: d, reason: collision with root package name */
    public TimeInterpolator f31131d;

    /* renamed from: e, reason: collision with root package name */
    public TimeInterpolator f31132e;

    /* renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f31135h;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f31128a = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public int f31133f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f31134g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // C1.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.f31133f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f31129b = d.L(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f31130c = d.L(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f31131d = d.M(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC5415a.f59146d);
        this.f31132e = d.M(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC5415a.f59145c);
        return false;
    }

    @Override // C1.b
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f31128a;
        if (i10 > 0) {
            if (this.f31134g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f31135h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f31134g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                throw C.h(it);
            }
            this.f31135h = view.animate().translationY(this.f31133f).setInterpolator(this.f31132e).setDuration(this.f31130c).setListener(new a(0, this));
            return;
        }
        if (i10 >= 0 || this.f31134g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f31135h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f31134g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw C.h(it2);
        }
        this.f31135h = view.animate().translationY(0).setInterpolator(this.f31131d).setDuration(this.f31129b).setListener(new a(0, this));
    }

    @Override // C1.b
    public boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11) {
        return i10 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
