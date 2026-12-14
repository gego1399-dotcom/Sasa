package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class O implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39011b;

    public /* synthetic */ O(int i10, Object obj) {
        this.f39010a = i10;
        this.f39011b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        switch (this.f39010a) {
            case 0:
                ((BlikPaymentInfoFragment) this.f39011b).a(view, z5);
                break;
            case 1:
                ((CardPaymentInfoFragment) this.f39011b).a(view, z5);
                break;
            default:
                ((InputLayout) this.f39011b).a(view, z5);
                break;
        }
    }
}
