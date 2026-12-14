package com.adjust.sdk;

import java.util.List;

/* loaded from: classes3.dex */
public final class Y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24192a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityPackage f24193b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SdkClickHandler f24194c;

    public /* synthetic */ Y(SdkClickHandler sdkClickHandler, ActivityPackage activityPackage, int i10) {
        this.f24192a = i10;
        this.f24194c = sdkClickHandler;
        this.f24193b = activityPackage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ILogger iLogger;
        List list2;
        ILogger iLogger2;
        switch (this.f24192a) {
            case 0:
                SdkClickHandler sdkClickHandler = this.f24194c;
                list = sdkClickHandler.packageQueue;
                ActivityPackage activityPackage = this.f24193b;
                list.add(activityPackage);
                iLogger = sdkClickHandler.logger;
                list2 = sdkClickHandler.packageQueue;
                iLogger.debug("Added sdk_click %d", Integer.valueOf(list2.size()));
                iLogger2 = sdkClickHandler.logger;
                iLogger2.verbose("%s", activityPackage.getExtendedString());
                sdkClickHandler.sendNextSdkClick();
                break;
            default:
                ActivityPackage activityPackage2 = this.f24193b;
                SdkClickHandler sdkClickHandler2 = this.f24194c;
                sdkClickHandler2.sendSdkClickI(activityPackage2);
                sdkClickHandler2.sendNextSdkClick();
                break;
        }
    }
}
