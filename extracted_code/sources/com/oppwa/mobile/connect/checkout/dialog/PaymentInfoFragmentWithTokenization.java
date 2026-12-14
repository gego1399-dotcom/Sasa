package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.meta.CheckoutStorePaymentDetailsMode;

/* loaded from: classes4.dex */
public abstract class PaymentInfoFragmentWithTokenization extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private CheckBox f39033o;

    private boolean e() {
        return CheckoutConstants.ENDPOINT_REGISTRATION.equals(this.f39025e.getEndpoint()) || CheckoutConstants.ENDPOINT_OMNITOKEN.equals(this.f39025e.getEndpoint());
    }

    public boolean f() {
        if (e() || this.f39024d.getStorePaymentDetailsMode() != CheckoutStorePaymentDetailsMode.ALWAYS) {
            return this.f39033o.isChecked();
        }
        return true;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39033o = (CheckBox) view.findViewById(R.id.store_payment_info_checkbox);
        if (e()) {
            this.f39032l.setText(R.string.checkout_layout_text_register);
        } else if (this.f39024d.getStorePaymentDetailsMode() == CheckoutStorePaymentDetailsMode.PROMPT && this.f39028h == null) {
            view.findViewById(R.id.store_payment_info_layout).setVisibility(0);
        }
    }
}
