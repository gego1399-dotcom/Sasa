package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: androidx.recyclerview.widget.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1376m extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1378n f22264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f22265c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f22266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1382p f22267e;

    public /* synthetic */ C1376m(C1382p c1382p, C1378n c1378n, ViewPropertyAnimator viewPropertyAnimator, View view, int i10) {
        this.f22263a = i10;
        this.f22267e = c1382p;
        this.f22264b = c1378n;
        this.f22265c = viewPropertyAnimator;
        this.f22266d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f22263a) {
            case 0:
                this.f22265c.setListener(null);
                View view = this.f22266d;
                view.setAlpha(1.0f);
                view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                C1378n c1378n = this.f22264b;
                G0 g02 = c1378n.f22268a;
                C1382p c1382p = this.f22267e;
                c1382p.c(g02);
                c1382p.f22293r.remove(c1378n.f22268a);
                c1382p.i();
                break;
            default:
                this.f22265c.setListener(null);
                View view2 = this.f22266d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                view2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                C1378n c1378n2 = this.f22264b;
                G0 g03 = c1378n2.f22269b;
                C1382p c1382p2 = this.f22267e;
                c1382p2.c(g03);
                c1382p2.f22293r.remove(c1378n2.f22269b);
                c1382p2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f22263a) {
            case 0:
                G0 g02 = this.f22264b.f22268a;
                this.f22267e.getClass();
                break;
            default:
                G0 g03 = this.f22264b.f22269b;
                this.f22267e.getClass();
                break;
        }
    }
}
