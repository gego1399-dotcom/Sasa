package com.adjust.sdk;

/* loaded from: classes3.dex */
public final class J implements IRunActivityHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24155a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24156b;

    public /* synthetic */ J(int i10, Object obj) {
        this.f24155a = i10;
        this.f24156b = obj;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        AdjustConfig adjustConfig;
        switch (this.f24155a) {
            case 0:
                activityHandler.removeGlobalCallbackParameterI((String) this.f24156b);
                break;
            case 1:
                activityHandler.removeGlobalPartnerParameterI((String) this.f24156b);
                break;
            default:
                adjustConfig = ((ActivityHandler) this.f24156b).adjustConfig;
                activityHandler.lambda$setEnabled$5(adjustConfig.startEnabled.booleanValue());
                break;
        }
    }
}
