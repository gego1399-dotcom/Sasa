package com.oppwa.mobile.connect.checkout.dialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39115a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FingerprintAuthDialogFragment f39116b;

    public /* synthetic */ e0(FingerprintAuthDialogFragment fingerprintAuthDialogFragment, int i10) {
        this.f39115a = i10;
        this.f39116b = fingerprintAuthDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39115a) {
            case 0:
                this.f39116b.b();
                break;
            default:
                this.f39116b.a();
                break;
        }
    }
}
