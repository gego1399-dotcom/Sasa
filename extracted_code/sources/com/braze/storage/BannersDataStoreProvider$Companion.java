package com.braze.storage;

import Fi.J;
import Rh.C;
import a0.C1053G;
import b6.C1477a;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wl.C5146e;
import wl.C5152h;
import wl.Q;
import xl.AbstractC5236d;
import xl.C5235c;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"com/braze/storage/BannersDataStoreProvider$Companion", "", "<init>", "()V", "Ld2/e;", "sharedPrefs", "Lf2/g;", "currentData", "migrateBannerStorageToJson", "(Ld2/e;Lf2/g;)Lf2/g;", "migrateBannerImpressionMapToJson", "", "BANNERS_DATA_STORE_STORAGE", "Ljava/lang/String;", "BANNERS_STORAGE_SHARED_PREFS", "BANNERS_ELIGIBILITY_SHARED_PREFS", "BANNERS_IMPRESSION_LOGGED_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BannersDataStoreProvider$Companion {
    public /* synthetic */ BannersDataStoreProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$11$lambda$10() {
        return "Migration for Banners impression map completed successfully.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$12() {
        return "Failed to migrate banner impression map to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$7() {
        return C.p("Starting migration for key: ", DataStoreKey.BANNERS_IMPRESSION_MAP.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerImpressionMapToJson$lambda$9$lambda$8(Object obj, String str) {
        return "Added impression:" + obj + " for banner:" + str + " from SharedPreferences";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$0() {
        return C.p("Starting migration for key: ", DataStoreKey.BANNERS.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$3$lambda$1(String str) {
        return C.p("Added banner from SharedPreferences key: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$3$lambda$2(Object obj) {
        return C.q("Banner value from SharedPreferences: ", " is not a String and will not be migrated to DataStore.", obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$5$lambda$4(List list) {
        return C.j(list.size(), "Migration for banners completed successfully. Migrated ", " banners.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBannerStorageToJson$lambda$6() {
        return "Failed to migrate banner storage to DataStore.";
    }

    public final AbstractC3257g migrateBannerImpressionMapToJson(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(19), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.BANNERS_IMPRESSION_MAP.getKey()))) {
            return currentData;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    linkedHashMap.put(str2, value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) e.f25159d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1477a((Boolean) value, str2, 0), 7, (Object) null);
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
            c2.g(za.f.y0(DataStoreKey.BANNERS_IMPRESSION_MAP.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(20), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new C1053G(21), 4, (Object) null);
            return currentData;
        }
    }

    public final AbstractC3257g migrateBannerStorageToJson(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(17), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.BANNERS.getKey()))) {
            return currentData;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) e.f25159d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(str2, 14), 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) e.f25159d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new al.p(1, value), 7, (Object) null);
                }
            }
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(arrayList, new C5146e(wl.y0.f57262a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = arrayList instanceof Map ? "{}" : "[]";
            }
            C3252b c2 = currentData.c();
            c2.g(za.f.y0(DataStoreKey.BANNERS.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J(3, arrayList), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new C1053G(18), 4, (Object) null);
            return currentData;
        }
    }

    private BannersDataStoreProvider$Companion() {
    }
}
