package com.adjust.sdk;

/* renamed from: com.adjust.sdk.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1671a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24196a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24197b;

    public /* synthetic */ RunnableC1671a(ActivityHandler activityHandler, int i10) {
        this.f24196a = i10;
        this.f24197b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24196a) {
            case 0:
                this.f24197b.lambda$sendPreinstallReferrer$19();
                break;
            case 1:
                this.f24197b.lambda$removeGlobalPartnerParameters$31();
                break;
            case 2:
                this.f24197b.lambda$endFirstSessionDelay$48();
                break;
            case 3:
                this.f24197b.lambda$sendPreinstallReferrer$18();
                break;
            case 4:
                this.f24197b.lambda$removeGlobalCallbackParameters$29();
                break;
            case 5:
                this.f24197b.lambda$gdprForgetMe$34();
                break;
            case 6:
                this.f24197b.lambda$gdprForgetMe$35();
                break;
            default:
                this.f24197b.lambda$sendReftagReferrer$16();
                break;
        }
    }
}
