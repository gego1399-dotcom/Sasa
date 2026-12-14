package com.adjust.sdk;

/* renamed from: com.adjust.sdk.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1684n implements IRunActivityHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24237b;

    public /* synthetic */ C1684n(boolean z5, int i10) {
        this.f24236a = i10;
        this.f24237b = z5;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f24236a) {
            case 0:
                activityHandler.tryTrackMeasurementConsentI(this.f24237b);
                break;
            default:
                activityHandler.tryTrackMeasurementConsentI(this.f24237b);
                break;
        }
    }
}
