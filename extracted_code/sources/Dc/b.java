package Dc;

import android.animation.ValueAnimator;
import android.widget.ProgressBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.shakebugs.shake.internal.h6;

/* loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3495b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f3494a = i10;
        this.f3495b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ProgressBar progressBar;
        switch (this.f3494a) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Tc.g gVar = ((BottomSheetBehavior) this.f3495b).f31180i;
                if (gVar != null) {
                    gVar.l(floatValue);
                    break;
                }
                break;
            case 1:
                ((TextInputLayout) this.f3495b).f31442k1.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                progressBar = ((h6) this.f3495b).f40612p;
                progressBar.setProgress(h6.f40598v);
                h6.f40598v = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                break;
        }
    }
}
