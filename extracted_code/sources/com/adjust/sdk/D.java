package com.adjust.sdk;

import android.content.Intent;
import android.net.Uri;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class D implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24139a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24140b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24141c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24142d;

    public /* synthetic */ D(int i10, Object obj, Object obj2, String str) {
        this.f24139a = i10;
        this.f24140b = obj;
        this.f24141c = obj2;
        this.f24142d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdjustConfig adjustConfig;
        AdjustConfig adjustConfig2;
        boolean z5;
        AdjustConfig adjustConfig3;
        WeakReference weakReference;
        switch (this.f24139a) {
            case 0:
                Uri uri = (Uri) this.f24141c;
                ActivityHandler activityHandler = (ActivityHandler) this.f24140b;
                adjustConfig = activityHandler.adjustConfig;
                if (adjustConfig != null) {
                    adjustConfig2 = activityHandler.adjustConfig;
                    if (adjustConfig2.onDeferredDeeplinkResponseListener != null) {
                        adjustConfig3 = activityHandler.adjustConfig;
                        z5 = adjustConfig3.onDeferredDeeplinkResponseListener.launchReceivedDeeplink(uri);
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        activityHandler.launchDeeplinkMain((Intent) this.f24142d, uri);
                        break;
                    }
                }
                break;
            case 1:
                ((ActivityHandler) this.f24140b).sendInstallReferrerI((ReferrerDetails) this.f24141c, (String) this.f24142d);
                break;
            default:
                SdkClickHandler sdkClickHandler = (SdkClickHandler) this.f24140b;
                weakReference = sdkClickHandler.activityHandlerWeakRef;
                IActivityHandler iActivityHandler = (IActivityHandler) weakReference.get();
                if (iActivityHandler != null) {
                    sdkClickHandler.sendSdkClick(PackageFactory.buildPreinstallSdkClickPackage((String) this.f24141c, (String) this.f24142d, iActivityHandler.getActivityState(), iActivityHandler.getAdjustConfig(), iActivityHandler.getDeviceInfo(), iActivityHandler.getGlobalParameters(), iActivityHandler.getFirstSessionDelayManager()));
                    break;
                }
                break;
        }
    }

    public D(ActivityHandler activityHandler, Intent intent, Uri uri) {
        this.f24139a = 0;
        this.f24140b = activityHandler;
        this.f24141c = uri;
        this.f24142d = intent;
    }
}
