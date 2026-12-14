package com.braze.managers;

import A.B;
import M5.C0599c;
import Rh.C;
import Rj.InterfaceC0848d;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.models.BrazeGeofence;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.GeofenceDataStoreProvider;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import wl.C5132E;
import wl.C5152h;
import wl.C5174x;
import wl.N;
import wl.Q;
import wl.V;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final GeofenceDataStoreProvider f24734a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f24735b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f24736c;

    /* renamed from: d, reason: collision with root package name */
    public long f24737d;

    /* renamed from: e, reason: collision with root package name */
    public long f24738e;

    /* renamed from: f, reason: collision with root package name */
    public int f24739f;

    /* renamed from: g, reason: collision with root package name */
    public int f24740g;

    public n(k2 serverConfigStorageProvider, com.braze.events.e internalIEventMessenger, GeofenceDataStoreProvider dataStoreProvider) {
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(internalIEventMessenger, "internalIEventMessenger");
        Intrinsics.d(dataStoreProvider, "dataStoreProvider");
        this.f24734a = dataStoreProvider;
        ((com.braze.events.d) internalIEventMessenger).c(com.braze.events.internal.y.class, new C5.e(2, this));
        this.f24735b = a();
        this.f24736c = new AtomicBoolean(false);
        Object readData = dataStoreProvider.readData(DataStoreKey.GLOBAL_LAST_REQUEST, 0L);
        Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.Long");
        this.f24737d = ((Long) readData).longValue();
        Object readData2 = dataStoreProvider.readData(DataStoreKey.GLOBAL_LAST_REPORT, 0L);
        Intrinsics.b(readData2, "null cannot be cast to non-null type kotlin.Long");
        this.f24738e = ((Long) readData2).longValue();
        this.f24739f = serverConfigStorageProvider.t();
        this.f24740g = serverConfigStorageProvider.s();
    }

    public static final String b(long j10, n nVar) {
        return "Geofence request suppressed since only " + j10 + " seconds have passed since the last time geofences were requested (minimum interval: " + nVar.f24739f + ").";
    }

    public static final String c(String str) {
        return B.m("Deleting outdated id ", str, " from re-eligibility list.");
    }

    public static final String d(String str) {
        return B.m("Retaining id ", str, " in re-eligibility list.");
    }

    public final void a(com.braze.models.response.m serverConfig) {
        Intrinsics.d(serverConfig, "serverConfig");
        int i10 = serverConfig.f24936e;
        if (i10 >= 0) {
            this.f24739f = i10;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new I5.a(i10, 2), 6, (Object) null);
        }
        int i11 = serverConfig.f24937f;
        if (i11 >= 0) {
            this.f24740g = i11;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new I5.a(i11, 1), 6, (Object) null);
        }
    }

    public static final String b() {
        return "Geofences have not been requested for the current session yet. Request is eligible.";
    }

    public static final String b(String str) {
        return C.p("Exception trying to parse re-eligibility id: ", str);
    }

    public static final void a(n nVar, com.braze.events.internal.y it) {
        Intrinsics.d(it, "it");
        nVar.f24736c.set(false);
    }

    public static final String c() {
        return "Geofences have already been requested for the current session. Geofence request not eligible.";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.Map] */
    public final void a(List brazeGeofenceList) {
        Map linkedHashMap;
        Q q5;
        Q q10;
        String str;
        Intrinsics.d(brazeGeofenceList, "brazeGeofenceList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = brazeGeofenceList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((BrazeGeofence) it.next()).getId());
        }
        HashSet hashSet = new HashSet(this.f24735b.keySet());
        GeofenceDataStoreProvider geofenceDataStoreProvider = this.f24734a;
        DataStoreKey dataStoreKey = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.l0(dataStoreKey), 12, (Object) null);
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Object readData = geofenceDataStoreProvider.readData(dataStoreKey, "");
                Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) readData;
                if (StringsKt.G1(str2)) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    boolean G1 = StringsKt.G1(str2);
                    kotlin.collections.t tVar = kotlin.collections.t.f50853a;
                    if (!G1 && !Intrinsics.areEqual(StringsKt.g2(str2).toString(), "null")) {
                        try {
                            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
                            InterfaceC0848d b7 = xVar.b(Long.class);
                            if (Intrinsics.areEqual(b7, xVar.b(String.class))) {
                                wl.y0 y0Var = wl.y0.f57262a;
                                q10 = new Q(y0Var, y0Var);
                            } else {
                                if (Intrinsics.areEqual(b7, xVar.b(Long.TYPE))) {
                                    q5 = new Q(wl.y0.f57262a, V.f57177a);
                                } else if (Intrinsics.areEqual(b7, xVar.b(Boolean.TYPE))) {
                                    q5 = new Q(wl.y0.f57262a, C5152h.f57205a);
                                } else if (Intrinsics.areEqual(b7, xVar.b(Integer.TYPE))) {
                                    q5 = new Q(wl.y0.f57262a, N.f57167a);
                                } else if (Intrinsics.areEqual(b7, xVar.b(Double.TYPE))) {
                                    q5 = new Q(wl.y0.f57262a, C5174x.f57256a);
                                } else if (Intrinsics.areEqual(b7, xVar.b(Float.TYPE))) {
                                    q5 = new Q(wl.y0.f57262a, C5132E.f57142a);
                                } else {
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) m.f24733a, 6, (Object) null);
                                }
                                q10 = q5;
                            }
                            Object a2 = AbstractC5236d.f57785d.a(str2, q10);
                            Intrinsics.b(a2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, T of com.braze.support.DataStoreUtils.toStringMap>");
                            tVar = (Map) a2;
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.g(str2), 4, (Object) null);
                        }
                    }
                    linkedHashMap = A.c(kotlin.collections.y.A(tVar));
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.m0(dataStoreKey), 8, (Object) null);
                linkedHashMap = new LinkedHashMap();
            }
        }
        Map map = linkedHashMap;
        Iterator it2 = hashSet.iterator();
        Intrinsics.c(it2, "iterator(...)");
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            Intrinsics.checkNotNull(str3);
            if (!linkedHashSet.contains(a(str3))) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.m(str3, 8), 7, (Object) null);
                this.f24735b.remove(str3);
                map.remove(str3);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.m(str3, 9), 7, (Object) null);
            }
        }
        GeofenceDataStoreProvider geofenceDataStoreProvider2 = this.f24734a;
        DataStoreKey dataStoreKey2 = DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP;
        if (dataStoreKey2.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.r0(dataStoreKey2), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(map, new Q(wl.y0.f57262a, V.f57177a));
            } catch (Exception e12) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            geofenceDataStoreProvider2.writeData(dataStoreKey2, str);
        } catch (Exception e13) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new com.braze.storage.s0(dataStoreKey2), 8, (Object) null);
        }
    }

    public static final String b(int i10) {
        return C.j(i10, "Min time since last geofence report reset via server configuration: ", ".");
    }

    public final boolean a(boolean z5, long j10) {
        final long j11 = j10 - this.f24737d;
        if (!z5 && this.f24739f > j11) {
            final int i10 = 0;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: M5.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return com.braze.managers.n.b(j11, this);
                        default:
                            return com.braze.managers.n.a(j11, this);
                    }
                }
            }, 7, (Object) null);
            return false;
        }
        if (z5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(j11, 5), 7, (Object) null);
        } else {
            final int i11 = 1;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: M5.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return com.braze.managers.n.b(j11, this);
                        default:
                            return com.braze.managers.n.a(j11, this);
                    }
                }
            }, 7, (Object) null);
        }
        if (this.f24736c.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(25), 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(26), 7, (Object) null);
        return false;
    }

    public static final String a(long j10) {
        return B.k(j10, "Ignoring rate limit for this geofence request. Elapsed time since last request:");
    }

    public static final String a(long j10, n nVar) {
        return j10 + " seconds have passed since the last time geofences were requested (minimum interval: " + nVar.f24739f + ").";
    }

    public final String a(String reEligibilityId) {
        Intrinsics.d(reEligibilityId, "reEligibilityId");
        try {
            return (String) new Regex("_").f(2, reEligibilityId).get(1);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.m(reEligibilityId, 7), 4, (Object) null);
            return null;
        }
    }

    public static final String a(int i10) {
        return C.j(i10, "Min time since last geofence request reset via server configuration: ", ".");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0167 A[LOOP:0: B:5:0x0161->B:7:0x0167, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.concurrent.ConcurrentHashMap a() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.n.a():java.util.concurrent.ConcurrentHashMap");
    }

    public static final String a(n nVar, String str) {
        return B.m("Retrieving geofence id ", nVar.a(str), " eligibility information from local storage.");
    }
}
