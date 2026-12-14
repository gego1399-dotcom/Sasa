package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2138c3 extends Q2 implements InterfaceC2148d3 {
    public static InterfaceC2148d3 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof InterfaceC2148d3 ? (InterfaceC2148d3) queryLocalInterface : new C2128b3(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        boolean z5;
        InterfaceC2168f3 interfaceC2168f3 = null;
        InterfaceC2188h3 interfaceC2188h3 = null;
        InterfaceC2168f3 interfaceC2168f32 = null;
        InterfaceC2168f3 interfaceC2168f33 = null;
        InterfaceC2168f3 interfaceC2168f34 = null;
        InterfaceC2168f3 interfaceC2168f35 = null;
        InterfaceC2218k3 interfaceC2218k3 = null;
        InterfaceC2218k3 interfaceC2218k32 = null;
        InterfaceC2218k3 interfaceC2218k33 = null;
        InterfaceC2168f3 interfaceC2168f36 = null;
        InterfaceC2168f3 interfaceC2168f37 = null;
        InterfaceC2168f3 interfaceC2168f38 = null;
        InterfaceC2168f3 interfaceC2168f39 = null;
        InterfaceC2168f3 interfaceC2168f310 = null;
        InterfaceC2168f3 interfaceC2168f311 = null;
        InterfaceC2248n3 interfaceC2248n3 = null;
        InterfaceC2168f3 interfaceC2168f312 = null;
        InterfaceC2168f3 interfaceC2168f313 = null;
        InterfaceC2168f3 interfaceC2168f314 = null;
        InterfaceC2168f3 interfaceC2168f315 = null;
        InterfaceC2168f3 interfaceC2168f316 = null;
        switch (i10) {
            case 1:
                Ub.c G02 = ObjectWrapper.G0(parcel.readStrongBinder());
                zzdb zzdbVar = (zzdb) R2.a(parcel, zzdb.CREATOR);
                long readLong = parcel.readLong();
                R2.d(parcel);
                initialize(G02, zzdbVar, readLong);
                break;
            case 2:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) R2.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                boolean z10 = parcel.readInt() != 0;
                long readLong2 = parcel.readLong();
                R2.d(parcel);
                logEvent(readString, readString2, bundle, z6, z10, readLong2);
                break;
            case 3:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f3 = queryLocalInterface instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface : new C2158e3(readStrongBinder);
                }
                InterfaceC2168f3 interfaceC2168f317 = interfaceC2168f3;
                long readLong3 = parcel.readLong();
                R2.d(parcel);
                logEventAndBundle(readString3, readString4, bundle2, interfaceC2168f317, readLong3);
                break;
            case 4:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                Ub.c G03 = ObjectWrapper.G0(parcel.readStrongBinder());
                ClassLoader classLoader = R2.f29946a;
                z5 = parcel.readInt() != 0;
                long readLong4 = parcel.readLong();
                R2.d(parcel);
                setUserProperty(readString5, readString6, G03, z5, readLong4);
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                ClassLoader classLoader2 = R2.f29946a;
                z5 = parcel.readInt() != 0;
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f316 = queryLocalInterface2 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface2 : new C2158e3(readStrongBinder2);
                }
                R2.d(parcel);
                getUserProperties(readString7, readString8, z5, interfaceC2168f316);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f315 = queryLocalInterface3 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface3 : new C2158e3(readStrongBinder3);
                }
                R2.d(parcel);
                getMaxUserProperties(readString9, interfaceC2168f315);
                break;
            case 7:
                String readString10 = parcel.readString();
                long readLong5 = parcel.readLong();
                R2.d(parcel);
                setUserId(readString10, readLong5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                long readLong6 = parcel.readLong();
                R2.d(parcel);
                setConditionalUserProperty(bundle3, readLong6);
                break;
            case 9:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                Bundle bundle4 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                R2.d(parcel);
                clearConditionalUserProperty(readString11, readString12, bundle4);
                break;
            case 10:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f314 = queryLocalInterface4 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface4 : new C2158e3(readStrongBinder4);
                }
                R2.d(parcel);
                getConditionalUserProperties(readString13, readString14, interfaceC2168f314);
                break;
            case 11:
                ClassLoader classLoader3 = R2.f29946a;
                z5 = parcel.readInt() != 0;
                long readLong7 = parcel.readLong();
                R2.d(parcel);
                setMeasurementEnabled(z5, readLong7);
                break;
            case 12:
                long readLong8 = parcel.readLong();
                R2.d(parcel);
                resetAnalyticsData(readLong8);
                break;
            case 13:
                long readLong9 = parcel.readLong();
                R2.d(parcel);
                setMinimumSessionDuration(readLong9);
                break;
            case 14:
                long readLong10 = parcel.readLong();
                R2.d(parcel);
                setSessionTimeoutDuration(readLong10);
                break;
            case 15:
                Ub.c G04 = ObjectWrapper.G0(parcel.readStrongBinder());
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                long readLong11 = parcel.readLong();
                R2.d(parcel);
                setCurrentScreen(G04, readString15, readString16, readLong11);
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f313 = queryLocalInterface5 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface5 : new C2158e3(readStrongBinder5);
                }
                R2.d(parcel);
                getCurrentScreenName(interfaceC2168f313);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f312 = queryLocalInterface6 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface6 : new C2158e3(readStrongBinder6);
                }
                R2.d(parcel);
                getCurrentScreenClass(interfaceC2168f312);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    interfaceC2248n3 = queryLocalInterface7 instanceof InterfaceC2248n3 ? (InterfaceC2248n3) queryLocalInterface7 : new C2228l3(readStrongBinder7);
                }
                R2.d(parcel);
                setInstanceIdProvider(interfaceC2248n3);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f311 = queryLocalInterface8 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface8 : new C2158e3(readStrongBinder8);
                }
                R2.d(parcel);
                getCachedAppInstanceId(interfaceC2168f311);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f310 = queryLocalInterface9 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface9 : new C2158e3(readStrongBinder9);
                }
                R2.d(parcel);
                getAppInstanceId(interfaceC2168f310);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f39 = queryLocalInterface10 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface10 : new C2158e3(readStrongBinder10);
                }
                R2.d(parcel);
                getGmpAppId(interfaceC2168f39);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f38 = queryLocalInterface11 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface11 : new C2158e3(readStrongBinder11);
                }
                R2.d(parcel);
                generateEventId(interfaceC2168f38);
                break;
            case 23:
                String readString17 = parcel.readString();
                long readLong12 = parcel.readLong();
                R2.d(parcel);
                beginAdUnitExposure(readString17, readLong12);
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                String readString18 = parcel.readString();
                long readLong13 = parcel.readLong();
                R2.d(parcel);
                endAdUnitExposure(readString18, readLong13);
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                Ub.c G05 = ObjectWrapper.G0(parcel.readStrongBinder());
                long readLong14 = parcel.readLong();
                R2.d(parcel);
                onActivityStarted(G05, readLong14);
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Ub.c G06 = ObjectWrapper.G0(parcel.readStrongBinder());
                long readLong15 = parcel.readLong();
                R2.d(parcel);
                onActivityStopped(G06, readLong15);
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Ub.c G07 = ObjectWrapper.G0(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                long readLong16 = parcel.readLong();
                R2.d(parcel);
                onActivityCreated(G07, bundle5, readLong16);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Ub.c G08 = ObjectWrapper.G0(parcel.readStrongBinder());
                long readLong17 = parcel.readLong();
                R2.d(parcel);
                onActivityDestroyed(G08, readLong17);
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                Ub.c G09 = ObjectWrapper.G0(parcel.readStrongBinder());
                long readLong18 = parcel.readLong();
                R2.d(parcel);
                onActivityPaused(G09, readLong18);
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                Ub.c G010 = ObjectWrapper.G0(parcel.readStrongBinder());
                long readLong19 = parcel.readLong();
                R2.d(parcel);
                onActivityResumed(G010, readLong19);
                break;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                Ub.c G011 = ObjectWrapper.G0(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f37 = queryLocalInterface12 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface12 : new C2158e3(readStrongBinder12);
                }
                long readLong20 = parcel.readLong();
                R2.d(parcel);
                onActivitySaveInstanceState(G011, interfaceC2168f37, readLong20);
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                Bundle bundle6 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f36 = queryLocalInterface13 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface13 : new C2158e3(readStrongBinder13);
                }
                long readLong21 = parcel.readLong();
                R2.d(parcel);
                performAction(bundle6, interfaceC2168f36, readLong21);
                break;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                int readInt = parcel.readInt();
                String readString19 = parcel.readString();
                Ub.c G012 = ObjectWrapper.G0(parcel.readStrongBinder());
                Ub.c G013 = ObjectWrapper.G0(parcel.readStrongBinder());
                Ub.c G014 = ObjectWrapper.G0(parcel.readStrongBinder());
                R2.d(parcel);
                logHealthData(readInt, readString19, G012, G013, G014);
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    interfaceC2218k33 = queryLocalInterface14 instanceof InterfaceC2218k3 ? (InterfaceC2218k3) queryLocalInterface14 : new C2198i3(readStrongBinder14);
                }
                R2.d(parcel);
                setEventInterceptor(interfaceC2218k33);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    interfaceC2218k32 = queryLocalInterface15 instanceof InterfaceC2218k3 ? (InterfaceC2218k3) queryLocalInterface15 : new C2198i3(readStrongBinder15);
                }
                R2.d(parcel);
                registerOnMeasurementEventListener(interfaceC2218k32);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    interfaceC2218k3 = queryLocalInterface16 instanceof InterfaceC2218k3 ? (InterfaceC2218k3) queryLocalInterface16 : new C2198i3(readStrongBinder16);
                }
                R2.d(parcel);
                unregisterOnMeasurementEventListener(interfaceC2218k3);
                break;
            case 37:
                HashMap readHashMap = parcel.readHashMap(R2.f29946a);
                R2.d(parcel);
                initForTests(readHashMap);
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f35 = queryLocalInterface17 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface17 : new C2158e3(readStrongBinder17);
                }
                int readInt2 = parcel.readInt();
                R2.d(parcel);
                getTestFlag(interfaceC2168f35, readInt2);
                break;
            case 39:
                ClassLoader classLoader4 = R2.f29946a;
                z5 = parcel.readInt() != 0;
                R2.d(parcel);
                setDataCollectionEnabled(z5);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f34 = queryLocalInterface18 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface18 : new C2158e3(readStrongBinder18);
                }
                R2.d(parcel);
                isDataCollectionEnabled(interfaceC2168f34);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                R2.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long readLong22 = parcel.readLong();
                R2.d(parcel);
                clearMeasurementEnabled(readLong22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                long readLong23 = parcel.readLong();
                R2.d(parcel);
                setConsent(bundle8, readLong23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                long readLong24 = parcel.readLong();
                R2.d(parcel);
                setConsentThirdParty(bundle9, readLong24);
                break;
            case 46:
                IBinder readStrongBinder19 = parcel.readStrongBinder();
                if (readStrongBinder19 != null) {
                    IInterface queryLocalInterface19 = readStrongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f33 = queryLocalInterface19 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface19 : new C2158e3(readStrongBinder19);
                }
                R2.d(parcel);
                getSessionId(interfaceC2168f33);
                break;
            case 48:
                Intent intent = (Intent) R2.a(parcel, Intent.CREATOR);
                R2.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                zzdd zzddVar = (zzdd) R2.a(parcel, zzdd.CREATOR);
                String readString20 = parcel.readString();
                String readString21 = parcel.readString();
                long readLong25 = parcel.readLong();
                R2.d(parcel);
                setCurrentScreenByScionActivityInfo(zzddVar, readString20, readString21, readLong25);
                break;
            case 51:
                zzdd zzddVar2 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                long readLong26 = parcel.readLong();
                R2.d(parcel);
                onActivityStartedByScionActivityInfo(zzddVar2, readLong26);
                break;
            case 52:
                zzdd zzddVar3 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                long readLong27 = parcel.readLong();
                R2.d(parcel);
                onActivityStoppedByScionActivityInfo(zzddVar3, readLong27);
                break;
            case 53:
                zzdd zzddVar4 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                Bundle bundle10 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                long readLong28 = parcel.readLong();
                R2.d(parcel);
                onActivityCreatedByScionActivityInfo(zzddVar4, bundle10, readLong28);
                break;
            case 54:
                zzdd zzddVar5 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                long readLong29 = parcel.readLong();
                R2.d(parcel);
                onActivityDestroyedByScionActivityInfo(zzddVar5, readLong29);
                break;
            case 55:
                zzdd zzddVar6 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                long readLong30 = parcel.readLong();
                R2.d(parcel);
                onActivityPausedByScionActivityInfo(zzddVar6, readLong30);
                break;
            case 56:
                zzdd zzddVar7 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                long readLong31 = parcel.readLong();
                R2.d(parcel);
                onActivityResumedByScionActivityInfo(zzddVar7, readLong31);
                break;
            case 57:
                zzdd zzddVar8 = (zzdd) R2.a(parcel, zzdd.CREATOR);
                IBinder readStrongBinder20 = parcel.readStrongBinder();
                if (readStrongBinder20 != null) {
                    IInterface queryLocalInterface20 = readStrongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    interfaceC2168f32 = queryLocalInterface20 instanceof InterfaceC2168f3 ? (InterfaceC2168f3) queryLocalInterface20 : new C2158e3(readStrongBinder20);
                }
                long readLong32 = parcel.readLong();
                R2.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(zzddVar8, interfaceC2168f32, readLong32);
                break;
            case 58:
                IBinder readStrongBinder21 = parcel.readStrongBinder();
                if (readStrongBinder21 != null) {
                    IInterface queryLocalInterface21 = readStrongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    interfaceC2188h3 = queryLocalInterface21 instanceof InterfaceC2188h3 ? (InterfaceC2188h3) queryLocalInterface21 : new C2178g3(readStrongBinder21);
                }
                R2.d(parcel);
                retrieveAndUploadBatches(interfaceC2188h3);
                break;
            case 59:
                String readString22 = parcel.readString();
                String readString23 = parcel.readString();
                Bundle bundle11 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                boolean z11 = parcel.readInt() != 0;
                boolean z12 = parcel.readInt() != 0;
                long readLong33 = parcel.readLong();
                long readLong34 = parcel.readLong();
                R2.d(parcel);
                logEventWithElapsedTime(readString22, readString23, bundle11, z11, z12, readLong33, readLong34);
                break;
            case 60:
                Ub.c G015 = ObjectWrapper.G0(parcel.readStrongBinder());
                zzdb zzdbVar2 = (zzdb) R2.a(parcel, zzdb.CREATOR);
                long readLong35 = parcel.readLong();
                long readLong36 = parcel.readLong();
                R2.d(parcel);
                initializeWithElapsedTime(G015, zzdbVar2, readLong35, readLong36);
                break;
            case 61:
                long readLong37 = parcel.readLong();
                long readLong38 = parcel.readLong();
                R2.d(parcel);
                resetAnalyticsDataWithElapsedTime(readLong37, readLong38);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
