package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class H implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f21987a;

    /* renamed from: b, reason: collision with root package name */
    public final float f21988b;

    /* renamed from: c, reason: collision with root package name */
    public final float f21989c;

    /* renamed from: d, reason: collision with root package name */
    public final float f21990d;

    /* renamed from: e, reason: collision with root package name */
    public final G0 f21991e;

    /* renamed from: f, reason: collision with root package name */
    public final int f21992f;

    /* renamed from: g, reason: collision with root package name */
    public final ValueAnimator f21993g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21994h;

    /* renamed from: i, reason: collision with root package name */
    public float f21995i;

    /* renamed from: j, reason: collision with root package name */
    public float f21996j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f21997k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f21998l = false;
    public float m;
    public final /* synthetic */ int n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ G0 f21999o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ M f22000p;

    public H(M m, G0 g02, int i10, float f6, float f10, float f11, float f12, int i11, G0 g03) {
        this.f22000p = m;
        this.n = i11;
        this.f21999o = g03;
        this.f21992f = i10;
        this.f21991e = g02;
        this.f21987a = f6;
        this.f21988b = f10;
        this.f21989c = f11;
        this.f21990d = f12;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        this.f21993g = ofFloat;
        ofFloat.addUpdateListener(new A(1, this));
        ofFloat.setTarget(g02.itemView);
        ofFloat.addListener(this);
        this.m = BitmapDescriptorFactory.HUE_RED;
    }

    public final void a(Animator animator) {
        if (!this.f21998l) {
            this.f21991e.setIsRecyclable(true);
        }
        this.f21998l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.f21997k) {
            return;
        }
        int i10 = this.n;
        G0 g02 = this.f21999o;
        M m = this.f22000p;
        if (i10 <= 0) {
            m.m.clearView(m.f22031r, g02);
        } else {
            m.f22016a.add(g02.itemView);
            this.f21994h = true;
            if (i10 > 0) {
                m.f22031r.post(new Dc.a(m, this, i10, 2));
            }
        }
        View view = m.f22035w;
        View view2 = g02.itemView;
        if (view == view2) {
            m.k(view2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
