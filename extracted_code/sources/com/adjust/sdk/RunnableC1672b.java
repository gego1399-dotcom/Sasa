package com.adjust.sdk;

/* renamed from: com.adjust.sdk.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1672b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24200b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24201c;

    public /* synthetic */ RunnableC1672b(ActivityHandler activityHandler, boolean z5, int i10) {
        this.f24199a = i10;
        this.f24200b = activityHandler;
        this.f24201c = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24199a) {
            case 0:
                this.f24200b.lambda$onActivityLifecycle$0(this.f24201c);
                break;
            case 1:
                this.f24200b.lambda$trackMeasurementConsent$39(this.f24201c);
                break;
            case 2:
                this.f24200b.lambda$setCoppaComplianceInDelay$49(this.f24201c);
                break;
            case 3:
                this.f24200b.lambda$setOfflineMode$7(this.f24201c);
                break;
            case 4:
                this.f24200b.lambda$setOfflineMode$8(this.f24201c);
                break;
            case 5:
                this.f24200b.lambda$setEnabled$6(this.f24201c);
                break;
            case 6:
                this.f24200b.lambda$setPlayStoreKidsComplianceInDelay$50(this.f24201c);
                break;
            default:
                this.f24200b.lambda$setEnabled$5(this.f24201c);
                break;
        }
    }
}
