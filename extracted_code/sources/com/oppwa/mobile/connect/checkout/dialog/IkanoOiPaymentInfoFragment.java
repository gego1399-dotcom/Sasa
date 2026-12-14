package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.ikanooi.IkanoOiPaymentParams;

/* loaded from: classes4.dex */
public class IkanoOiPaymentInfoFragment extends PaymentInfoFragment implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: o, reason: collision with root package name */
    private InputLayout f38938o;

    /* renamed from: p, reason: collision with root package name */
    private CheckBox f38939p;

    /* renamed from: q, reason: collision with root package name */
    private TextView f38940q;

    private String a(String str, String str2) {
        return A.B.o("https://terms.iklabs.se/", str, "/", str2, "/ikea/openinvoice/toc.pdf");
    }

    private void d(View view) {
        Utils.formatHtmlTextView(getContext(), this.f38940q, h());
        ((TextView) view.findViewById(R.id.agreement_text)).setText(R.string.checkout_layout_text_terms_and_conditions_agreement);
        this.f38939p.setOnCheckedChangeListener(this);
    }

    private void e(View view) {
        this.f38938o = (InputLayout) view.findViewById(R.id.national_id_input_layout);
        this.f38939p = (CheckBox) view.findViewById(R.id.agreement_checkbox);
        this.f38940q = (TextView) view.findViewById(R.id.agreement_link);
        this.f39032l.setVisibility(8);
        f();
        d(view);
    }

    private void f() {
        this.f38938o.getEditText().setInputType(524289);
        this.f38938o.setHint(getString(R.string.checkout_layout_hint_national_identifier));
        this.f38938o.setHelperText(getString(R.string.checkout_helper_national_identifier));
        this.f38938o.setInputValidator(C2707q.a(this.f39027g));
        this.f38938o.getEditText().setImeOptions(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.f39032l.setVisibility(8);
    }

    private String h() {
        String string;
        string = getString(R.string.checkout_layout_text_terms_and_conditions);
        String str = this.f39027g;
        str.getClass();
        switch (str) {
            case "IKANOOI_FI":
                String createHtmlLinkTag = Utils.createHtmlLinkTag(getString(R.string.checkout_layout_text_finnish), a("fi", "fi"));
                return string + " (" + Utils.createHtmlLinkTag(getString(R.string.checkout_layout_text_swedish), a("fi", "sv")) + " | " + createHtmlLinkTag + ")";
            case "IKANOOI_NO":
                return Utils.createHtmlLinkTag(string, a("no", "no"));
            case "IKANOOI_SE":
                return Utils.createHtmlLinkTag(string, a("se", "sv"));
            default:
                return "";
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return e();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        if (z5) {
            this.f39032l.setEnabled(true);
            this.f39032l.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.opp_show_button));
            this.f39032l.setVisibility(0);
        } else {
            this.f39032l.setEnabled(false);
            this.f39032l.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.opp_hide_button));
            new Handler(Looper.getMainLooper()).postDelayed(new q0(3, this), getResources().getInteger(R.integer.button_anim_time));
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_ikano_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        e(view);
    }

    private PaymentParams e() {
        if (!this.f38938o.validate()) {
            return null;
        }
        try {
            return new IkanoOiPaymentParams(this.f39024d.getCheckoutId(), this.f39027g, this.f38938o.getText());
        } catch (PaymentException unused) {
            return null;
        }
    }
}
