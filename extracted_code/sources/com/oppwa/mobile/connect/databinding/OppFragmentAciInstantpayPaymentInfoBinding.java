package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentAciInstantpayPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39477a;
    public final InputLayout accountHolderInputLayout;
    public final InputLayout accountNumberInputLayout;
    public final OppLayoutActionbarBinding header;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final InputLayout routingNumberInputLayout;

    private OppFragmentAciInstantpayPaymentInfoBinding(ConstraintLayout constraintLayout, InputLayout inputLayout, InputLayout inputLayout2, OppLayoutActionbarBinding oppLayoutActionbarBinding, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, InputLayout inputLayout3) {
        this.f39477a = constraintLayout;
        this.accountHolderInputLayout = inputLayout;
        this.accountNumberInputLayout = inputLayout2;
        this.header = oppLayoutActionbarBinding;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.routingNumberInputLayout = inputLayout3;
    }

    public static OppFragmentAciInstantpayPaymentInfoBinding bind(View view) {
        View l10;
        int i10 = R.id.account_holder_input_layout;
        InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
        if (inputLayout != null) {
            i10 = R.id.account_number_input_layout;
            InputLayout inputLayout2 = (InputLayout) Qb.a.l(view, i10);
            if (inputLayout2 != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                i10 = R.id.payment_button_layout;
                View l11 = Qb.a.l(view, i10);
                if (l11 != null) {
                    OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                    i10 = R.id.payment_info_header;
                    View l12 = Qb.a.l(view, i10);
                    if (l12 != null) {
                        OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                        i10 = R.id.routing_number_input_layout;
                        InputLayout inputLayout3 = (InputLayout) Qb.a.l(view, i10);
                        if (inputLayout3 != null) {
                            return new OppFragmentAciInstantpayPaymentInfoBinding((ConstraintLayout) view, inputLayout, inputLayout2, bind, bind2, bind3, inputLayout3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentAciInstantpayPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentAciInstantpayPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_aci_instantpay_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39477a;
    }
}
