package com.adjust.sdk;

/* renamed from: com.adjust.sdk.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1680j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustPlayStorePurchase f24225c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnPurchaseVerificationFinishedListener f24226d;

    public /* synthetic */ RunnableC1680j(ActivityHandler activityHandler, AdjustPlayStorePurchase adjustPlayStorePurchase, OnPurchaseVerificationFinishedListener onPurchaseVerificationFinishedListener, int i10) {
        this.f24223a = i10;
        this.f24224b = activityHandler;
        this.f24225c = adjustPlayStorePurchase;
        this.f24226d = onPurchaseVerificationFinishedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24223a) {
            case 0:
                this.f24224b.lambda$verifyPlayStorePurchase$44(this.f24225c, this.f24226d);
                break;
            default:
                this.f24224b.lambda$verifyPlayStorePurchase$45(this.f24225c, this.f24226d);
                break;
        }
    }
}
