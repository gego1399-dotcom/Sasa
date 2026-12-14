package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.DateOfBirthInputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentRatepayPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39495a;
    public final DateOfBirthInputLayout dateOfBirthInputLayout;
    public final OppLayoutActionbarBinding header;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final ScrollView paymentInfoScrollView;

    private OppFragmentRatepayPaymentInfoBinding(RelativeLayout relativeLayout, DateOfBirthInputLayout dateOfBirthInputLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, ScrollView scrollView) {
        this.f39495a = relativeLayout;
        this.dateOfBirthInputLayout = dateOfBirthInputLayout;
        this.header = oppLayoutActionbarBinding;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = scrollView;
    }

    public static OppFragmentRatepayPaymentInfoBinding bind(View view) {
        View l10;
        int i10 = R.id.date_of_birth_input_layout;
        DateOfBirthInputLayout dateOfBirthInputLayout = (DateOfBirthInputLayout) Qb.a.l(view, i10);
        if (dateOfBirthInputLayout != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            i10 = R.id.payment_button_layout;
            View l11 = Qb.a.l(view, i10);
            if (l11 != null) {
                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                i10 = R.id.payment_info_header;
                View l12 = Qb.a.l(view, i10);
                if (l12 != null) {
                    OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                    i10 = R.id.payment_info_scroll_view;
                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                    if (scrollView != null) {
                        return new OppFragmentRatepayPaymentInfoBinding((RelativeLayout) view, dateOfBirthInputLayout, bind, bind2, bind3, scrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentRatepayPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentRatepayPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_ratepay_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39495a;
    }
}
