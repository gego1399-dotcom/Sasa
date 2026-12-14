package com.adjust.sdk;

/* loaded from: classes3.dex */
public final class B implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24134a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SessionResponseData f24135b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24136c;

    public /* synthetic */ B(ActivityHandler activityHandler, SessionResponseData sessionResponseData, int i10) {
        this.f24134a = i10;
        this.f24136c = activityHandler;
        this.f24135b = sessionResponseData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        AdjustConfig adjustConfig2;
        AdjustConfig adjustConfig3;
        AdjustConfig adjustConfig4;
        AdjustConfig adjustConfig5;
        AdjustConfig adjustConfig6;
        switch (this.f24134a) {
            case 0:
                ActivityHandler activityHandler = this.f24136c;
                adjustConfig = activityHandler.adjustConfig;
                if (adjustConfig != null) {
                    adjustConfig2 = activityHandler.adjustConfig;
                    if (adjustConfig2.onSessionTrackingSucceededListener != null) {
                        adjustConfig3 = activityHandler.adjustConfig;
                        adjustConfig3.onSessionTrackingSucceededListener.onSessionTrackingSucceeded(this.f24135b.getSuccessResponseData());
                        break;
                    }
                }
                break;
            case 1:
                ActivityHandler activityHandler2 = this.f24136c;
                adjustConfig4 = activityHandler2.adjustConfig;
                if (adjustConfig4 != null) {
                    adjustConfig5 = activityHandler2.adjustConfig;
                    if (adjustConfig5.onSessionTrackingFailedListener != null) {
                        adjustConfig6 = activityHandler2.adjustConfig;
                        adjustConfig6.onSessionTrackingFailedListener.onSessionTrackingFailed(this.f24135b.getFailureResponseData());
                        break;
                    }
                }
                break;
            default:
                this.f24136c.launchSessionResponseTasksI(this.f24135b);
                break;
        }
    }
}
