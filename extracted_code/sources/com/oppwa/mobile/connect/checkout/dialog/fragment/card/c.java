package com.oppwa.mobile.connect.checkout.dialog.fragment.card;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39139a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardPaymentDetailsFragment f39140b;

    public /* synthetic */ c(CardPaymentDetailsFragment cardPaymentDetailsFragment, int i10) {
        this.f39139a = i10;
        this.f39140b = cardPaymentDetailsFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39139a) {
            case 0:
                this.f39140b.d(view);
                break;
            default:
                this.f39140b.c(view);
                break;
        }
    }
}
