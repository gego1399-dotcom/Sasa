package com.adjust.sdk;

import java.lang.ref.WeakReference;

/* renamed from: com.adjust.sdk.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1690t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24266b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24267c;

    public /* synthetic */ RunnableC1690t(int i10, Object obj, Object obj2) {
        this.f24265a = i10;
        this.f24266b = obj;
        this.f24267c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityState activityState;
        AdjustConfig adjustConfig;
        AdjustConfig adjustConfig2;
        AdjustAttribution adjustAttribution;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        switch (this.f24265a) {
            case 0:
                OnAdidReadListener onAdidReadListener = (OnAdidReadListener) this.f24267c;
                activityState = ((ActivityHandler) this.f24266b).activityState;
                onAdidReadListener.onAdidRead(activityState.adid);
                break;
            case 1:
                ActivityHandler activityHandler = (ActivityHandler) this.f24266b;
                adjustConfig = activityHandler.adjustConfig;
                if (adjustConfig.onRemoteTriggerListener != null) {
                    adjustConfig2 = activityHandler.adjustConfig;
                    adjustConfig2.onRemoteTriggerListener.onRemoteTrigger((AdjustRemoteTrigger) this.f24267c);
                    break;
                }
                break;
            case 2:
                ((ActivityHandler) this.f24266b).launchAttributionResponseTasksI((AttributionResponseData) this.f24267c);
                break;
            case 3:
                ((ActivityHandler) this.f24266b).launchPurchaseVerificationResponseTasksI((PurchaseVerificationResponseData) this.f24267c);
                break;
            case 4:
                ((ActivityHandler) this.f24266b).processRemoteTriggersI((ResponseData) this.f24267c);
                break;
            case 5:
                OnAttributionReadListener onAttributionReadListener = (OnAttributionReadListener) this.f24267c;
                adjustAttribution = ((ActivityHandler) this.f24266b).attribution;
                onAttributionReadListener.onAttributionRead(adjustAttribution);
                break;
            case 6:
                ((OnDeeplinkResolvedListener) this.f24267c).onDeeplinkResolved(((SdkClickResponseData) this.f24266b).resolvedDeeplink);
                break;
            case 7:
                ((PurchaseVerificationResponseData) this.f24267c).activityPackage.getPurchaseVerificationCallback().onVerificationFinished((AdjustPurchaseVerificationResult) this.f24266b);
                break;
            case 8:
                ((OnDeeplinkResolvedListener) this.f24267c).onDeeplinkResolved((String) this.f24266b);
                break;
            case 9:
                ((ActivityHandler) this.f24266b).sendLicenseVerificationDataI((LicenseData) this.f24267c);
                break;
            case 10:
                ((ActivityHandler) this.f24266b).launchSdkClickResponseTasksI((SdkClickResponseData) this.f24267c);
                break;
            case 11:
                ((OnAdidReadListener) ((L) this.f24266b).f24162e).onAdidRead((String) this.f24267c);
                break;
            case 12:
                ((OnAttributionReadListener) ((L) this.f24266b).f24162e).onAttributionRead((AdjustAttribution) this.f24267c);
                break;
            case 13:
                AttributionHandler attributionHandler = (AttributionHandler) this.f24266b;
                weakReference = attributionHandler.activityHandlerWeakRef;
                IActivityHandler iActivityHandler = (IActivityHandler) weakReference.get();
                if (iActivityHandler != null) {
                    attributionHandler.checkSessionResponseI(iActivityHandler, (SessionResponseData) this.f24267c);
                    break;
                }
                break;
            case 14:
                AttributionHandler attributionHandler2 = (AttributionHandler) this.f24266b;
                weakReference2 = attributionHandler2.activityHandlerWeakRef;
                IActivityHandler iActivityHandler2 = (IActivityHandler) weakReference2.get();
                if (iActivityHandler2 != null) {
                    attributionHandler2.checkSdkClickResponseI(iActivityHandler2, (SdkClickResponseData) this.f24267c);
                    break;
                }
                break;
            case 15:
                AttributionHandler attributionHandler3 = (AttributionHandler) this.f24266b;
                weakReference3 = attributionHandler3.activityHandlerWeakRef;
                IActivityHandler iActivityHandler3 = (IActivityHandler) weakReference3.get();
                if (iActivityHandler3 != null) {
                    attributionHandler3.checkAttributionResponseI(iActivityHandler3, (AttributionResponseData) this.f24267c);
                    break;
                }
                break;
            case 16:
                AttributionHandler attributionHandler4 = (AttributionHandler) this.f24266b;
                weakReference4 = attributionHandler4.activityHandlerWeakRef;
                IActivityHandler iActivityHandler4 = (IActivityHandler) weakReference4.get();
                if (iActivityHandler4 != null) {
                    ResponseData responseData = (ResponseData) this.f24267c;
                    if (responseData.trackingState != TrackingState.OPTED_OUT) {
                        if (responseData instanceof AttributionResponseData) {
                            attributionHandler4.checkAttributionResponseI(iActivityHandler4, (AttributionResponseData) responseData);
                            break;
                        }
                    } else {
                        iActivityHandler4.gotOptOutResponse();
                        break;
                    }
                }
                break;
            case 17:
                ((PackageHandler) this.f24266b).sendNextI(((ResponseData) this.f24267c).continueIn);
                break;
            default:
                ((PurchaseVerificationHandler) this.f24266b).sendPurchaseVerificationPackageI((ActivityPackage) this.f24267c);
                break;
        }
    }

    public /* synthetic */ RunnableC1690t(int i10, Object obj, Object obj2, boolean z5) {
        this.f24265a = i10;
        this.f24267c = obj;
        this.f24266b = obj2;
    }
}
