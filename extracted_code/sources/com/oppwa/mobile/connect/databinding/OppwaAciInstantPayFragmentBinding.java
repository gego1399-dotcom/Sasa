package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaAciInstantPayFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39517a;
    public final TextInputEditText accountHolderEditText;
    public final TextInputLayout accountHolderInputLayout;
    public final TextInputEditText accountNumberEditText;
    public final TextInputLayout accountNumberInputLayout;
    public final OppLayoutActionbarBinding header;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final TextInputEditText routingNumberEditText;
    public final TextInputLayout routingNumberInputLayout;

    private OppwaAciInstantPayFragmentBinding(ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, OppLayoutActionbarBinding oppLayoutActionbarBinding, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3) {
        this.f39517a = constraintLayout;
        this.accountHolderEditText = textInputEditText;
        this.accountHolderInputLayout = textInputLayout;
        this.accountNumberEditText = textInputEditText2;
        this.accountNumberInputLayout = textInputLayout2;
        this.header = oppLayoutActionbarBinding;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.routingNumberEditText = textInputEditText3;
        this.routingNumberInputLayout = textInputLayout3;
    }

    public static OppwaAciInstantPayFragmentBinding bind(View view) {
        View l10;
        int i10 = R.id.account_holder_edit_text;
        TextInputEditText textInputEditText = (TextInputEditText) Qb.a.l(view, i10);
        if (textInputEditText != null) {
            i10 = R.id.account_holder_input_layout;
            TextInputLayout textInputLayout = (TextInputLayout) Qb.a.l(view, i10);
            if (textInputLayout != null) {
                i10 = R.id.account_number_edit_text;
                TextInputEditText textInputEditText2 = (TextInputEditText) Qb.a.l(view, i10);
                if (textInputEditText2 != null) {
                    i10 = R.id.account_number_input_layout;
                    TextInputLayout textInputLayout2 = (TextInputLayout) Qb.a.l(view, i10);
                    if (textInputLayout2 != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                        OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                        i10 = R.id.payment_button_layout;
                        View l11 = Qb.a.l(view, i10);
                        if (l11 != null) {
                            OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                            i10 = R.id.payment_info_header;
                            View l12 = Qb.a.l(view, i10);
                            if (l12 != null) {
                                OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                                i10 = R.id.routing_number_edit_text;
                                TextInputEditText textInputEditText3 = (TextInputEditText) Qb.a.l(view, i10);
                                if (textInputEditText3 != null) {
                                    i10 = R.id.routing_number_input_layout;
                                    TextInputLayout textInputLayout3 = (TextInputLayout) Qb.a.l(view, i10);
                                    if (textInputLayout3 != null) {
                                        return new OppwaAciInstantPayFragmentBinding((ConstraintLayout) view, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, bind, bind2, bind3, textInputEditText3, textInputLayout3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaAciInstantPayFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaAciInstantPayFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_aci_instant_pay_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39517a;
    }
}
