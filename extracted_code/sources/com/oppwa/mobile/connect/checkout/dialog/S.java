package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class S implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39046a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardPaymentInfoFragment f39047b;

    public /* synthetic */ S(CardPaymentInfoFragment cardPaymentInfoFragment, int i10) {
        this.f39046a = i10;
        this.f39047b = cardPaymentInfoFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39046a) {
            case 0:
                this.f39047b.i(view);
                break;
            case 1:
                this.f39047b.j(view);
                break;
            case 2:
                this.f39047b.g(view);
                break;
            default:
                this.f39047b.h(view);
                break;
        }
    }
}
