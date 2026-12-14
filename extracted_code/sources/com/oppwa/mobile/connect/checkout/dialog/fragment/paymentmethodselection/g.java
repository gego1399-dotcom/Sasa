package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements BaseRecyclerViewAdapter.OnItemSelectedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentMethodSelectionUiComponentInteraction f39171a;

    public /* synthetic */ g(PaymentMethodSelectionUiComponentInteraction paymentMethodSelectionUiComponentInteraction) {
        this.f39171a = paymentMethodSelectionUiComponentInteraction;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter.OnItemSelectedListener
    public final void onItemSelected(Object obj) {
        this.f39171a.onPaymentMethodSelected((PaymentMethod) obj);
    }
}
