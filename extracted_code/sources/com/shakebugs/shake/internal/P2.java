package com.shakebugs.shake.internal;

import android.animation.ValueAnimator;

/* loaded from: classes4.dex */
public final /* synthetic */ class P2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40194a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y9 f40195b;

    public /* synthetic */ P2(y9 y9Var, int i10) {
        this.f40194a = i10;
        this.f40195b = y9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f40194a) {
            case 0:
                y9.b(this.f40195b, valueAnimator);
                break;
            default:
                y9.a(this.f40195b, valueAnimator);
                break;
        }
    }
}
