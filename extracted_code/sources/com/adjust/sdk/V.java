package com.adjust.sdk;

/* loaded from: classes.dex */
public final class V implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PackageHandler f24188b;

    public /* synthetic */ V(PackageHandler packageHandler, int i10) {
        this.f24187a = i10;
        this.f24188b = packageHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24187a) {
            case 0:
                this.f24188b.initI();
                break;
            default:
                this.f24188b.sendFirstI();
                break;
        }
    }
}
