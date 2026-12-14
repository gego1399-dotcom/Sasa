package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class M extends AnimatorListenerAdapter implements s {

    /* renamed from: a, reason: collision with root package name */
    public final View f58255a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58256b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f58257c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f58259e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f58260f = false;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f58258d = true;

    public M(View view, int i10) {
        this.f58255a = view;
        this.f58256b = i10;
        this.f58257c = (ViewGroup) view.getParent();
        g(true);
    }

    @Override // y4.s
    public final void a(u uVar) {
    }

    @Override // y4.s
    public final void b() {
        g(false);
        if (this.f58260f) {
            return;
        }
        F.b(this.f58255a, this.f58256b);
    }

    @Override // y4.s
    public final void c() {
        g(true);
        if (this.f58260f) {
            return;
        }
        F.b(this.f58255a, 0);
    }

    @Override // y4.s
    public final void d(u uVar) {
        uVar.B(this);
    }

    @Override // y4.s
    public final void e(u uVar) {
    }

    public final void g(boolean z5) {
        ViewGroup viewGroup;
        if (!this.f58258d || this.f58259e == z5 || (viewGroup = this.f58257c) == null) {
            return;
        }
        this.f58259e = z5;
        q8.c.e(viewGroup, z5);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f58260f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f58260f) {
            F.b(this.f58255a, this.f58256b);
            ViewGroup viewGroup = this.f58257c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z5) {
        if (z5) {
            F.b(this.f58255a, 0);
            ViewGroup viewGroup = this.f58257c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z5) {
        if (z5) {
            return;
        }
        if (!this.f58260f) {
            F.b(this.f58255a, this.f58256b);
            ViewGroup viewGroup = this.f58257c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }
}
