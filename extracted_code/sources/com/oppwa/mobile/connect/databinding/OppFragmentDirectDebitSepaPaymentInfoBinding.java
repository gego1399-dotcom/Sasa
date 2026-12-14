package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentDirectDebitSepaPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39483a;
    public final OppLayoutActionbarBinding header;
    public final InputLayout holderInputLayout;
    public final InputLayout ibanInputLayout;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final LinearLayout paymentInfoLayout;
    public final ScrollView paymentInfoScrollView;
    public final OppLayoutStorePaymentInfoBinding storePaymentInfoLayout;

    private OppFragmentDirectDebitSepaPaymentInfoBinding(RelativeLayout relativeLayout, OppLayoutActionbarBinding oppLayoutActionbarBinding, InputLayout inputLayout, InputLayout inputLayout2, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, LinearLayout linearLayout, ScrollView scrollView, OppLayoutStorePaymentInfoBinding oppLayoutStorePaymentInfoBinding) {
        this.f39483a = relativeLayout;
        this.header = oppLayoutActionbarBinding;
        this.holderInputLayout = inputLayout;
        this.ibanInputLayout = inputLayout2;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoLayout = linearLayout;
        this.paymentInfoScrollView = scrollView;
        this.storePaymentInfoLayout = oppLayoutStorePaymentInfoBinding;
    }

    public static OppFragmentDirectDebitSepaPaymentInfoBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.header;
        View l12 = Qb.a.l(view, i10);
        if (l12 != null) {
            OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l12);
            i10 = R.id.holder_input_layout;
            InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
            if (inputLayout != null) {
                i10 = R.id.iban_input_layout;
                InputLayout inputLayout2 = (InputLayout) Qb.a.l(view, i10);
                if (inputLayout2 != null && (l10 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                    OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l10);
                    i10 = R.id.payment_info_header;
                    View l13 = Qb.a.l(view, i10);
                    if (l13 != null) {
                        OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l13);
                        LinearLayout linearLayout = (LinearLayout) Qb.a.l(view, R.id.payment_info_layout);
                        i10 = R.id.payment_info_scroll_view;
                        ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                        if (scrollView != null && (l11 = Qb.a.l(view, (i10 = R.id.store_payment_info_layout))) != null) {
                            return new OppFragmentDirectDebitSepaPaymentInfoBinding((RelativeLayout) view, bind, inputLayout, inputLayout2, bind2, bind3, linearLayout, scrollView, OppLayoutStorePaymentInfoBinding.bind(l11));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppFragmentDirectDebitSepaPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentDirectDebitSepaPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_direct_debit_sepa_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39483a;
    }
}
