package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: androidx.recyclerview.widget.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1374l extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G0 f22255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22256b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f22257c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f22259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1382p f22260f;

    public C1374l(C1382p c1382p, G0 g02, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
        this.f22260f = c1382p;
        this.f22255a = g02;
        this.f22256b = i10;
        this.f22257c = view;
        this.f22258d = i11;
        this.f22259e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i10 = this.f22256b;
        View view = this.f22257c;
        if (i10 != 0) {
            view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        }
        if (this.f22258d != 0) {
            view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f22259e.setListener(null);
        C1382p c1382p = this.f22260f;
        G0 g02 = this.f22255a;
        c1382p.c(g02);
        c1382p.f22291p.remove(g02);
        c1382p.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f22260f.getClass();
    }
}
