package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppFragmentProcessingBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39494a;
    public final CheckoutTextView connectCheckoutTransactionExecuteHint;
    public final ProgressBar connectCheckoutTransactionExecuteIndicator;

    private OppFragmentProcessingBinding(RelativeLayout relativeLayout, CheckoutTextView checkoutTextView, ProgressBar progressBar) {
        this.f39494a = relativeLayout;
        this.connectCheckoutTransactionExecuteHint = checkoutTextView;
        this.connectCheckoutTransactionExecuteIndicator = progressBar;
    }

    public static OppFragmentProcessingBinding bind(View view) {
        int i10 = R.id.connect_checkout_transaction_execute_hint;
        CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
        if (checkoutTextView != null) {
            i10 = R.id.connect_checkout_transaction_execute_indicator;
            ProgressBar progressBar = (ProgressBar) Qb.a.l(view, i10);
            if (progressBar != null) {
                return new OppFragmentProcessingBinding((RelativeLayout) view, checkoutTextView, progressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentProcessingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentProcessingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_processing, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39494a;
    }
}
