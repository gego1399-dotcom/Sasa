package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class j0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFragment f39189b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39190c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39191d;

    public /* synthetic */ j0(BaseFragment baseFragment, Object obj, Object obj2, int i10) {
        this.f39188a = i10;
        this.f39189b = baseFragment;
        this.f39190c = obj;
        this.f39191d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39188a) {
            case 0:
                ((PaymentMethodSelectionFragment) this.f39189b).a((View) this.f39190c, (C2696f) this.f39191d);
                break;
            default:
                ((KlarnaInlinePaymentInfoFragment) this.f39189b).b((String) this.f39190c, (String) this.f39191d);
                break;
        }
    }
}
