package com.adjust.sdk;

/* renamed from: com.adjust.sdk.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1676f implements IRunActivityHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24212a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24213b;

    public /* synthetic */ C1676f(String str, int i10) {
        this.f24212a = i10;
        this.f24213b = str;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f24212a) {
            case 0:
                activityHandler.removeGlobalPartnerParameterI(this.f24213b);
                break;
            default:
                activityHandler.removeGlobalCallbackParameterI(this.f24213b);
                break;
        }
    }
}
