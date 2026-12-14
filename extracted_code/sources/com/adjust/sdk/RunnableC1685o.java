package com.adjust.sdk;

/* renamed from: com.adjust.sdk.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1685o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24242a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24243b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24244c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24245d;

    public /* synthetic */ RunnableC1685o(ActivityHandler activityHandler, String str, String str2, int i10) {
        this.f24242a = i10;
        this.f24243b = activityHandler;
        this.f24244c = str;
        this.f24245d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24242a) {
            case 0:
                this.f24243b.lambda$addGlobalPartnerParameter$23(this.f24244c, this.f24245d);
                break;
            default:
                this.f24243b.lambda$addGlobalCallbackParameter$21(this.f24244c, this.f24245d);
                break;
        }
    }
}
