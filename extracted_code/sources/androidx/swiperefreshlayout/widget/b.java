package androidx.swiperefreshlayout.widget;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f22531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f22532b;

    public b(e eVar, d dVar) {
        this.f22532b = eVar;
        this.f22531a = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        d dVar = this.f22531a;
        e.d(floatValue, dVar);
        e eVar = this.f22532b;
        eVar.a(floatValue, dVar, false);
        eVar.invalidateSelf();
    }
}
