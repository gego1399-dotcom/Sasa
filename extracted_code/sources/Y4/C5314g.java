package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;

/* renamed from: y4.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5314g extends AnimatorListenerAdapter implements s {

    /* renamed from: a, reason: collision with root package name */
    public final View f58288a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f58289b = false;

    public C5314g(View view) {
        this.f58288a = view;
    }

    @Override // y4.s
    public final void a(u uVar) {
    }

    @Override // y4.s
    public final void b() {
        View view = this.f58288a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? F.f58249a.h(view) : BitmapDescriptorFactory.HUE_RED));
    }

    @Override // y4.s
    public final void c() {
        this.f58288a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // y4.s
    public final void d(u uVar) {
    }

    @Override // y4.s
    public final void e(u uVar) {
    }

    @Override // y4.s
    public final void f(u uVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        F.f58249a.k(this.f58288a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f58288a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f58289b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z5) {
        boolean z6 = this.f58289b;
        View view = this.f58288a;
        if (z6) {
            view.setLayerType(0, null);
        }
        if (z5) {
            return;
        }
        K k10 = F.f58249a;
        k10.k(view, 1.0f);
        k10.getClass();
    }
}
