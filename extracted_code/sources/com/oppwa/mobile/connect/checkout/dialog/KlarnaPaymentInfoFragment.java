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
import android.widget.ImageView;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.IdealPaymentParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class KlarnaPaymentInfoFragment extends PaymentInfoFragment implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: o, reason: collision with root package name */
    private String[] f38992o;

    /* renamed from: p, reason: collision with root package name */
    private List<CheckBox> f38993p;

    private void a(String str, C2709t c2709t, ViewGroup viewGroup) {
        View inflate = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(R.layout.opp_layout_terms_agreement, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R.id.agreement_link);
        TextView textView2 = (TextView) inflate.findViewById(R.id.agreement_text);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.agreement_checkbox);
        Utils.formatHtmlTextView(getContext(), textView, Utils.createHtmlLinkTag(c2709t.b(), b(c2709t, str)));
        if (c2709t.c() == null) {
            textView2.setVisibility(8);
            checkBox.setVisibility(8);
        } else if (this.f39024d.getKlarnaCountry().equals(IdealPaymentParams.DEFAULT_COUNTRY)) {
            ImageView imageView = (ImageView) inflate.findViewById(R.id.agreement_image);
            imageView.setVisibility(0);
            imageView.setImageResource(R.drawable.klarna_credit_warning);
            textView2.setVisibility(8);
            checkBox.setVisibility(8);
        } else {
            Utils.formatHtmlTextView(getContext(), textView2, a(c2709t, str));
            checkBox.setOnCheckedChangeListener(this);
            a(checkBox);
        }
        viewGroup.addView(inflate);
    }

    private String e() {
        return C2697g.a(getContext(), this.f39027g.equals(CheckoutConstants.PaymentBrands.KLARNA_INVOICE) ? R.raw.klarna_invoice_settings : R.raw.klarna_installments_settings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        this.f39032l.setVisibility(8);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        try {
            return new PaymentParams(this.f39024d.getCheckoutId(), this.f39027g);
        } catch (PaymentException unused) {
            return null;
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        List<CheckBox> list = this.f38993p;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<CheckBox> it = this.f38993p.iterator();
        while (it.hasNext()) {
            if (!it.next().isChecked()) {
                this.f39032l.setEnabled(false);
                this.f39032l.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.opp_hide_button));
                new Handler(Looper.getMainLooper()).postDelayed(new q0(4, this), getResources().getInteger(R.integer.button_anim_time));
                return;
            }
        }
        this.f39032l.setEnabled(true);
        this.f39032l.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.opp_show_button));
        this.f39032l.setVisibility(0);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f38992o = this.f39025e.getKlarnaMerchantIds();
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_klarna_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        C2709t a2;
        super.onViewCreated(view, bundle);
        String[] strArr = this.f38992o;
        if (strArr == null || strArr.length == 0 || (a2 = C2708s.a(e(), this.f39024d.getKlarnaCountry())) == null) {
            return;
        }
        ((TextView) view.findViewById(R.id.klarna_title)).setText(a2.d());
        for (String str : this.f38992o) {
            a(str, a2, (ViewGroup) view.findViewById(R.id.payment_info));
        }
        List<CheckBox> list = this.f38993p;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f39032l.setVisibility(8);
    }

    private String b(C2709t c2709t, String str) {
        String h6 = j0.f.h(c2709t.a().replace("{EID}", str), "?fee=");
        if (this.f39027g.equals(CheckoutConstants.PaymentBrands.KLARNA_INVOICE)) {
            StringBuilder m = j0.f.m(h6);
            m.append(this.f39024d.getKlarnaInvoiceFee());
            return m.toString();
        }
        StringBuilder m6 = j0.f.m(h6);
        m6.append(this.f39024d.getKlarnaInstallmentsFee());
        return m6.toString();
    }

    private String a(C2709t c2709t, String str) {
        String c2 = c2709t.c();
        if (c2 != null) {
            return c2.replace("{EID}", str);
        }
        return null;
    }

    private void a(CheckBox checkBox) {
        if (this.f38993p == null) {
            this.f38993p = new ArrayList();
        }
        this.f38993p.add(checkBox);
    }
}
