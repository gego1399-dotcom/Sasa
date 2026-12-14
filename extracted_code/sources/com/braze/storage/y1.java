package com.braze.storage;

import A.B;
import Rh.C;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class y1 {
    public static final String b(String str) {
        return C.p("Migrated Int key: ", str);
    }

    public static final String c(String str) {
        return C.p("Migrated Boolean key: ", str);
    }

    public final AbstractC3257g a(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(15), 7, (Object) null);
        try {
            C3252b c2 = currentData.c();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    c2.g(za.f.y0(str2), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(str2, 11), 7, (Object) null);
                } else if (value instanceof Integer) {
                    c2.g(za.f.j0(str2), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(str2, 12), 7, (Object) null);
                } else if (value instanceof Boolean) {
                    c2.g(za.f.w(str2), value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(str2, 13), 7, (Object) null);
                } else if (value instanceof Set) {
                    Set set = (Set) value;
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    List G02 = CollectionsKt.G0(set);
                    try {
                        C5235c c5235c = AbstractC5236d.f57785d;
                        c5235c.getClass();
                        str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
                    } catch (Exception e10) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                        str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
                    }
                    c2.g(za.f.y0(str2), str);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new U.l(15, str2, set), 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new b6.g(3, str2, value), 6, (Object) null);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(16), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new b6.n(17), 4, (Object) null);
            return currentData;
        }
    }

    public static final String b() {
        return "Failed to migrate runtime configuration to DataStore.";
    }

    public static final String c() {
        return "Migration for RuntimeAppConfiguration completed successfully.";
    }

    public static final String a() {
        return "Starting migration for RuntimeAppConfiguration";
    }

    public static final String a(String str) {
        return C.p("Migrated String key: ", str);
    }

    public static final String a(String str, Set set) {
        return "Migrated StringSet key: " + str + " with " + set.size() + " items";
    }

    public static final String a(String str, Object obj) {
        String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
        StringBuilder sb2 = new StringBuilder("Unknown type for key: ");
        sb2.append(str);
        sb2.append(", value: ");
        sb2.append(obj);
        sb2.append(" (type: ");
        return B.q(sb2, simpleName, ") - skipping migration");
    }
}
