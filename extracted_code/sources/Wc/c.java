package Wc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f17863b;

    public /* synthetic */ c(d dVar, int i10) {
        this.f17862a = i10;
        this.f17863b = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f17862a) {
            case 1:
                this.f17863b.f17913b.h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f17862a) {
            case 0:
                this.f17863b.f17913b.h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
