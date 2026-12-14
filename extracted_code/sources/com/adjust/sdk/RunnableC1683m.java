package com.adjust.sdk;

/* renamed from: com.adjust.sdk.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1683m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustDeeplink f24234c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24235d;

    public /* synthetic */ RunnableC1683m(ActivityHandler activityHandler, AdjustDeeplink adjustDeeplink, long j10, int i10) {
        this.f24232a = i10;
        this.f24233b = activityHandler;
        this.f24234c = adjustDeeplink;
        this.f24235d = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24232a) {
            case 0:
                this.f24233b.lambda$processDeeplink$13(this.f24234c, this.f24235d);
                break;
            case 1:
                this.f24233b.lambda$processDeeplink$12(this.f24234c, this.f24235d);
                break;
            case 2:
                this.f24233b.lambda$processAndResolveDeeplink$14(this.f24234c, this.f24235d);
                break;
            default:
                this.f24233b.lambda$processAndResolveDeeplink$15(this.f24234c, this.f24235d);
                break;
        }
    }
}
