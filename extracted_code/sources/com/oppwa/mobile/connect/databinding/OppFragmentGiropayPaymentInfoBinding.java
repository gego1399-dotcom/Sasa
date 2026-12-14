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
public final class OppFragmentGiropayPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39484a;
    public final InputLayout bicOrBankCodeInputLayout;
    public final OppLayoutActionbarBinding header;
    public final InputLayout ibanInputLayout;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final ScrollView paymentInfoScrollView;

    private OppFragmentGiropayPaymentInfoBinding(RelativeLayout relativeLayout, InputLayout inputLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, InputLayout inputLayout2, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, ScrollView scrollView) {
        this.f39484a = relativeLayout;
        this.bicOrBankCodeInputLayout = inputLayout;
        this.header = oppLayoutActionbarBinding;
        this.ibanInputLayout = inputLayout2;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = scrollView;
    }

    public static OppFragmentGiropayPaymentInfoBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.bic_or_bank_code_input_layout;
        InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
        if (inputLayout != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            i10 = R.id.iban_input_layout;
            InputLayout inputLayout2 = (InputLayout) Qb.a.l(view, i10);
            if (inputLayout2 != null && (l11 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                i10 = R.id.payment_info_header;
                View l12 = Qb.a.l(view, i10);
                if (l12 != null) {
                    OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                    i10 = R.id.payment_info_scroll_view;
                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                    if (scrollView != null) {
                        return new OppFragmentGiropayPaymentInfoBinding((RelativeLayout) view, inputLayout, bind, inputLayout2, bind2, bind3, scrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentGiropayPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentGiropayPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_giropay_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39484a;
    }
}
