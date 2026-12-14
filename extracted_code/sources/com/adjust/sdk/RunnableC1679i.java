package com.adjust.sdk;

/* renamed from: com.adjust.sdk.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1679i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24221b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OnIsEnabledListener f24222c;

    public /* synthetic */ RunnableC1679i(ActivityHandler activityHandler, OnIsEnabledListener onIsEnabledListener, int i10) {
        this.f24220a = i10;
        this.f24221b = activityHandler;
        this.f24222c = onIsEnabledListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24220a) {
            case 0:
                this.f24221b.lambda$isEnabled$9(this.f24222c);
                break;
            case 1:
                this.f24221b.lambda$isEnabled$11(this.f24222c);
                break;
            default:
                this.f24221b.lambda$isEnabled$10(this.f24222c);
                break;
        }
    }
}
