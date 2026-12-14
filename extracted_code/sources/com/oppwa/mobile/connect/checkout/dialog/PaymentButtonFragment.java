package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.provider.Connect;
import com.samsung.android.sdk.samsungpay.v2.StatusListener;
import i.AbstractC3615b;
import tc.InterfaceC4870f;

/* loaded from: classes4.dex */
public class PaymentButtonFragment extends androidx.fragment.app.I {
    public static final String OPP_PAYMENT_BRAND_CARD = "CARD";

    /* renamed from: a, reason: collision with root package name */
    private C2693c f39022a;

    public static void isReadyForGooglePay(Context context, Connect.ProviderMode providerMode, String str, InterfaceC4870f interfaceC4870f) throws PaymentException {
        GooglePayHelper.isReadyToPayWithGoogle(context, providerMode, str, interfaceC4870f);
    }

    public static void isReadyForSamsungPay(Context context, String str, StatusListener statusListener) {
        SamsungPayHelper.getSamsungPay(context, str).getSamsungPayStatus(statusListener);
    }

    public String getPaymentBrand() {
        return this.f39022a.e();
    }

    public ImageButton getPaymentButton() {
        return this.f39022a.f();
    }

    @Override // androidx.fragment.app.I
    public void onAttach(Context context) {
        super.onAttach(context);
        C2693c c2693c = new C2693c(this);
        this.f39022a = c2693c;
        c2693c.g();
        this.f39022a.h();
    }

    @Override // androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f39022a.a(layoutInflater, viewGroup);
    }

    @Override // androidx.fragment.app.I
    public void onDetach() {
        super.onDetach();
        this.f39022a.i();
    }

    @Override // androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        this.f39022a.j();
    }

    @Override // androidx.fragment.app.I
    public void onStop() {
        super.onStop();
        this.f39022a.k();
    }

    @Override // androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39022a.b(view);
    }

    public void setActivityResultLauncher(AbstractC3615b abstractC3615b) {
        this.f39022a.a(abstractC3615b);
    }

    public void setPaymentBrand(String str) {
        this.f39022a.b(str);
    }

    public void setPaymentButtonIntegrationMode(PaymentButtonIntegrationMode paymentButtonIntegrationMode) {
        this.f39022a.a(paymentButtonIntegrationMode);
    }

    public void submitTransaction(CheckoutSettings checkoutSettings) throws PaymentException {
        this.f39022a.c(checkoutSettings);
    }
}
