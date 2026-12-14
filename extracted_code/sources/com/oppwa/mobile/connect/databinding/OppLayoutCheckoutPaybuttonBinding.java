package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutButton;

/* loaded from: classes4.dex */
public final class OppLayoutCheckoutPaybuttonBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final FrameLayout f39509a;
    public final FrameLayout connectCheckoutInsertPaymentDataFooter;
    public final CheckoutButton paymentButton;

    private OppLayoutCheckoutPaybuttonBinding(FrameLayout frameLayout, FrameLayout frameLayout2, CheckoutButton checkoutButton) {
        this.f39509a = frameLayout;
        this.connectCheckoutInsertPaymentDataFooter = frameLayout2;
        this.paymentButton = checkoutButton;
    }

    public static OppLayoutCheckoutPaybuttonBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = R.id.payment_button;
        CheckoutButton checkoutButton = (CheckoutButton) Qb.a.l(view, i10);
        if (checkoutButton != null) {
            return new OppLayoutCheckoutPaybuttonBinding(frameLayout, frameLayout, checkoutButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppLayoutCheckoutPaybuttonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppLayoutCheckoutPaybuttonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_layout_checkout_paybutton, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public FrameLayout getRoot() {
        return this.f39509a;
    }
}
