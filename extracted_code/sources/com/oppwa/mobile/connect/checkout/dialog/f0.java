package com.oppwa.mobile.connect.checkout.dialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39124a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KlarnaInlinePaymentInfoFragment f39125b;

    public /* synthetic */ f0(KlarnaInlinePaymentInfoFragment klarnaInlinePaymentInfoFragment, int i10) {
        this.f39124a = i10;
        this.f39125b = klarnaInlinePaymentInfoFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39124a) {
            case 0:
                this.f39125b.g();
                break;
            default:
                this.f39125b.h();
                break;
        }
    }
}
