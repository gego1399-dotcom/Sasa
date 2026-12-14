package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;

/* loaded from: classes4.dex */
public final class OppFragmentStcpayPaymentInfoBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final RelativeLayout f39496a;
    public final RelativeLayout editTextsContainer;
    public final RelativeLayout formTypeMethodGroup;
    public final RadioGroup formTypeRadioGroup;
    public final OppLayoutActionbarBinding header;
    public final TextView methodSelectTextView;
    public final InputLayout mobilePhoneInputLayout;
    public final RadioButton mobilePhoneRadioButton;
    public final OppLayoutCheckoutPaybuttonBinding paymentButtonLayout;
    public final OppLayoutPaymentInfoHeaderBinding paymentInfoHeader;
    public final ScrollView paymentInfoScrollView;
    public final RadioButton qrcodeRadioButton;

    private OppFragmentStcpayPaymentInfoBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RadioGroup radioGroup, OppLayoutActionbarBinding oppLayoutActionbarBinding, TextView textView, InputLayout inputLayout, RadioButton radioButton, OppLayoutCheckoutPaybuttonBinding oppLayoutCheckoutPaybuttonBinding, OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, ScrollView scrollView, RadioButton radioButton2) {
        this.f39496a = relativeLayout;
        this.editTextsContainer = relativeLayout2;
        this.formTypeMethodGroup = relativeLayout3;
        this.formTypeRadioGroup = radioGroup;
        this.header = oppLayoutActionbarBinding;
        this.methodSelectTextView = textView;
        this.mobilePhoneInputLayout = inputLayout;
        this.mobilePhoneRadioButton = radioButton;
        this.paymentButtonLayout = oppLayoutCheckoutPaybuttonBinding;
        this.paymentInfoHeader = oppLayoutPaymentInfoHeaderBinding;
        this.paymentInfoScrollView = scrollView;
        this.qrcodeRadioButton = radioButton2;
    }

    public static OppFragmentStcpayPaymentInfoBinding bind(View view) {
        View l10;
        View l11;
        int i10 = R.id.edit_texts_container;
        RelativeLayout relativeLayout = (RelativeLayout) Qb.a.l(view, i10);
        if (relativeLayout != null) {
            i10 = R.id.form_type_method_group;
            RelativeLayout relativeLayout2 = (RelativeLayout) Qb.a.l(view, i10);
            if (relativeLayout2 != null) {
                i10 = R.id.form_type_radio_group;
                RadioGroup radioGroup = (RadioGroup) Qb.a.l(view, i10);
                if (radioGroup != null && (l10 = Qb.a.l(view, (i10 = R.id.header))) != null) {
                    OppLayoutActionbarBinding bind = OppLayoutActionbarBinding.bind(l10);
                    i10 = R.id.method_select_text_view;
                    TextView textView = (TextView) Qb.a.l(view, i10);
                    if (textView != null) {
                        i10 = R.id.mobile_phone_input_layout;
                        InputLayout inputLayout = (InputLayout) Qb.a.l(view, i10);
                        if (inputLayout != null) {
                            i10 = R.id.mobile_phone_radio_button;
                            RadioButton radioButton = (RadioButton) Qb.a.l(view, i10);
                            if (radioButton != null && (l11 = Qb.a.l(view, (i10 = R.id.payment_button_layout))) != null) {
                                OppLayoutCheckoutPaybuttonBinding bind2 = OppLayoutCheckoutPaybuttonBinding.bind(l11);
                                i10 = R.id.payment_info_header;
                                View l12 = Qb.a.l(view, i10);
                                if (l12 != null) {
                                    OppLayoutPaymentInfoHeaderBinding bind3 = OppLayoutPaymentInfoHeaderBinding.bind(l12);
                                    i10 = R.id.payment_info_scroll_view;
                                    ScrollView scrollView = (ScrollView) Qb.a.l(view, i10);
                                    if (scrollView != null) {
                                        i10 = R.id.qrcode_radio_button;
                                        RadioButton radioButton2 = (RadioButton) Qb.a.l(view, i10);
                                        if (radioButton2 != null) {
                                            return new OppFragmentStcpayPaymentInfoBinding((RelativeLayout) view, relativeLayout, relativeLayout2, radioGroup, bind, textView, inputLayout, radioButton, bind2, bind3, scrollView, radioButton2);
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

    public static OppFragmentStcpayPaymentInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppFragmentStcpayPaymentInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.opp_fragment_stcpay_payment_info, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public RelativeLayout getRoot() {
        return this.f39496a;
    }
}
