package com.adjust.sdk;

/* loaded from: classes3.dex */
public final class C implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24137a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24138b;

    public /* synthetic */ C(ActivityHandler activityHandler, int i10) {
        this.f24137a = i10;
        this.f24138b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        AdjustConfig adjustConfig2;
        AdjustConfig adjustConfig3;
        AdjustAttribution adjustAttribution;
        switch (this.f24137a) {
            case 0:
                ActivityHandler activityHandler = this.f24138b;
                adjustConfig = activityHandler.adjustConfig;
                if (adjustConfig != null) {
                    adjustConfig2 = activityHandler.adjustConfig;
                    if (adjustConfig2.onAttributionChangedListener != null) {
                        adjustConfig3 = activityHandler.adjustConfig;
                        OnAttributionChangedListener onAttributionChangedListener = adjustConfig3.onAttributionChangedListener;
                        adjustAttribution = activityHandler.attribution;
                        onAttributionChangedListener.onAttributionChanged(adjustAttribution);
                        break;
                    }
                }
                break;
            case 1:
                this.f24138b.gotOptOutResponseI();
                break;
            case 2:
                this.f24138b.foregroundTimerFiredI();
                break;
            case 3:
                this.f24138b.backgroundTimerFiredI();
                break;
            default:
                this.f24138b.backgroundTimerFired();
                break;
        }
    }
}
