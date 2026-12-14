package com.braze.storage;

import Rh.C;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.Q;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class z0 {
    public static final String b() {
        return "Failed to migrate event storage to DataStore.";
    }

    public final AbstractC3257g a(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(18), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.EVENT_STORAGE_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    linkedHashMap.put(str2, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b1.f25139b, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(str2, 14), 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b1.f25139b, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new al.p(5, value), 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                wl.y0 y0Var = wl.y0.f57262a;
                str = c5235c.b(linkedHashMap, new Q(y0Var, y0Var));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = "{}";
            }
            C3252b c2 = currentData.c();
            c2.g(za.f.y0(DataStoreKey.EVENT_STORAGE_MAP.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.e(linkedHashMap, 4), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new b6.n(19), 4, (Object) null);
            return currentData;
        }
    }

    public static final String a() {
        return C.p("Starting migration for key: ", DataStoreKey.EVENT_STORAGE_MAP.getKey());
    }

    public static final String a(String str) {
        return C.p("Added event from SharedPreferences key: ", str);
    }

    public static final String a(Object obj) {
        return C.q("Event value from SharedPreferences: ", " is not a String and will not be migrated to DataStore.", obj);
    }

    public static final String a(Map map) {
        return C.j(map.size(), "Migration for events completed successfully. Migrated ", " events.");
    }
}
