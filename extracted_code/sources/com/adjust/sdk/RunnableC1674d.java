package com.adjust.sdk;

/* renamed from: com.adjust.sdk.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1674d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24206a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24207b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustAdRevenue f24208c;

    public /* synthetic */ RunnableC1674d(ActivityHandler activityHandler, AdjustAdRevenue adjustAdRevenue, int i10) {
        this.f24206a = i10;
        this.f24207b = activityHandler;
        this.f24208c = adjustAdRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24206a) {
            case 0:
                this.f24207b.lambda$trackAdRevenue$41(this.f24208c);
                break;
            default:
                this.f24207b.lambda$trackAdRevenue$40(this.f24208c);
                break;
        }
    }
}
