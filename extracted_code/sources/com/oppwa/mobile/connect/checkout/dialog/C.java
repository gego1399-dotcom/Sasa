package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import com.oppwa.mobile.connect.checkout.meta.PaymentDetails;

/* loaded from: classes4.dex */
public final /* synthetic */ class C implements androidx.lifecycle.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38849b;

    public /* synthetic */ C(int i10, Object obj) {
        this.f38848a = i10;
        this.f38849b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void a(Object obj) {
        switch (this.f38848a) {
            case 0:
                ((BaseActivity) this.f38849b).a((PaymentDetails) obj);
                break;
            case 1:
                ((BlikPaymentInfoFragment) this.f38849b).b((Bundle) obj);
                break;
            default:
                ((CheckoutViewModel) this.f38849b).a((TransactionResult) obj);
                break;
        }
    }
}
