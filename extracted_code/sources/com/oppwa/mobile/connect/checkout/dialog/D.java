package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.View;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class D implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38891a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38892b;

    public /* synthetic */ D(int i10, Object obj) {
        this.f38891a = i10;
        this.f38892b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f38891a) {
            case 0:
                ((Bundle) this.f38892b).putParcelable("checkoutInfo", (CheckoutInfo) obj);
                break;
            case 1:
                ((BillingAddressFragment) this.f38892b).a((androidx.fragment.app.I) obj);
                break;
            default:
                PaymentInfoFragment.a((androidx.fragment.app.N) this.f38892b, (View) obj);
                break;
        }
    }
}
