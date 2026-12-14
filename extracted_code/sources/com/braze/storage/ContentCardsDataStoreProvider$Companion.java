package com.braze.storage;

import Fi.J;
import Rh.C;
import a0.C1053G;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/braze/storage/ContentCardsDataStoreProvider$Companion", "", "<init>", "()V", "Ld2/e;", "sharedPrefs", "Lf2/g;", "currentData", "migrateContentCardsStorageToJson", "(Ld2/e;Lf2/g;)Lf2/g;", "migrateContentCardsMetadataToJson", "", "CONTENT_CARDS_DATA_STORE_STORAGE", "Ljava/lang/String;", "CARD_CACHE_SHARED_PREFS", "METADATA_CACHE_SHARED_PREFS", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ContentCardsDataStoreProvider$Companion {
    public /* synthetic */ ContentCardsDataStoreProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsMetadataToJson$lambda$7() {
        return "Starting migration for Content Cards metadata keys.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsMetadataToJson$lambda$8() {
        return "Metadata migration completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsMetadataToJson$lambda$9() {
        return "Failed to migrate content cards metadata to DataStore.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$0() {
        return C.p("Starting migration for key: ", DataStoreKey.CONTENT_CARDS.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$3$lambda$1(String str) {
        return C.p("Added content card from SharedPreferences key: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$3$lambda$2(Object obj) {
        return C.q("Content card value from SharedPreferences: ", " is not a String and will not be migrated to DataStore.", obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$5$lambda$4(List list) {
        return C.j(list.size(), "Migration for content cards completed successfully. Migrated ", " cards.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateContentCardsStorageToJson$lambda$6() {
        return "Failed to migrate content cards storage to DataStore.";
    }

    public final AbstractC3257g migrateContentCardsMetadataToJson(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        String str2;
        String str3 = "40.1.1";
        String str4 = "[]";
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(24), 7, (Object) null);
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(dataStoreKey.getKey()))) {
            return currentData;
        }
        try {
            C3252b c2 = currentData.c();
            Collection e10 = sharedPrefs.e(dataStoreKey.getKey());
            Collection collection = kotlin.collections.u.f50854a;
            if (e10 == null) {
                e10 = collection;
            }
            List G02 = CollectionsKt.G0(e10);
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
            }
            c2.g(za.f.y0(DataStoreKey.DISMISSED_CARDS.getKey()), str);
            Collection e12 = sharedPrefs.e(DataStoreKey.EXPIRED_CARDS.getKey());
            if (e12 == null) {
                e12 = collection;
            }
            List G03 = CollectionsKt.G0(e12);
            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c2 = AbstractC5236d.f57785d;
                c5235c2.getClass();
                str2 = c5235c2.b(G03, new C5146e(wl.y0.f57262a));
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str2 = (!(G03 instanceof Map) && (G03 instanceof List)) ? "[]" : "{}";
            }
            c2.g(za.f.y0(DataStoreKey.EXPIRED_CARDS.getKey()), str2);
            Collection e14 = sharedPrefs.e(DataStoreKey.TEST_CARDS.getKey());
            if (e14 != null) {
                collection = e14;
            }
            List G04 = CollectionsKt.G0(collection);
            DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c3 = AbstractC5236d.f57785d;
                c5235c3.getClass();
                str4 = c5235c3.b(G04, new C5146e(wl.y0.f57262a));
            } catch (Exception e15) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.f25326E, (Throwable) e15, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                if ((G04 instanceof Map) || !(G04 instanceof List)) {
                    str4 = "{}";
                }
            }
            c2.g(za.f.y0(DataStoreKey.TEST_CARDS.getKey()), str4);
            DataStoreKey dataStoreKey2 = DataStoreKey.LAST_CARD_UPDATED_AT;
            c2.g(za.f.m0(dataStoreKey2.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey2.getKey())));
            DataStoreKey dataStoreKey3 = DataStoreKey.LAST_FULL_CARD_SYNC_AT;
            c2.g(za.f.m0(dataStoreKey3.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey3.getKey())));
            DataStoreKey dataStoreKey4 = DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP;
            c2.g(za.f.m0(dataStoreKey4.getKey()), Long.valueOf(sharedPrefs.c(dataStoreKey4.getKey())));
            DataStoreKey dataStoreKey5 = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
            String d7 = sharedPrefs.d(dataStoreKey5.getKey(), "40.1.1");
            if (d7 != null) {
                str3 = d7;
            }
            c2.g(za.f.y0(dataStoreKey5.getKey()), str3);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(25), 7, (Object) null);
            return c2;
        } catch (Exception e16) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e16, false, (Function0) new C1053G(26), 4, (Object) null);
            return currentData;
        }
    }

    public final AbstractC3257g migrateContentCardsStorageToJson(C2849e sharedPrefs, AbstractC3257g currentData) {
        String str;
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1053G(22), 7, (Object) null);
        if (((C3252b) currentData).f44407a.containsKey(za.f.y0(DataStoreKey.CONTENT_CARDS.getKey()))) {
            return currentData;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : sharedPrefs.b().entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    arrayList.add(value);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m.f25213d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(str2, 15), 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) m.f25213d, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new al.p(2, value), 7, (Object) null);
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
            c2.g(za.f.y0(DataStoreKey.CONTENT_CARDS.getKey()), str);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) c2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J(4, arrayList), 7, (Object) null);
            return c2;
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new C1053G(23), 4, (Object) null);
            return currentData;
        }
    }

    private ContentCardsDataStoreProvider$Companion() {
    }
}
