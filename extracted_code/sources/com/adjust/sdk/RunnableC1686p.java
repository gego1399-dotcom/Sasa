package com.adjust.sdk;

/* renamed from: com.adjust.sdk.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1686p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24248c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24249d;

    public /* synthetic */ RunnableC1686p(ActivityHandler activityHandler, boolean z5, String str, int i10) {
        this.f24246a = i10;
        this.f24247b = activityHandler;
        this.f24248c = z5;
        this.f24249d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24246a) {
            case 0:
                this.f24247b.lambda$setPushToken$33(this.f24248c, this.f24249d);
                break;
            default:
                this.f24247b.lambda$setPushToken$32(this.f24248c, this.f24249d);
                break;
        }
    }
}
