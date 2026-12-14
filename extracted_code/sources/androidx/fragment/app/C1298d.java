package androidx.fragment.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1298d extends G0 {

    /* renamed from: c, reason: collision with root package name */
    public final C1300e f21489c;

    public C1298d(C1300e c1300e) {
        this.f21489c = c1300e;
    }

    @Override // androidx.fragment.app.G0
    public final void c(ViewGroup container) {
        Intrinsics.d(container, "container");
        C1300e c1300e = this.f21489c;
        H0 h02 = c1300e.f21510a;
        View view = h02.f21437c.mView;
        view.clearAnimation();
        container.endViewTransition(view);
        c1300e.f21510a.c(this);
        if (k0.L(2)) {
            h02.toString();
        }
    }

    @Override // androidx.fragment.app.G0
    public final void d(ViewGroup container) {
        Intrinsics.d(container, "container");
        C1300e c1300e = this.f21489c;
        H0 h02 = c1300e.f21510a;
        if (c1300e.b()) {
            h02.c(this);
            return;
        }
        Context context = container.getContext();
        View view = h02.f21437c.mView;
        Intrinsics.c(context, "context");
        O c2 = c1300e.c(context);
        if (c2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = c2.f21454a;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (h02.f21435a != 1) {
            view.startAnimation(animation);
            h02.c(this);
            return;
        }
        container.startViewTransition(view);
        P p10 = new P(animation, container, view);
        p10.setAnimationListener(new AnimationAnimationListenerC1296c(h02, container, view, this));
        view.startAnimation(p10);
        if (k0.L(2)) {
            h02.toString();
        }
    }
}
