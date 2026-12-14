package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CardNumberInputLayout;
import com.oppwa.mobile.connect.checkout.dialog.DateInputLayout;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentIkanoPrivateLabelVaPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39486a;
    public final LinearLayout expiryDateAndVerification;
    public final DateInputLayout expiryDateInputLayout;
    public final OppLayoutActionbarBinding header;
    public final CardNumberInputLayout numberInputLayout;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final ScrollView paymentInfoScrollView;
    public final InputLayout verificationInputLayout;

    private OppFragmentIkanoPrivateLabelVaPaymentInfoBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, DateInputLayout dateInputLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, CardNumberInputLayout cardNumberInputLayout, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, ScrollView scrollView, InputLayout inputLayout) {
        this.f39486a = relativeLayout;
        this.expiryDateAndVerification = linearLayout;
        this.expiryDateInputLayout = dateInputLayout;
        this.header = oppLayoutActionbarBinding;
        this.numberInputLayout = cardNumberInputLayout;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = scrollView;
        this.verificationInputLayout = inputLayout;
    }

    public static OppFragmentIkanoPrivateLabelVaPaymentInfoBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.expiry_date_and_verification;
        LinearLayout linearLayout = (LinearLayout) Qb.a.l(view, i10);
        if (linearLayout != null) {
            i10 = R.id.expiry_date_input_layout;
            DateInputLayout dateInputLayout = (DateInputLayout) Qb.a.l(view, i10);
            if (dateInputLayout != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                i10 = R.id.number_input_layout;
                CardNumberInputLayout cardNumberInputLayout = (CardNumberInputLayout) Qb.a.l(view, i10);
                if (cardNumberInputLayout != null && (l11 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                    OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                    i10 = R.id.payment_info_header;
                    View l12 = Qb.a.l(view, i10);
                    if (l12 != null) {
                        OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                        i10 = R.id.payment_info_scroll_view;
                        ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                        if (scrollView != null) {
                            i10 = R.id.verification_input_layout;
                            InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
                            if (inputLayout != null) {
                                return new OppFragmentIkanoPrivateLabelVaPaymentInfoBinding((RelativeLayout) view, linearLayout, dateInputLayout, bind, cardNumberInputLayout, bind2, bind3, scrollView, inputLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentIkanoPrivateLabelVaPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentIkanoPrivateLabelVaPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_ikano_private_label_va_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39486a;
    }
}
