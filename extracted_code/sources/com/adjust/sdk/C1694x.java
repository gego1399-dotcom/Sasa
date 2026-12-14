package com.adjust.sdk;

/* renamed from: com.adjust.sdk.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1694x implements InstallReferrerReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24277a;

    public C1694x(ActivityHandler activityHandler) {
        this.f24277a = activityHandler;
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public final void onFail(String str) {
        ILogger iLogger;
        iLogger = this.f24277a.logger;
        iLogger.debug(str, new Object[0]);
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public final void onInstallReferrerRead(ReferrerDetails referrerDetails, String str) {
        this.f24277a.sendInstallReferrer(referrerDetails, str);
    }
}
