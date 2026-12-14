package com.braze.storage;

import Rh.C;
import b6.C1480d;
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
import wl.V;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class r1 {
    public static final String b() {
        return "Push ID storage already migrated to DataStore";
    }

    public static final String c() {
        return "Migration for push ID map completed successfully";
    }

    public static final String d() {
        return "Failed to migrate push ID storage to DataStore.";
    }

    public final AbstractC3257g a(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(3), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.PUSH_ID_MAP.getKey()))) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.n(4), 6, (Object) null);
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    linkedHashMap.put(str2, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) t1.f25273d, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C1480d(str2, (Long) value, 2), 6, (Object) null);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.e(linkedHashMap, 3), 7, (Object) null);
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
            c2.g(za.f.y0(DataStoreKey.PUSH_ID_MAP.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(5), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new b6.n(6), 4, (Object) null);
            return currentData;
        }
    }

    public static final String a() {
        return C.p("Starting migration for key: ", DataStoreKey.PUSH_ID_MAP.getKey());
    }

    public static final String a(String str, Object obj) {
        return "Migrating push id: " + str + " with timestamp: " + obj;
    }

    public static final String a(Map map) {
        return C.j(map.size(), "Migrated ", " push identifiers to DataStore");
    }
}
