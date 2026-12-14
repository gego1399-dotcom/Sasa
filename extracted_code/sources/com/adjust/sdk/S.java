package com.adjust.sdk;

/* loaded from: classes.dex */
public final class S implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24174a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24175b;

    public /* synthetic */ S(int i10, Object obj) {
        this.f24174a = i10;
        this.f24175b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24174a) {
            case 0:
                ((InstallReferrer) this.f24175b).startConnection();
                break;
            case 1:
                ((PurchaseVerificationHandler) this.f24175b).sendNextPurchaseVerificationPackageI();
                break;
            default:
                ((SdkClickHandler) this.f24175b).sendNextSdkClickI();
                break;
        }
    }
}
