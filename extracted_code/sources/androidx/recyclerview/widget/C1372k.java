package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: androidx.recyclerview.widget.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1372k extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22250a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G0 f22251b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f22252c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f22253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1382p f22254e;

    public C1372k(C1382p c1382p, G0 g02, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f22254e = c1382p;
        this.f22251b = g02;
        this.f22253d = viewPropertyAnimator;
        this.f22252c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f22250a) {
            case 1:
                this.f22252c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f22250a) {
            case 0:
                this.f22253d.setListener(null);
                this.f22252c.setAlpha(1.0f);
                C1382p c1382p = this.f22254e;
                G0 g02 = this.f22251b;
                c1382p.c(g02);
                c1382p.f22292q.remove(g02);
                c1382p.i();
                break;
            default:
                this.f22253d.setListener(null);
                C1382p c1382p2 = this.f22254e;
                G0 g03 = this.f22251b;
                c1382p2.c(g03);
                c1382p2.f22290o.remove(g03);
                c1382p2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f22250a) {
            case 0:
                this.f22254e.getClass();
                break;
            default:
                this.f22254e.getClass();
                break;
        }
    }

    public C1372k(C1382p c1382p, G0 g02, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f22254e = c1382p;
        this.f22251b = g02;
        this.f22252c = view;
        this.f22253d = viewPropertyAnimator;
    }
}
