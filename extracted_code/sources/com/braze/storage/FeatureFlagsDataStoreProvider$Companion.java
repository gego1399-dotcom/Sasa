package com.braze.storage;

import Rh.C;
import a0.C1053G;
import b6.C1477a;
import b6.C1479c;
import com.braze.enums.DataStoreKey;
import com.braze.models.FeatureFlag;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import wl.C5146e;
import wl.C5152h;
import wl.Q;
import xl.AbstractC5236d;
import xl.C5235c;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"com/braze/storage/FeatureFlagsDataStoreProvider$Companion", "", "<init>", "()V", "Ld2/e;", "sharedPrefs", "Lf2/g;", "currentData", "migrateFeatureFlagStorageToJson", "(Ld2/e;Lf2/g;)Lf2/g;", "migrateFeatureFlagImpressionMapToJson", "", "FEATURE_FLAGS_DATA_STORE_STORAGE", "Ljava/lang/String;", "FEATURE_FLAGS_ELIGIBILITY_SHARED_PREFS", "FEATURE_FLAGS_STORAGE_SHARED_PREFS", "FEATURE_FLAGS_IMPRESSION_LOGGED_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FeatureFlagsDataStoreProvider$Companion {
    public /* synthetic */ FeatureFlagsDataStoreProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$10() {
        return C.p("Starting migration for key: ", DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11(Object obj, String str) {
        return "Added impression:" + obj + " for feature flag:" + str + " from SharedPreferences";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13() {
        return "Migration for Feature Flags impression map completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagImpressionMapToJson$lambda$15() {
        return "Failed to migrate Feature Flags impression map to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$0() {
        return C.p("Starting migration for key: ", DataStoreKey.FEATURE_FLAGS.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$2$lambda$1(String str) {
        return C.p("Added feature flag from SharedPreferences key: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$6$lambda$4(FeatureFlag featureFlag) {
        return String.valueOf(featureFlag != null ? C.p("Successfully decoded feature flag: ", featureFlag.getId()) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$6$lambda$5(String str) {
        return C.p("Failed to parse FeatureFlag from JSON: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$8$lambda$7() {
        return "Migration for feature flags completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateFeatureFlagStorageToJson$lambda$9() {
        return "Failed to migrate feature flags storage to DataStore.";
    }

    public final AbstractC3257g migrateFeatureFlagImpressionMapToJson(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(1), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    linkedHashMap.put(str2, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) i1.f25195d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1477a((Boolean) value, str2, 1), 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(linkedHashMap, new Q(wl.y0.f57262a, C5152h.f57205a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = "{}";
            }
            C3252b c2 = currentData.c();
            c2.g(za.f.y0(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(2), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new C1479c(3), 4, (Object) null);
            return currentData;
        }
    }

    public final AbstractC3257g migrateFeatureFlagStorageToJson(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        FeatureFlag featureFlag;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(28), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.FEATURE_FLAGS.getKey()))) {
            return currentData;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) i1.f25195d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(str2, 16), 7, (Object) null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                try {
                    featureFlag = com.braze.support.m.f25344a.a(new JSONObject(str3));
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) i1.f25195d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.r(featureFlag, 6), 7, (Object) null);
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) i1.f25195d, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new V5.b(str3, 17), 4, (Object) null);
                    featureFlag = null;
                }
                if (featureFlag != null) {
                    arrayList2.add(featureFlag);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(arrayList2, new C5146e(FeatureFlag.Companion.serializer()));
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = arrayList2 instanceof Map ? "{}" : "[]";
            }
            C3252b c2 = currentData.c();
            c2.g(za.f.y0(DataStoreKey.FEATURE_FLAGS.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(29), 7, (Object) null);
            return c2;
        } catch (Exception e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new C1479c(0), 4, (Object) null);
            return currentData;
        }
    }

    private FeatureFlagsDataStoreProvider$Companion() {
    }
}
