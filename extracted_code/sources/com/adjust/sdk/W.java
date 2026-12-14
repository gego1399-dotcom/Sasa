package com.adjust.sdk;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class W implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PackageHandler f24190b;

    public /* synthetic */ W(PackageHandler packageHandler, int i10) {
        this.f24189a = i10;
        this.f24190b = packageHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ILogger iLogger;
        AtomicBoolean atomicBoolean;
        ILogger iLogger2;
        AtomicBoolean atomicBoolean2;
        switch (this.f24189a) {
            case 0:
                PackageHandler packageHandler = this.f24190b;
                iLogger = packageHandler.logger;
                iLogger.verbose("Package handler can send", new Object[0]);
                atomicBoolean = packageHandler.isSending;
                atomicBoolean.set(false);
                packageHandler.sendFirstPackage();
                break;
            case 1:
                this.f24190b.flushI();
                break;
            default:
                PackageHandler packageHandler2 = this.f24190b;
                iLogger2 = packageHandler2.logger;
                iLogger2.verbose("Package handler finished waiting to continue", new Object[0]);
                atomicBoolean2 = packageHandler2.isSending;
                atomicBoolean2.set(false);
                packageHandler2.sendFirstPackage();
                break;
        }
    }
}
