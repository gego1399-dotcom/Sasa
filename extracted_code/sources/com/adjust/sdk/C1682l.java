package com.adjust.sdk;

/* renamed from: com.adjust.sdk.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1682l implements IRunActivityHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustThirdPartySharing f24231b;

    public /* synthetic */ C1682l(AdjustThirdPartySharing adjustThirdPartySharing, int i10) {
        this.f24230a = i10;
        this.f24231b = adjustThirdPartySharing;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f24230a) {
            case 0:
                activityHandler.tryTrackThirdPartySharingI(this.f24231b);
                break;
            default:
                activityHandler.tryTrackThirdPartySharingI(this.f24231b);
                break;
        }
    }
}
