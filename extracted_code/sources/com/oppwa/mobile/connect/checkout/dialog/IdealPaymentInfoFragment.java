package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.View;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.C2710u;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;
import com.oppwa.mobile.connect.provider.IdealBanksListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import java.util.Map;

/* loaded from: classes4.dex */
public class IdealPaymentInfoFragment extends ListPaymentInfoFragment implements IdealBanksListener {

    /* renamed from: s, reason: collision with root package name */
    private C2710u.b[] f38936s = null;

    /* renamed from: t, reason: collision with root package name */
    private OppPaymentProvider f38937t;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map) {
        this.f38936s = b((Map<String, String>) map);
        i();
        j();
    }

    private PaymentParams k() {
        try {
            return BankAccountPaymentParams.createIdealPaymentParams(this.f39024d.getCheckoutId(), f());
        } catch (PaymentException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        j();
        h();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return k();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.ListPaymentInfoFragment
    public C2710u.b[] e() {
        return this.f38936s;
    }

    @Override // com.oppwa.mobile.connect.provider.IdealBanksListener
    public void idealBanksRequestFailed() {
        getActivity().runOnUiThread(new q0(2, this));
    }

    @Override // com.oppwa.mobile.connect.provider.IdealBanksListener
    public void idealBanksRequestSucceeded(Map<String, String> map) {
        getActivity().runOnUiThread(new m0(3, this, map));
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.ListPaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        b(R.string.checkout_layout_text_select_bank);
        g();
        OppPaymentProvider oppPaymentProvider = new OppPaymentProvider(getContext(), this.f39024d.getProviderMode());
        this.f38937t = oppPaymentProvider;
        oppPaymentProvider.requestIdealBanks(this.f39024d.getCheckoutId(), this);
    }

    private C2710u.b[] b(Map<String, String> map) {
        C2710u.b[] bVarArr = new C2710u.b[map.size()];
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bVarArr[i10] = new C2710u.b(entry.getKey(), entry.getValue());
            i10++;
        }
        return bVarArr;
    }
}
