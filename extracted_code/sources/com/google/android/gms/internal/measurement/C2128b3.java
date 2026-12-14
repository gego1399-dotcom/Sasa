package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;

/* renamed from: com.google.android.gms.internal.measurement.b3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2128b3 extends AbstractC1600a implements InterfaceC2148d3 {
    public C2128b3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", 2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void beginAdUnitExposure(String str, long j10) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeLong(j10);
        L0(23, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        R2.b(I02, bundle);
        L0(9, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void endAdUnitExposure(String str, long j10) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeLong(j10);
        L0(24, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void generateEventId(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(22, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getAppInstanceId(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(20, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getCachedAppInstanceId(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(19, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getConditionalUserProperties(String str, String str2, InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        R2.c(I02, interfaceC2168f3);
        L0(10, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getCurrentScreenClass(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(17, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getCurrentScreenName(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(16, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getGmpAppId(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(21, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getMaxUserProperties(String str, InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        I02.writeString(str);
        R2.c(I02, interfaceC2168f3);
        L0(6, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getSessionId(InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        L0(46, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getTestFlag(InterfaceC2168f3 interfaceC2168f3, int i10) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2168f3);
        I02.writeInt(i10);
        L0(38, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void getUserProperties(String str, String str2, boolean z5, InterfaceC2168f3 interfaceC2168f3) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        ClassLoader classLoader = R2.f29946a;
        I02.writeInt(z5 ? 1 : 0);
        R2.c(I02, interfaceC2168f3);
        L0(5, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void initialize(Ub.c cVar, zzdb zzdbVar, long j10) {
        Parcel I02 = I0();
        R2.c(I02, cVar);
        R2.b(I02, zzdbVar);
        I02.writeLong(j10);
        L0(1, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void initializeWithElapsedTime(Ub.c cVar, zzdb zzdbVar, long j10, long j11) {
        Parcel I02 = I0();
        R2.c(I02, cVar);
        R2.b(I02, zzdbVar);
        I02.writeLong(j10);
        I02.writeLong(j11);
        L0(60, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j10, long j11) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        R2.b(I02, bundle);
        I02.writeInt(z5 ? 1 : 0);
        I02.writeInt(z6 ? 1 : 0);
        I02.writeLong(j10);
        I02.writeLong(j11);
        L0(59, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void logHealthData(int i10, String str, Ub.c cVar, Ub.c cVar2, Ub.c cVar3) {
        Parcel I02 = I0();
        I02.writeInt(5);
        I02.writeString(str);
        R2.c(I02, cVar);
        R2.c(I02, cVar2);
        R2.c(I02, cVar3);
        L0(33, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivityCreatedByScionActivityInfo(zzdd zzddVar, Bundle bundle, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        R2.b(I02, bundle);
        I02.writeLong(j10);
        L0(53, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivityDestroyedByScionActivityInfo(zzdd zzddVar, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        I02.writeLong(j10);
        L0(54, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivityPausedByScionActivityInfo(zzdd zzddVar, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        I02.writeLong(j10);
        L0(55, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivityResumedByScionActivityInfo(zzdd zzddVar, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        I02.writeLong(j10);
        L0(56, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzdd zzddVar, InterfaceC2168f3 interfaceC2168f3, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        R2.c(I02, interfaceC2168f3);
        I02.writeLong(j10);
        L0(57, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivityStartedByScionActivityInfo(zzdd zzddVar, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        I02.writeLong(j10);
        L0(51, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void onActivityStoppedByScionActivityInfo(zzdd zzddVar, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        I02.writeLong(j10);
        L0(52, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void performAction(Bundle bundle, InterfaceC2168f3 interfaceC2168f3, long j10) {
        Parcel I02 = I0();
        R2.b(I02, bundle);
        R2.c(I02, interfaceC2168f3);
        I02.writeLong(j10);
        L0(32, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void registerOnMeasurementEventListener(InterfaceC2218k3 interfaceC2218k3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2218k3);
        L0(35, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void resetAnalyticsData(long j10) {
        Parcel I02 = I0();
        I02.writeLong(j10);
        L0(12, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void resetAnalyticsDataWithElapsedTime(long j10, long j11) {
        Parcel I02 = I0();
        I02.writeLong(j10);
        I02.writeLong(j11);
        L0(61, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void retrieveAndUploadBatches(InterfaceC2188h3 interfaceC2188h3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2188h3);
        L0(58, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setConditionalUserProperty(Bundle bundle, long j10) {
        Parcel I02 = I0();
        R2.b(I02, bundle);
        I02.writeLong(j10);
        L0(8, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setConsentThirdParty(Bundle bundle, long j10) {
        Parcel I02 = I0();
        R2.b(I02, bundle);
        I02.writeLong(j10);
        L0(45, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setCurrentScreenByScionActivityInfo(zzdd zzddVar, String str, String str2, long j10) {
        Parcel I02 = I0();
        R2.b(I02, zzddVar);
        I02.writeString(str);
        I02.writeString(str2);
        I02.writeLong(j10);
        L0(50, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setDataCollectionEnabled(boolean z5) {
        Parcel I02 = I0();
        ClassLoader classLoader = R2.f29946a;
        I02.writeInt(z5 ? 1 : 0);
        L0(39, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel I02 = I0();
        R2.b(I02, bundle);
        L0(42, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setEventInterceptor(InterfaceC2218k3 interfaceC2218k3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2218k3);
        L0(34, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setMeasurementEnabled(boolean z5, long j10) {
        Parcel I02 = I0();
        ClassLoader classLoader = R2.f29946a;
        I02.writeInt(z5 ? 1 : 0);
        I02.writeLong(j10);
        L0(11, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setSessionTimeoutDuration(long j10) {
        Parcel I02 = I0();
        I02.writeLong(j10);
        L0(14, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setUserId(String str, long j10) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeLong(j10);
        L0(7, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void setUserProperty(String str, String str2, Ub.c cVar, boolean z5, long j10) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        R2.c(I02, cVar);
        I02.writeInt(z5 ? 1 : 0);
        I02.writeLong(j10);
        L0(4, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public final void unregisterOnMeasurementEventListener(InterfaceC2218k3 interfaceC2218k3) {
        Parcel I02 = I0();
        R2.c(I02, interfaceC2218k3);
        L0(36, I02);
    }
}
