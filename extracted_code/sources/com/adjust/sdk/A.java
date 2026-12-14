package com.adjust.sdk;

/* loaded from: classes3.dex */
public final class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24131a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EventResponseData f24132b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24133c;

    public /* synthetic */ A(ActivityHandler activityHandler, EventResponseData eventResponseData, int i10) {
        this.f24131a = i10;
        this.f24133c = activityHandler;
        this.f24132b = eventResponseData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        AdjustConfig adjustConfig2;
        AdjustConfig adjustConfig3;
        AdjustConfig adjustConfig4;
        AdjustConfig adjustConfig5;
        AdjustConfig adjustConfig6;
        switch (this.f24131a) {
            case 0:
                ActivityHandler activityHandler = this.f24133c;
                adjustConfig = activityHandler.adjustConfig;
                if (adjustConfig != null) {
                    adjustConfig2 = activityHandler.adjustConfig;
                    if (adjustConfig2.onEventTrackingSucceededListener != null) {
                        adjustConfig3 = activityHandler.adjustConfig;
                        adjustConfig3.onEventTrackingSucceededListener.onEventTrackingSucceeded(this.f24132b.getSuccessResponseData());
                        break;
                    }
                }
                break;
            case 1:
                ActivityHandler activityHandler2 = this.f24133c;
                adjustConfig4 = activityHandler2.adjustConfig;
                if (adjustConfig4 != null) {
                    adjustConfig5 = activityHandler2.adjustConfig;
                    if (adjustConfig5.onEventTrackingFailedListener != null) {
                        adjustConfig6 = activityHandler2.adjustConfig;
                        adjustConfig6.onEventTrackingFailedListener.onEventTrackingFailed(this.f24132b.getFailureResponseData());
                        break;
                    }
                }
                break;
            default:
                this.f24133c.launchEventResponseTasksI(this.f24132b);
                break;
        }
    }
}
