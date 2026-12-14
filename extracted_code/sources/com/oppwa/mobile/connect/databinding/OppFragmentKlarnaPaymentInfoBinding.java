package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutTextView;

/* loaded from: classes4.dex */
public final class OppFragmentKlarnaPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39488a;
    public final OppLayoutActionbarBinding header;
    public final CheckoutTextView klarnaTitle;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final LinearLayout paymentInfo;
    public final ScrollView paymentInfoScrollView;

    private OppFragmentKlarnaPaymentInfoBinding(RelativeLayout relativeLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, CheckoutTextView checkoutTextView, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, LinearLayout linearLayout, ScrollView scrollView) {
        this.f39488a = relativeLayout;
        this.header = oppLayoutActionbarBinding;
        this.klarnaTitle = checkoutTextView;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfo = linearLayout;
        this.paymentInfoScrollView = scrollView;
    }

    public static OppFragmentKlarnaPaymentInfoBinding bind(View view) {
        View l10;
        int i10 = R.id.header;
        View l11 = Qb.a.l(view, i10);
        if (l11 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l11);
            i10 = R.id.klarna_title;
            CheckoutTextView checkoutTextView = (CheckoutTextView) Qb.a.l(view, i10);
            if (checkoutTextView != null && (l10 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l10);
                i10 = R.id.payment_info;
                LinearLayout linearLayout = (LinearLayout) Qb.a.l(view, i10);
                if (linearLayout != null) {
                    i10 = R.id.payment_info_scroll_view;
                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                    if (scrollView != null) {
                        return new OppFragmentKlarnaPaymentInfoBinding((RelativeLayout) view, bind, checkoutTextView, bind2, linearLayout, scrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentKlarnaPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentKlarnaPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_klarna_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39488a;
    }
}
