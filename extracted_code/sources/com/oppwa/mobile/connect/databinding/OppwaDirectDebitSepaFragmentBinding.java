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
public final class OppwaDirectDebitSepaFragmentBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39521a;
    public final OppLayoutActionbarBinding header;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final TextInputEditText sepaAccountHolderEditText;
    public final TextInputLayout sepaAccountHolderInputLayout;
    public final TextInputEditText sepaIbanEditText;
    public final TextInputLayout sepaIbanInputLayout;
    public final OppLayoutStorePaymentInfoBinding storePaymentDetailsLayout;

    private OppwaDirectDebitSepaFragmentBinding(ConstraintLayout constraintLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, OppLayoutStorePaymentInfoBinding oppLayoutStorePaymentInfoBinding) {
        this.f39521a = constraintLayout;
        this.header = oppLayoutActionbarBinding;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.sepaAccountHolderEditText = textInputEditText;
        this.sepaAccountHolderInputLayout = textInputLayout;
        this.sepaIbanEditText = textInputEditText2;
        this.sepaIbanInputLayout = textInputLayout2;
        this.storePaymentDetailsLayout = oppLayoutStorePaymentInfoBinding;
    }

    public static OppwaDirectDebitSepaFragmentBinding bind(View view) {
        View l10;
        int i10 = R.id.header;
        View l11 = Qb.a.l(view, i10);
        if (l11 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l11);
            i10 = R.id.payment_button_layout;
            View l12 = Qb.a.l(view, i10);
            if (l12 != null) {
                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l12);
                i10 = R.id.payment_info_header;
                View l13 = Qb.a.l(view, i10);
                if (l13 != null) {
                    OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l13);
                    i10 = R.id.sepa_account_holder_edit_text;
                    TextInputEditText textInputEditText = (TextInputEditText) Qb.a.l(view, i10);
                    if (textInputEditText != null) {
                        i10 = R.id.sepa_account_holder_input_layout;
                        TextInputLayout textInputLayout = (TextInputLayout) Qb.a.l(view, i10);
                        if (textInputLayout != null) {
                            i10 = R.id.sepa_iban_edit_text;
                            TextInputEditText textInputEditText2 = (TextInputEditText) Qb.a.l(view, i10);
                            if (textInputEditText2 != null) {
                                i10 = R.id.sepa_iban_input_layout;
                                TextInputLayout textInputLayout2 = (TextInputLayout) Qb.a.l(view, i10);
                                if (textInputLayout2 != null && (l10 = Qb.a.l(view, (i10 = R.id.store_payment_details_layout))) != null) {
                                    return new OppwaDirectDebitSepaFragmentBinding((ConstraintLayout) view, bind, bind2, bind3, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, OppLayoutStorePaymentInfoBinding.bind(l10));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaDirectDebitSepaFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaDirectDebitSepaFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_direct_debit_sepa_fragment, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39521a;
    }
}
