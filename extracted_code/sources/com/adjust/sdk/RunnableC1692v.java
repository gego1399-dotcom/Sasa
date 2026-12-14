package com.adjust.sdk;

/* renamed from: com.adjust.sdk.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1692v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24272b;

    public /* synthetic */ RunnableC1692v(int i10, Object obj) {
        this.f24271a = i10;
        this.f24272b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24271a) {
            case 0:
                RunnableC1693w runnableC1693w = (RunnableC1693w) this.f24272b;
                OnAdidReadListener onAdidReadListener = runnableC1693w.f24274b.getOnAdidReadListener();
                if (onAdidReadListener != null) {
                    onAdidReadListener.onAdidRead(null);
                }
                runnableC1693w.f24274b.setOnAdidReadListener(null);
                break;
            case 1:
                RunnableC1693w runnableC1693w2 = (RunnableC1693w) this.f24272b;
                OnAttributionReadListener onAttributionReadListener = runnableC1693w2.f24274b.getOnAttributionReadListener();
                if (onAttributionReadListener != null) {
                    onAttributionReadListener.onAttributionRead(null);
                }
                runnableC1693w2.f24274b.setOnAttributionReadListener(null);
                break;
            default:
                PurchaseVerificationHandler purchaseVerificationHandler = (PurchaseVerificationHandler) this.f24272b;
                purchaseVerificationHandler.lastPackageRetryInMilli = 0L;
                purchaseVerificationHandler.sendNextPurchaseVerificationPackage();
                break;
        }
    }
}
