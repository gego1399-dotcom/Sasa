package com.adjust.sdk;

/* renamed from: com.adjust.sdk.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1677g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24215b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24216c;

    public /* synthetic */ RunnableC1677g(ActivityHandler activityHandler, String str, int i10) {
        this.f24214a = i10;
        this.f24215b = activityHandler;
        this.f24216c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24214a) {
            case 0:
                this.f24215b.lambda$setExternalDeviceIdInDelay$51(this.f24216c);
                break;
            case 1:
                this.f24215b.lambda$removeGlobalPartnerParameter$27(this.f24216c);
                break;
            default:
                this.f24215b.lambda$removeGlobalCallbackParameter$25(this.f24216c);
                break;
        }
    }
}
