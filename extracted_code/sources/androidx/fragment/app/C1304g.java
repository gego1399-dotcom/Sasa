package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import e.C3080a;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1304g extends G0 {

    /* renamed from: c, reason: collision with root package name */
    public final C1300e f21500c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f21501d;

    public C1304g(C1300e c1300e) {
        this.f21500c = c1300e;
    }

    @Override // androidx.fragment.app.G0
    public final void c(ViewGroup container) {
        Intrinsics.d(container, "container");
        AnimatorSet animatorSet = this.f21501d;
        C1300e c1300e = this.f21500c;
        if (animatorSet == null) {
            c1300e.f21510a.c(this);
            return;
        }
        H0 h02 = c1300e.f21510a;
        if (h02.f21441g) {
            C1308i.f21506a.a(animatorSet);
        } else {
            animatorSet.end();
        }
        if (k0.L(2)) {
            h02.toString();
        }
    }

    @Override // androidx.fragment.app.G0
    public final void d(ViewGroup container) {
        Intrinsics.d(container, "container");
        H0 h02 = this.f21500c.f21510a;
        AnimatorSet animatorSet = this.f21501d;
        if (animatorSet == null) {
            h02.c(this);
            return;
        }
        animatorSet.start();
        if (k0.L(2)) {
            Objects.toString(h02);
        }
    }

    @Override // androidx.fragment.app.G0
    public final void e(C3080a c3080a, ViewGroup container) {
        Intrinsics.d(container, "container");
        H0 h02 = this.f21500c.f21510a;
        AnimatorSet animatorSet = this.f21501d;
        if (animatorSet == null) {
            h02.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !h02.f21437c.mTransitioning) {
            return;
        }
        if (k0.L(2)) {
            h02.toString();
        }
        long a2 = C1306h.f21505a.a(animatorSet);
        long j10 = (long) (c3080a.f43061c * a2);
        if (j10 == 0) {
            j10 = 1;
        }
        if (j10 == a2) {
            j10 = a2 - 1;
        }
        if (k0.L(2)) {
            animatorSet.toString();
            h02.toString();
        }
        C1308i.f21506a.b(animatorSet, j10);
    }

    @Override // androidx.fragment.app.G0
    public final void f(ViewGroup container) {
        C1304g c1304g;
        Intrinsics.d(container, "container");
        C1300e c1300e = this.f21500c;
        if (c1300e.b()) {
            return;
        }
        Context context = container.getContext();
        Intrinsics.c(context, "context");
        O c2 = c1300e.c(context);
        this.f21501d = c2 != null ? c2.f21455b : null;
        H0 h02 = c1300e.f21510a;
        I i10 = h02.f21437c;
        boolean z5 = h02.f21435a == 3;
        View view = i10.mView;
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f21501d;
        if (animatorSet != null) {
            c1304g = this;
            animatorSet.addListener(new C1302f(container, view, z5, h02, c1304g));
        } else {
            c1304g = this;
        }
        AnimatorSet animatorSet2 = c1304g.f21501d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
