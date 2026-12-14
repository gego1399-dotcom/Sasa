package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentMbwayPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39490a;
    public final InputLayout countryCodeInputLayout;
    public final OppLayoutActionbarBinding header;
    public final InputLayout mobilePhoneInputLayout;
    public final TextView notificationTextView;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final NestedScrollView paymentInfoScrollView;

    private OppFragmentMbwayPaymentInfoBinding(ConstraintLayout constraintLayout, InputLayout inputLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, InputLayout inputLayout2, TextView textView, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, NestedScrollView nestedScrollView) {
        this.f39490a = constraintLayout;
        this.countryCodeInputLayout = inputLayout;
        this.header = oppLayoutActionbarBinding;
        this.mobilePhoneInputLayout = inputLayout2;
        this.notificationTextView = textView;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = nestedScrollView;
    }

    public static OppFragmentMbwayPaymentInfoBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.country_code_input_layout;
        InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
        if (inputLayout != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
            i10 = R.id.mobile_phone_input_layout;
            InputLayout inputLayout2 = (InputLayout) Qb.a.l(view, i10);
            if (inputLayout2 != null) {
                i10 = R.id.notification_text_view;
                TextView textView = (TextView) Qb.a.l(view, i10);
                if (textView != null && (l11 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                    OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                    i10 = R.id.payment_info_header;
                    View l12 = Qb.a.l(view, i10);
                    if (l12 != null) {
                        OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                        i10 = R.id.payment_info_scroll_view;
                        NestedScrollView nestedScrollView = (NestedScrollView) Qb.a.l(view, i10);
                        if (nestedScrollView != null) {
                            return new OppFragmentMbwayPaymentInfoBinding((ConstraintLayout) view, inputLayout, bind, inputLayout2, textView, bind2, bind3, nestedScrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentMbwayPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentMbwayPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_mbway_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39490a;
    }
}
