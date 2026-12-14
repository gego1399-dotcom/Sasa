package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1302f extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f21495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f21496b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21497c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0 f21498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1304g f21499e;

    public C1302f(ViewGroup viewGroup, View view, boolean z5, H0 h02, C1304g c1304g) {
        this.f21495a = viewGroup;
        this.f21496b = view;
        this.f21497c = z5;
        this.f21498d = h02;
        this.f21499e = c1304g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        Intrinsics.d(anim, "anim");
        ViewGroup viewGroup = this.f21495a;
        View viewToAnimate = this.f21496b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z5 = this.f21497c;
        H0 h02 = this.f21498d;
        if (z5) {
            int i10 = h02.f21435a;
            Intrinsics.c(viewToAnimate, "viewToAnimate");
            Re.j.b(i10, viewToAnimate, viewGroup);
        }
        C1304g c1304g = this.f21499e;
        c1304g.f21500c.f21510a.c(c1304g);
        if (k0.L(2)) {
            Objects.toString(h02);
        }
    }
}
