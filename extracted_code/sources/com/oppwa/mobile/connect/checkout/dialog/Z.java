package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class Z implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FingerprintAuthDialogFragment f39072b;

    public /* synthetic */ Z(FingerprintAuthDialogFragment fingerprintAuthDialogFragment, int i10) {
        this.f39071a = i10;
        this.f39072b = fingerprintAuthDialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39071a) {
            case 0:
                this.f39072b.b(view);
                break;
            default:
                this.f39072b.a(view);
                break;
        }
    }
}
