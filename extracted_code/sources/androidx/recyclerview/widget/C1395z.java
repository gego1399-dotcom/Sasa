package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: androidx.recyclerview.widget.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1395z extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f22340a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f22341b;

    public C1395z(B b7) {
        this.f22341b = b7;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f22340a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f22340a) {
            this.f22340a = false;
            return;
        }
        B b7 = this.f22341b;
        if (((Float) b7.f21941z.getAnimatedValue()).floatValue() == BitmapDescriptorFactory.HUE_RED) {
            b7.f21917A = 0;
            b7.f(0);
        } else {
            b7.f21917A = 2;
            b7.f21935s.invalidate();
        }
    }
}
