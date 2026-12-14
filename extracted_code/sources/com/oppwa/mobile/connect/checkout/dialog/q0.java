package com.oppwa.mobile.connect.checkout.dialog;

import android.animation.ValueAnimator;

/* loaded from: classes4.dex */
public final /* synthetic */ class q0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39233b;

    public /* synthetic */ q0(int i10, Object obj) {
        this.f39232a = i10;
        this.f39233b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39232a) {
            case 0:
                ((C2696f) this.f39233b).i();
                break;
            case 1:
                ((CardBrandSelectionLayout) this.f39233b).a();
                break;
            case 2:
                ((IdealPaymentInfoFragment) this.f39233b).l();
                break;
            case 3:
                ((IkanoOiPaymentInfoFragment) this.f39233b).g();
                break;
            case 4:
                ((KlarnaPaymentInfoFragment) this.f39233b).f();
                break;
            case 5:
                ((androidx.fragment.app.N) this.f39233b).finish();
                break;
            default:
                ((ValueAnimator) this.f39233b).start();
                break;
        }
    }
}
