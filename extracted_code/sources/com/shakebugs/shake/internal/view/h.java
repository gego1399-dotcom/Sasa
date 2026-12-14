package com.shakebugs.shake.internal.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.shakebugs.shake.internal.n5;

/* loaded from: classes4.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41351a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f41352b;

    public /* synthetic */ h(View view, int i10) {
        this.f41351a = i10;
        this.f41352b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f41351a) {
            case 0:
                ((ImageView) this.f41352b).setRotation(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                ((ImageView) this.f41352b).setRotation(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                n5 n5Var = (n5) this.f41352b;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) n5Var.getLayoutParams();
                layoutParams.rightMargin = intValue;
                n5Var.setLayoutParams(layoutParams);
                break;
        }
    }
}
