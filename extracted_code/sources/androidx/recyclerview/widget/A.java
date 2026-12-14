package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class A implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21914b;

    public /* synthetic */ A(int i10, Object obj) {
        this.f21913a = i10;
        this.f21914b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f21913a) {
            case 0:
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                B b7 = (B) this.f21914b;
                b7.f21921c.setAlpha(floatValue);
                b7.f21922d.setAlpha(floatValue);
                b7.f21935s.invalidate();
                break;
            default:
                ((H) this.f21914b).m = valueAnimator.getAnimatedFraction();
                break;
        }
    }
}
