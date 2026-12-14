package com.adjust.sdk;

/* loaded from: classes3.dex */
public final class I implements IRunActivityHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24152a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24153b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24154c;

    public /* synthetic */ I(String str, String str2, int i10) {
        this.f24152a = i10;
        this.f24153b = str;
        this.f24154c = str2;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f24152a) {
            case 0:
                activityHandler.addGlobalCallbackParameterI(this.f24153b, this.f24154c);
                break;
            default:
                activityHandler.addGlobalPartnerParameterI(this.f24153b, this.f24154c);
                break;
        }
    }
}
