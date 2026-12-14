package com.adjust.sdk;

/* renamed from: com.adjust.sdk.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1678h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24217a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24218b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustPlayStoreSubscription f24219c;

    public /* synthetic */ RunnableC1678h(ActivityHandler activityHandler, AdjustPlayStoreSubscription adjustPlayStoreSubscription, int i10) {
        this.f24217a = i10;
        this.f24218b = activityHandler;
        this.f24219c = adjustPlayStoreSubscription;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24217a) {
            case 0:
                this.f24218b.lambda$trackPlayStoreSubscription$42(this.f24219c);
                break;
            default:
                this.f24218b.lambda$trackPlayStoreSubscription$43(this.f24219c);
                break;
        }
    }
}
