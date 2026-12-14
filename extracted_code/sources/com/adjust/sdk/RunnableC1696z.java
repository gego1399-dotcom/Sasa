package com.adjust.sdk;

import android.content.Context;

/* renamed from: com.adjust.sdk.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1696z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24281a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityHandler f24282b;

    public /* synthetic */ RunnableC1696z(ActivityHandler activityHandler, int i10) {
        this.f24281a = i10;
        this.f24282b = activityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        ILogger iLogger;
        ILogger iLogger2;
        DeviceInfo deviceInfo;
        ILogger iLogger3;
        ILogger iLogger4;
        ILogger iLogger5;
        ILogger iLogger6;
        ILogger iLogger7;
        switch (this.f24281a) {
            case 0:
                ActivityHandler activityHandler = this.f24282b;
                Context context = activityHandler.getContext();
                adjustConfig = activityHandler.adjustConfig;
                String str = adjustConfig.fbAppId;
                iLogger = activityHandler.logger;
                ReferrerDetails metaReferrer = Reflection.getMetaReferrer(context, str, iLogger);
                if (metaReferrer != null) {
                    activityHandler.sendInstallReferrer(metaReferrer, "meta");
                    break;
                }
                break;
            case 1:
                ActivityHandler activityHandler2 = this.f24282b;
                if (!SharedPreferencesManager.getDefaultInstance(activityHandler2.getContext()).getLicenseVerificationTracked()) {
                    Context context2 = activityHandler2.getContext();
                    iLogger2 = activityHandler2.logger;
                    deviceInfo = activityHandler2.deviceInfo;
                    LicenseData licenseRequiredData = Reflection.getLicenseRequiredData(context2, iLogger2, deviceInfo.appInstallTime);
                    if (licenseRequiredData != null) {
                        activityHandler2.sendLicenseVerificationData(licenseRequiredData);
                        break;
                    }
                }
                break;
            case 2:
                this.f24282b.foregroundTimerFired();
                break;
            case 3:
                ActivityHandler activityHandler3 = this.f24282b;
                Context context3 = activityHandler3.getContext();
                iLogger3 = activityHandler3.logger;
                ReferrerDetails huaweiAdsReferrer = Reflection.getHuaweiAdsReferrer(context3, iLogger3);
                if (huaweiAdsReferrer != null) {
                    activityHandler3.sendInstallReferrer(huaweiAdsReferrer, Constants.REFERRER_API_HUAWEI_ADS);
                    break;
                }
                break;
            case 4:
                ActivityHandler activityHandler4 = this.f24282b;
                Context context4 = activityHandler4.getContext();
                iLogger4 = activityHandler4.logger;
                ReferrerDetails huaweiAppGalleryReferrer = Reflection.getHuaweiAppGalleryReferrer(context4, iLogger4);
                if (huaweiAppGalleryReferrer != null) {
                    activityHandler4.sendInstallReferrer(huaweiAppGalleryReferrer, Constants.REFERRER_API_HUAWEI_APP_GALLERY);
                    break;
                }
                break;
            case 5:
                ActivityHandler activityHandler5 = this.f24282b;
                Context context5 = activityHandler5.getContext();
                iLogger5 = activityHandler5.logger;
                ReferrerDetails samsungReferrer = Reflection.getSamsungReferrer(context5, iLogger5);
                if (samsungReferrer != null) {
                    activityHandler5.sendInstallReferrer(samsungReferrer, Constants.REFERRER_API_SAMSUNG);
                    break;
                }
                break;
            case 6:
                ActivityHandler activityHandler6 = this.f24282b;
                Context context6 = activityHandler6.getContext();
                iLogger6 = activityHandler6.logger;
                ReferrerDetails xiaomiReferrer = Reflection.getXiaomiReferrer(context6, iLogger6);
                if (xiaomiReferrer != null) {
                    activityHandler6.sendInstallReferrer(xiaomiReferrer, Constants.REFERRER_API_XIAOMI);
                    break;
                }
                break;
            default:
                ActivityHandler activityHandler7 = this.f24282b;
                Context context7 = activityHandler7.getContext();
                iLogger7 = activityHandler7.logger;
                ReferrerDetails vivoReferrer = Reflection.getVivoReferrer(context7, iLogger7);
                if (vivoReferrer != null) {
                    activityHandler7.sendInstallReferrer(vivoReferrer, Constants.REFERRER_API_VIVO);
                    break;
                }
                break;
        }
    }
}
