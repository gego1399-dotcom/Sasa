package com.oppwa.mobile.connect.checkout.dialog;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes4.dex */
public final /* synthetic */ class P implements TextView.OnEditorActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PaymentInfoFragment f39021b;

    public /* synthetic */ P(PaymentInfoFragment paymentInfoFragment, int i10) {
        this.f39020a = i10;
        this.f39021b = paymentInfoFragment;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        boolean a2;
        boolean a10;
        switch (this.f39020a) {
            case 0:
                a2 = ((BlikPaymentInfoFragment) this.f39021b).a(textView, i10, keyEvent);
                return a2;
            default:
                a10 = ((CardPaymentInfoFragment) this.f39021b).a(textView, i10, keyEvent);
                return a10;
        }
    }
}
