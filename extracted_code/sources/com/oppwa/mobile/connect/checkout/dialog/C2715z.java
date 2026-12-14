package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.payment.PaymentParams;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2715z {

    /* renamed from: a, reason: collision with root package name */
    private final PaymentParams f39271a;

    public C2715z(PaymentParams paymentParams) {
        this.f39271a = paymentParams;
    }

    public void a(String str) {
        this.f39271a.setShopperResultUrl(str);
    }

    public PaymentParams b() {
        return this.f39271a;
    }

    public void a(r rVar) {
        this.f39271a.addParam("customParameters[SHOPPER_MSDKIntegrationType]", rVar.a());
    }

    public void a() {
        this.f39271a.addParam("customParameters[SHOPPER_TOUCHID]", "SUCCESS");
    }
}
