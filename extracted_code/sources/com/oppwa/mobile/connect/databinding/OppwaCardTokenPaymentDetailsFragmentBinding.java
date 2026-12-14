package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaCardTokenPaymentDetailsFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39520a;
    public final TextInputEditText cardExpiryDateEditText;
    public final TextInputLayout cardExpiryDateInputLayout;
    public final TextInputEditText cardHolderEditText;
    public final TextInputLayout cardHolderInputLayout;
    public final TextInputEditText cardNumberEditText;
    public final TextInputLayout cardNumberInputLayout;
    public final TextInputEditText cardSecurityCodeEditText;
    public final TextInputLayout cardSecurityCodeInputLayout;
    public final OppLayoutActionbarBinding header;
    public final Barrier installmentsBarrier;
    public final OppLayoutInstallmentsDropdownBinding numberOfInstallmentsLayout;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;

    private OppwaCardTokenPaymentDetailsFragmentBinding(ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3, TextInputEditText textInputEditText4, TextInputLayout textInputLayout4, OppLayoutActionbarBinding oppLayoutActionbarBinding, Barrier barrier, OppLayoutInstallmentsDropdownBinding oppLayoutInstallmentsDropdownBinding, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding) {
        this.f39520a = constraintLayout;
        this.cardExpiryDateEditText = textInputEditText;
        this.cardExpiryDateInputLayout = textInputLayout;
        this.cardHolderEditText = textInputEditText2;
        this.cardHolderInputLayout = textInputLayout2;
        this.cardNumberEditText = textInputEditText3;
        this.cardNumberInputLayout = textInputLayout3;
        this.cardSecurityCodeEditText = textInputEditText4;
        this.cardSecurityCodeInputLayout = textInputLayout4;
        this.header = oppLayoutActionbarBinding;
        this.installmentsBarrier = barrier;
        this.numberOfInstallmentsLayout = oppLayoutInstallmentsDropdownBinding;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
    }

    public static OppwaCardTokenPaymentDetailsFragmentBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.card_expiry_date_edit_text;
        TextInputEditText textInputEditText = (TextInputEditText) Qb.a.l(view, i10);
        if (textInputEditText != null) {
            i10 = R.id.card_expiry_date_input_layout;
            TextInputLayout textInputLayout = (TextInputLayout) Qb.a.l(view, i10);
            if (textInputLayout != null) {
                i10 = R.id.card_holder_edit_text;
                TextInputEditText textInputEditText2 = (TextInputEditText) Qb.a.l(view, i10);
                if (textInputEditText2 != null) {
                    i10 = R.id.card_holder_input_layout;
                    TextInputLayout textInputLayout2 = (TextInputLayout) Qb.a.l(view, i10);
                    if (textInputLayout2 != null) {
                        i10 = R.id.card_number_edit_text;
                        TextInputEditText textInputEditText3 = (TextInputEditText) Qb.a.l(view, i10);
                        if (textInputEditText3 != null) {
                            i10 = R.id.card_number_input_layout;
                            TextInputLayout textInputLayout3 = (TextInputLayout) Qb.a.l(view, i10);
                            if (textInputLayout3 != null) {
                                i10 = R.id.card_security_code_edit_text;
                                TextInputEditText textInputEditText4 = (TextInputEditText) Qb.a.l(view, i10);
                                if (textInputEditText4 != null) {
                                    i10 = R.id.card_security_code_input_layout;
                                    TextInputLayout textInputLayout4 = (TextInputLayout) Qb.a.l(view, i10);
                                    if (textInputLayout4 != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                                        OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                                        i10 = R.id.installments_barrier;
                                        Barrier barrier = (Barrier) Qb.a.l(view, i10);
                                        if (barrier != null && (l11 = Qb.a.l(view, (i10 = R.id.number_of_installments_layout))) != null) {
                                            OppLayoutInstallmentsDropdownBinding bind2 = OppLayoutInstallmentsDropdownBinding.bind(l11);
                                            i10 = R.id.payment_button_layout;
                                            View l12 = Qb.a.l(view, i10);
                                            if (l12 != null) {
                                                OppLayoutCheckoutPaybuttonBinding bind3 = OppLayoutCheckoutPaybuttonBinding.bind(l12);
                                                i10 = R.id.payment_info_header;
                                                View l13 = Qb.a.l(view, i10);
                                                if (l13 != null) {
                                                    return new OppwaCardTokenPaymentDetailsFragmentBinding((ConstraintLayout) view, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, textInputEditText3, textInputLayout3, textInputEditText4, textInputLayout4, bind, barrier, bind2, bind3, OppLayoutPaymentInfoHeaderBinding.bind(l13));
                                                }
                                            }
                                        }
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

    public static OppwaCardTokenPaymentDetailsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaCardTokenPaymentDetailsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_card_token_payment_details_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39520a;
    }
}
