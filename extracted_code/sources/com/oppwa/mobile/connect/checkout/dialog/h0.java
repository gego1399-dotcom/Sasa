package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class h0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39182a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PaymentInfoFragment f39183b;

    public /* synthetic */ h0(PaymentInfoFragment paymentInfoFragment, int i10) {
        this.f39182a = i10;
        this.f39183b = paymentInfoFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39182a) {
            case 0:
                this.f39183b.a(view);
                break;
            default:
                this.f39183b.c(view);
                break;
        }
    }
}
