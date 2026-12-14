package com.oppwa.mobile.connect.checkout.dialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class Q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39043a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardPaymentInfoFragment f39044b;

    public /* synthetic */ Q(CardPaymentInfoFragment cardPaymentInfoFragment, int i10) {
        this.f39043a = i10;
        this.f39044b = cardPaymentInfoFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39043a) {
            case 0:
                this.f39044b.K();
                break;
            case 1:
                this.f39044b.L();
                break;
            default:
                this.f39044b.J();
                break;
        }
    }
}
