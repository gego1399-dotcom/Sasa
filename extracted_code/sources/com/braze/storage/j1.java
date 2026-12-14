package com.braze.storage;

import A.B;
import M5.C0598b;
import Rh.C;
import b6.C1479c;
import com.braze.enums.DataStoreKey;
import com.braze.models.BrazeGeofence;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.C5146e;
import wl.Q;
import wl.V;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class j1 {
    public static final String b() {
        return B.m("Migration for ", DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey(), " completed successfully");
    }

    public static final String c() {
        return "Failed to migrate individual reeligibility map to DataStore.";
    }

    public static final String d(String str) {
        return C.p("Starting migration for key: ", str);
    }

    public static final String e(String str) {
        return C.p("Added geofence from SharedPreferences key: ", str);
    }

    public static final String f(String str) {
        return B.m("Added timestamp for geofence:", str, " from SharedPreferences");
    }

    public final AbstractC3257g a(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(25), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(str2, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(str2, 22), 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(linkedHashMap, new Q(wl.y0.f57262a, V.f57177a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = "{}";
            }
            C3252b c2 = currentData.c();
            c2.g(za.f.y0(DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(26), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new C1479c(27), 4, (Object) null);
            return currentData;
        }
    }

    public static final String c(String str) {
        return B.m("Failed to migrate ", str, " list to DataStore.");
    }

    public static final String b(String str) {
        return B.m("Migration for ", str, " completed successfully");
    }

    public static final String a() {
        return C.p("Starting migration for key: ", DataStoreKey.INDIVIDUAL_REELIGIBILITY_MAP.getKey());
    }

    public final AbstractC3257g a(C2849e sharedPrefs, AbstractC3257g currentData, String key) {
        String str;
        BrazeGeofence brazeGeofence;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        Intrinsics.d(key, "key");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(key, 23), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(key))) {
            return currentData;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(str2, 24), 7, (Object) null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    brazeGeofence = (BrazeGeofence) c5235c.a(str3, BrazeGeofence.Companion.serializer());
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0598b(brazeGeofence, 1), 7, (Object) null);
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) GeofenceDataStoreProvider.Companion, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new V5.b(str3, 25), 4, (Object) null);
                    brazeGeofence = null;
                }
                if (brazeGeofence != null) {
                    arrayList2.add(brazeGeofence);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c2 = AbstractC5236d.f57785d;
                c5235c2.getClass();
                str = c5235c2.b(arrayList2, new C5146e(BrazeGeofence.Companion.serializer()));
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = arrayList2 instanceof Map ? "{}" : "[]";
            }
            C3252b c2 = currentData.c();
            c2.g(za.f.y0(key), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(key, 26), 7, (Object) null);
            return c2;
        } catch (Exception e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new V5.b(key, 27), 4, (Object) null);
            return currentData;
        }
    }

    public static final String a(BrazeGeofence brazeGeofence) {
        return C.p("Successfully decoded geofence: ", brazeGeofence.getId());
    }

    public static final String a(String str) {
        return C.p("Failed to decode BrazeGeofence from JSON: ", str);
    }
}
