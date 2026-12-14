package com.oppwa.mobile.connect.checkout.dialog.fragment;

import android.view.View;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.oppwa.mobile.connect.checkout.dialog.fragment.card.CardPaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction;
import com.oppwa.mobile.connect.payment.BillingAddress;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39129a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39130b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39131c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f39129a = i10;
        this.f39130b = obj;
        this.f39131c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39129a) {
            case 0:
                ((PaymentDetailsFragment) this.f39130b).b((PaymentDetailsUiComponentInteraction) this.f39131c, view);
                break;
            case 1:
                ((CardPaymentDetailsFragment) this.f39130b).a((BillingAddress) this.f39131c, view);
                break;
            default:
                InAppMessageFullView.resetMessageMargins$lambda$3$lambda$2((InAppMessageFullView) this.f39130b, (View) this.f39131c, view);
                break;
        }
    }
}
