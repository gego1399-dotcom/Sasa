package com.adjust.sdk;

/* renamed from: com.adjust.sdk.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1681k implements IRunActivityHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24227a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24229c;

    public /* synthetic */ C1681k(String str, String str2, int i10) {
        this.f24227a = i10;
        this.f24228b = str;
        this.f24229c = str2;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f24227a) {
            case 0:
                activityHandler.addGlobalPartnerParameterI(this.f24228b, this.f24229c);
                break;
            default:
                activityHandler.addGlobalCallbackParameterI(this.f24228b, this.f24229c);
                break;
        }
    }
}
