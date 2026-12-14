package com.oppwa.mobile.connect.core.nfc.ui;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NfcCardReaderActivity f39469b;

    public /* synthetic */ a(NfcCardReaderActivity nfcCardReaderActivity, int i10) {
        this.f39468a = i10;
        this.f39469b = nfcCardReaderActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39468a) {
            case 0:
                this.f39469b.finish();
                break;
            case 1:
                this.f39469b.b();
                break;
            default:
                this.f39469b.c();
                break;
        }
    }
}
