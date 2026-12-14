package com.shakebugs.shake.internal;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* loaded from: classes4.dex */
public final class G1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n5 f40092b;

    public /* synthetic */ G1(n5 n5Var, int i10) {
        this.f40091a = i10;
        this.f40092b = n5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ImageView imageView;
        RelativeLayout.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        RelativeLayout.LayoutParams layoutParams5;
        ImageView imageView2;
        RelativeLayout.LayoutParams layoutParams6;
        RelativeLayout.LayoutParams layoutParams7;
        RelativeLayout.LayoutParams layoutParams8;
        RelativeLayout relativeLayout;
        RelativeLayout.LayoutParams layoutParams9;
        switch (this.f40091a) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                n5 n5Var = this.f40092b;
                layoutParams = n5Var.f40868e;
                layoutParams.width = intValue;
                layoutParams2 = n5Var.f40868e;
                layoutParams2.height = intValue;
                imageView = n5Var.f40866c;
                layoutParams3 = n5Var.f40868e;
                imageView.setLayoutParams(layoutParams3);
                break;
            case 1:
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                n5 n5Var2 = this.f40092b;
                layoutParams4 = n5Var2.f40868e;
                layoutParams4.width = intValue2;
                layoutParams5 = n5Var2.f40868e;
                layoutParams5.height = intValue2;
                imageView2 = n5Var2.f40866c;
                layoutParams6 = n5Var2.f40868e;
                imageView2.setLayoutParams(layoutParams6);
                break;
            default:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                n5 n5Var3 = this.f40092b;
                layoutParams7 = n5Var3.f40871h;
                layoutParams7.width = intValue3;
                layoutParams8 = n5Var3.f40871h;
                layoutParams8.height = intValue3;
                relativeLayout = n5Var3.f40870g;
                layoutParams9 = n5Var3.f40871h;
                relativeLayout.setLayoutParams(layoutParams9);
                break;
        }
    }
}
