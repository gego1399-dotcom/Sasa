package Fc;

import Wc.j;
import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5112a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5113b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f5112a = i10;
        this.f5113b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f5112a) {
            case 0:
                d dVar = (d) this.f5113b;
                dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dVar.f5125j.setAlpha((int) (255.0f * floatValue));
                dVar.f5136x = floatValue;
                break;
            default:
                j jVar = (j) this.f5113b;
                jVar.getClass();
                jVar.f17915d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
