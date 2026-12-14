package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class N extends AnimatorListenerAdapter implements s {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f58261a;

    /* renamed from: b, reason: collision with root package name */
    public final View f58262b;

    /* renamed from: c, reason: collision with root package name */
    public final View f58263c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f58264d = true;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C5315h f58265e;

    public N(C5315h c5315h, ViewGroup viewGroup, View view, View view2) {
        this.f58265e = c5315h;
        this.f58261a = viewGroup;
        this.f58262b = view;
        this.f58263c = view2;
    }

    @Override // y4.s
    public final void a(u uVar) {
        if (this.f58264d) {
            g();
        }
    }

    @Override // y4.s
    public final void b() {
    }

    @Override // y4.s
    public final void c() {
    }

    @Override // y4.s
    public final void d(u uVar) {
        uVar.B(this);
    }

    @Override // y4.s
    public final void e(u uVar) {
    }

    public final void g() {
        this.f58263c.setTag(R.id.save_overlay_view, null);
        this.f58261a.getOverlay().remove(this.f58262b);
        this.f58264d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f58261a.getOverlay().remove(this.f58262b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f58262b;
        if (view.getParent() == null) {
            this.f58261a.getOverlay().add(view);
        } else {
            this.f58265e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z5) {
        if (z5) {
            View view = this.f58263c;
            View view2 = this.f58262b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f58261a.getOverlay().add(view2);
            this.f58264d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z5) {
        if (z5) {
            return;
        }
        g();
    }
}
