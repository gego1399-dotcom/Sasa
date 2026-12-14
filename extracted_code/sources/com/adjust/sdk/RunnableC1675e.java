package com.adjust.sdk;

/* renamed from: com.adjust.sdk.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1675e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24209a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24210b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustEvent f24211c;

    public /* synthetic */ RunnableC1675e(ActivityHandler activityHandler, AdjustEvent adjustEvent, int i10) {
        this.f24209a = i10;
        this.f24210b = activityHandler;
        this.f24211c = adjustEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24209a) {
            case 0:
                this.f24210b.lambda$trackEvent$3(this.f24211c);
                break;
            default:
                this.f24210b.lambda$trackEvent$4(this.f24211c);
                break;
        }
    }
}
