package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.d3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC2148d3 extends IInterface {
    void beginAdUnitExposure(String str, long j10);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j10);

    void endAdUnitExposure(String str, long j10);

    void generateEventId(InterfaceC2168f3 interfaceC2168f3);

    void getAppInstanceId(InterfaceC2168f3 interfaceC2168f3);

    void getCachedAppInstanceId(InterfaceC2168f3 interfaceC2168f3);

    void getConditionalUserProperties(String str, String str2, InterfaceC2168f3 interfaceC2168f3);

    void getCurrentScreenClass(InterfaceC2168f3 interfaceC2168f3);

    void getCurrentScreenName(InterfaceC2168f3 interfaceC2168f3);

    void getGmpAppId(InterfaceC2168f3 interfaceC2168f3);

    void getMaxUserProperties(String str, InterfaceC2168f3 interfaceC2168f3);

    void getSessionId(InterfaceC2168f3 interfaceC2168f3);

    void getTestFlag(InterfaceC2168f3 interfaceC2168f3, int i10);

    void getUserProperties(String str, String str2, boolean z5, InterfaceC2168f3 interfaceC2168f3);

    void initForTests(Map map);

    void initialize(Ub.c cVar, zzdb zzdbVar, long j10);

    void initializeWithElapsedTime(Ub.c cVar, zzdb zzdbVar, long j10, long j11);

    void isDataCollectionEnabled(InterfaceC2168f3 interfaceC2168f3);

    void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j10);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC2168f3 interfaceC2168f3, long j10);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j10, long j11);

    void logHealthData(int i10, String str, Ub.c cVar, Ub.c cVar2, Ub.c cVar3);

    void onActivityCreated(Ub.c cVar, Bundle bundle, long j10);

    void onActivityCreatedByScionActivityInfo(zzdd zzddVar, Bundle bundle, long j10);

    void onActivityDestroyed(Ub.c cVar, long j10);

    void onActivityDestroyedByScionActivityInfo(zzdd zzddVar, long j10);

    void onActivityPaused(Ub.c cVar, long j10);

    void onActivityPausedByScionActivityInfo(zzdd zzddVar, long j10);

    void onActivityResumed(Ub.c cVar, long j10);

    void onActivityResumedByScionActivityInfo(zzdd zzddVar, long j10);

    void onActivitySaveInstanceState(Ub.c cVar, InterfaceC2168f3 interfaceC2168f3, long j10);

    void onActivitySaveInstanceStateByScionActivityInfo(zzdd zzddVar, InterfaceC2168f3 interfaceC2168f3, long j10);

    void onActivityStarted(Ub.c cVar, long j10);

    void onActivityStartedByScionActivityInfo(zzdd zzddVar, long j10);

    void onActivityStopped(Ub.c cVar, long j10);

    void onActivityStoppedByScionActivityInfo(zzdd zzddVar, long j10);

    void performAction(Bundle bundle, InterfaceC2168f3 interfaceC2168f3, long j10);

    void registerOnMeasurementEventListener(InterfaceC2218k3 interfaceC2218k3);

    void resetAnalyticsData(long j10);

    void resetAnalyticsDataWithElapsedTime(long j10, long j11);

    void retrieveAndUploadBatches(InterfaceC2188h3 interfaceC2188h3);

    void setConditionalUserProperty(Bundle bundle, long j10);

    void setConsent(Bundle bundle, long j10);

    void setConsentThirdParty(Bundle bundle, long j10);

    void setCurrentScreen(Ub.c cVar, String str, String str2, long j10);

    void setCurrentScreenByScionActivityInfo(zzdd zzddVar, String str, String str2, long j10);

    void setDataCollectionEnabled(boolean z5);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC2218k3 interfaceC2218k3);

    void setInstanceIdProvider(InterfaceC2248n3 interfaceC2248n3);

    void setMeasurementEnabled(boolean z5, long j10);

    void setMinimumSessionDuration(long j10);

    void setSessionTimeoutDuration(long j10);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j10);

    void setUserProperty(String str, String str2, Ub.c cVar, boolean z5, long j10);

    void unregisterOnMeasurementEventListener(InterfaceC2218k3 interfaceC2218k3);
}
