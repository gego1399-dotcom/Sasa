package R1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* renamed from: R1.e0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0754e0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f13144a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0 f13145b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0 f13146c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f13148e;

    public C0754e0(m0 m0Var, H0 h02, H0 h03, int i10, View view) {
        this.f13144a = m0Var;
        this.f13145b = h02;
        this.f13146c = h03;
        this.f13147d = i10;
        this.f13148e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        m0 m0Var = this.f13144a;
        AbstractC0768l0 abstractC0768l0 = m0Var.f13183a;
        abstractC0768l0.e(animatedFraction);
        H0 h02 = this.f13145b;
        E0 e02 = h02.f13098a;
        float c2 = abstractC0768l0.c();
        PathInterpolator pathInterpolator = C0760h0.f13165e;
        int i10 = Build.VERSION.SDK_INT;
        v0 u0Var = i10 >= 36 ? new u0(h02) : i10 >= 35 ? new t0(h02) : i10 >= 34 ? new s0(h02) : i10 >= 31 ? new r0(h02) : i10 >= 30 ? new q0(h02) : i10 >= 29 ? new p0(h02) : new n0(h02);
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((this.f13147d & i11) == 0) {
                u0Var.d(i11, e02.i(i11));
            } else {
                I1.b i12 = e02.i(i11);
                I1.b i13 = this.f13146c.f13098a.i(i11);
                float f6 = 1.0f - c2;
                u0Var.d(i11, H0.e(i12, (int) (((i12.f6917a - i13.f6917a) * f6) + 0.5d), (int) (((i12.f6918b - i13.f6918b) * f6) + 0.5d), (int) (((i12.f6919c - i13.f6919c) * f6) + 0.5d), (int) (((i12.f6920d - i13.f6920d) * f6) + 0.5d)));
            }
        }
        C0760h0.h(this.f13148e, u0Var.b(), Collections.singletonList(m0Var));
    }
}
