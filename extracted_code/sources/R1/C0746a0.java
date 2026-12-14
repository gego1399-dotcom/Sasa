package R1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import y.C5263f;

/* renamed from: R1.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0746a0 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13128b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13129c;

    public /* synthetic */ C0746a0(int i10, View view, Object obj) {
        this.f13127a = i10;
        this.f13129c = obj;
        this.f13128b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f13127a) {
            case 0:
                ((InterfaceC0750c0) this.f13129c).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f13127a) {
            case 0:
                ((InterfaceC0750c0) this.f13129c).onAnimationEnd();
                break;
            case 1:
                m0 m0Var = (m0) this.f13129c;
                m0Var.f13183a.e(1.0f);
                C0760h0.f((View) this.f13128b, m0Var);
                break;
            default:
                ((C5263f) this.f13129c).remove(animator);
                ((y4.u) this.f13128b).n.remove(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f13127a) {
            case 0:
                ((InterfaceC0750c0) this.f13129c).onAnimationStart();
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                ((y4.u) this.f13128b).n.add(animator);
                break;
        }
    }

    public C0746a0(y4.u uVar, C5263f c5263f) {
        this.f13127a = 2;
        this.f13128b = uVar;
        this.f13129c = c5263f;
    }
}
