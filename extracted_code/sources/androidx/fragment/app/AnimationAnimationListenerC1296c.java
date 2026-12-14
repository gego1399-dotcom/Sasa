package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class AnimationAnimationListenerC1296c implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f21481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f21482b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f21483c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1298d f21484d;

    public AnimationAnimationListenerC1296c(H0 h02, ViewGroup viewGroup, View view, C1298d c1298d) {
        this.f21481a = h02;
        this.f21482b = viewGroup;
        this.f21483c = view;
        this.f21484d = c1298d;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Intrinsics.d(animation, "animation");
        ViewGroup viewGroup = this.f21482b;
        viewGroup.post(new Ch.b(viewGroup, this.f21483c, this.f21484d, 13));
        if (k0.L(2)) {
            Objects.toString(this.f21481a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        Intrinsics.d(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        Intrinsics.d(animation, "animation");
        if (k0.L(2)) {
            Objects.toString(this.f21481a);
        }
    }
}
