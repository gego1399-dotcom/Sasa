package com.oppwa.mobile.connect.checkout.dialog;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public final /* synthetic */ class l0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39198a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f39199b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39200c;

    public /* synthetic */ l0(ValueAnimator valueAnimator, ViewGroup viewGroup) {
        this.f39199b = valueAnimator;
        this.f39200c = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f39198a) {
            case 0:
                C2692b.a(this.f39199b, (ViewGroup) this.f39200c, valueAnimator);
                break;
            default:
                ((C2696f) this.f39200c).a(this.f39199b, valueAnimator);
                break;
        }
    }

    public /* synthetic */ l0(C2696f c2696f, ValueAnimator valueAnimator) {
        this.f39200c = c2696f;
        this.f39199b = valueAnimator;
    }
}
