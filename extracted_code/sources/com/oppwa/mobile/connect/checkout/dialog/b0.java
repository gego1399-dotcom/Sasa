package com.oppwa.mobile.connect.checkout.dialog;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSecurityPolicyMode;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import l.AbstractActivityC4104k;

/* loaded from: classes4.dex */
class b0 implements InterfaceC2704n {

    /* renamed from: a, reason: collision with root package name */
    private final KeyguardManager f39087a;

    /* renamed from: b, reason: collision with root package name */
    private final CheckoutSettings f39088b;

    /* renamed from: c, reason: collision with root package name */
    private a f39089c;

    @FunctionalInterface
    public interface a {
        void a(boolean z5);
    }

    public b0(Context context, CheckoutSettings checkoutSettings) {
        this.f39087a = (KeyguardManager) context.getSystemService("keyguard");
        this.f39088b = checkoutSettings;
    }

    public boolean a(String str, boolean z5) {
        CheckoutSecurityPolicyMode securityPolicyModeForBrand;
        if (z5) {
            securityPolicyModeForBrand = this.f39088b.getSecurityPolicyModeForTokens();
        } else {
            if (str == null) {
                return false;
            }
            securityPolicyModeForBrand = this.f39088b.getSecurityPolicyModeForBrand(str);
        }
        return a(securityPolicyModeForBrand);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.InterfaceC2704n
    public void b() {
        this.f39089c.a(true);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.InterfaceC2704n
    public void c() {
        this.f39089c.a(false);
    }

    public boolean d() {
        return this.f39087a.isKeyguardSecure();
    }

    public void a(AbstractActivityC4104k abstractActivityC4104k, a aVar) {
        FingerprintManager fingerprintManager;
        if (d()) {
            this.f39089c = aVar;
            if (abstractActivityC4104k.checkSelfPermission("android.permission.USE_FINGERPRINT") == 0 && (fingerprintManager = (FingerprintManager) abstractActivityC4104k.getSystemService("fingerprint")) != null && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints()) {
                a(abstractActivityC4104k, this);
            } else {
                abstractActivityC4104k.startActivityForResult(this.f39087a.createConfirmDeviceCredentialIntent(null, abstractActivityC4104k.getString(R.string.checkout_auth_confirm_payment)), 700);
            }
        }
    }

    private void a(AbstractActivityC4104k abstractActivityC4104k, InterfaceC2704n interfaceC2704n) {
        FingerprintAuthDialogFragment newInstance = FingerprintAuthDialogFragment.newInstance(null);
        newInstance.setListener(interfaceC2704n);
        newInstance.show(abstractActivityC4104k.getSupportFragmentManager(), (String) null);
    }

    private boolean a(CheckoutSecurityPolicyMode checkoutSecurityPolicyMode) {
        if (checkoutSecurityPolicyMode == CheckoutSecurityPolicyMode.DEVICE_AUTH_REQUIRED) {
            return true;
        }
        if (checkoutSecurityPolicyMode == CheckoutSecurityPolicyMode.DEVICE_AUTH_REQUIRED_IF_AVAILABLE) {
            return d();
        }
        return false;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.InterfaceC2704n
    public void a() {
        this.f39089c.a(false);
    }
}
