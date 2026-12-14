package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentIkanoPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39485a;
    public final OppLayoutTermsAgreementBinding agreementView;
    public final OppLayoutActionbarBinding header;
    public final InputLayout nationalIdInputLayout;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final ScrollView paymentInfoScrollView;

    private OppFragmentIkanoPaymentInfoBinding(RelativeLayout relativeLayout, OppLayoutTermsAgreementBinding oppLayoutTermsAgreementBinding, OppLayoutActionbarBinding oppLayoutActionbarBinding, InputLayout inputLayout, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, ScrollView scrollView) {
        this.f39485a = relativeLayout;
        this.agreementView = oppLayoutTermsAgreementBinding;
        this.header = oppLayoutActionbarBinding;
        this.nationalIdInputLayout = inputLayout;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = scrollView;
    }

    public static OppFragmentIkanoPaymentInfoBinding bind(View view) {
        View l10;
        int i10 = R.id.agreement_view;
        View l11 = Qb.a.l(view, i10);
        if (l11 != null) {
            OppLayoutTermsAgreementBinding bind = OppLayoutTermsAgreementBinding.bind(l11);
            i10 = R.id.header;
            View l12 = Qb.a.l(view, i10);
            if (l12 != null) {
                OppLayoutActionbarBinding bind2 = OppLayoutActionbarBinding.bind(l12);
                i10 = R.id.national_id_input_layout;
                InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
                if (inputLayout != null && (l10 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                    OppLayoutCheckoutPaybuttonBinding bind3 = OppLayoutCheckoutPaybuttonBinding.bind(l10);
                    i10 = R.id.payment_info_header;
                    View l13 = Qb.a.l(view, i10);
                    if (l13 != null) {
                        OppLayoutPaymentInfoHeaderBinding bind4 = OppLayoutPaymentInfoHeaderBinding.bind(l13);
                        i10 = R.id.payment_info_scroll_view;
                        ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                        if (scrollView != null) {
                            return new OppFragmentIkanoPaymentInfoBinding((RelativeLayout) view, bind, bind2, inputLayout, bind3, bind4, scrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentIkanoPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentIkanoPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_ikano_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39485a;
    }
}
