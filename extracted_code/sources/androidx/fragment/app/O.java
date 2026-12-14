package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final Animation f21454a;

    /* renamed from: b, reason: collision with root package name */
    public final AnimatorSet f21455b;

    public O(Animation animation) {
        this.f21454a = animation;
        this.f21455b = null;
    }

    public O(Animator animator) {
        this.f21454a = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f21455b = animatorSet;
        animatorSet.play(animator);
    }
}
