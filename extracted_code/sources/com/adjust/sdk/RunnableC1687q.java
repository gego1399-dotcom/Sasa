package com.adjust.sdk;

/* renamed from: com.adjust.sdk.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1687q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24250a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24251b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustEvent f24252c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnPurchaseVerificationFinishedListener f24253d;

    public /* synthetic */ RunnableC1687q(ActivityHandler activityHandler, AdjustEvent adjustEvent, OnPurchaseVerificationFinishedListener onPurchaseVerificationFinishedListener, int i10) {
        this.f24250a = i10;
        this.f24251b = activityHandler;
        this.f24252c = adjustEvent;
        this.f24253d = onPurchaseVerificationFinishedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24250a) {
            case 0:
                this.f24251b.lambda$verifyAndTrackPlayStorePurchase$46(this.f24252c, this.f24253d);
                break;
            default:
                this.f24251b.lambda$verifyAndTrackPlayStorePurchase$47(this.f24252c, this.f24253d);
                break;
        }
    }
}
