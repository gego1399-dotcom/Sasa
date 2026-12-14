package com.braze.storage;

import A.B;
import Rh.C;
import b6.C1479c;
import com.braze.enums.DataStoreKey;
import com.braze.storage.ServerConfigDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import f2.C3255e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/braze/storage/ServerConfigDataStoreProvider$Companion", "", "<init>", "()V", "Ld2/e;", "sharedPrefs", "Lf2/b;", "mutablePrefs", "Lcom/braze/enums/DataStoreKey;", "key", "", "migrateBlocklistedList", "(Ld2/e;Lf2/b;Lcom/braze/enums/DataStoreKey;)V", "Lf2/g;", "currentData", "migrateBlocklistedLists", "(Ld2/e;Lf2/g;)Lf2/g;", "", "SERVER_CONFIG_DATA_STORE_STORAGE", "Ljava/lang/String;", "SERVER_CONFIG_SHARED_PREFS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lb2/h;", "serverConfigDataStores", "Ljava/util/concurrent/ConcurrentHashMap;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ServerConfigDataStoreProvider$Companion {
    public /* synthetic */ ServerConfigDataStoreProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void migrateBlocklistedList(C2849e sharedPrefs, C3252b mutablePrefs, final DataStoreKey key) {
        String str;
        try {
            String d7 = sharedPrefs.d(key.getKey(), null);
            if (d7 != null && !StringsKt.G1(d7)) {
                JSONArray jSONArray = new JSONArray(d7);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String string = jSONArray.getString(i10);
                    Intrinsics.c(string, "getString(...)");
                    arrayList.add(string);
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
                C3255e y02 = za.f.y0(key.getKey());
                mutablePrefs.getClass();
                mutablePrefs.g(y02, str);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new U.l(11, key, arrayList), 7, (Object) null);
                return;
            }
            final int i11 = 0;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: b6.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String migrateBlocklistedList$lambda$5;
                    String migrateBlocklistedList$lambda$6;
                    switch (i11) {
                        case 0:
                            migrateBlocklistedList$lambda$5 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$5(key);
                            return migrateBlocklistedList$lambda$5;
                        default:
                            migrateBlocklistedList$lambda$6 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$6(key);
                            return migrateBlocklistedList$lambda$6;
                    }
                }
            }, 7, (Object) null);
        } catch (Exception e11) {
            final int i12 = 1;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e11, false, new Function0() { // from class: b6.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String migrateBlocklistedList$lambda$5;
                    String migrateBlocklistedList$lambda$6;
                    switch (i12) {
                        case 0:
                            migrateBlocklistedList$lambda$5 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$5(key);
                            return migrateBlocklistedList$lambda$5;
                        default:
                            migrateBlocklistedList$lambda$6 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedList$lambda$6(key);
                            return migrateBlocklistedList$lambda$6;
                    }
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedList$lambda$4(DataStoreKey dataStoreKey, List list) {
        return "Migrated " + dataStoreKey.getKey() + " with " + list.size() + " items.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedList$lambda$5(DataStoreKey dataStoreKey) {
        return B.m("No data found for ", dataStoreKey.getKey(), ", skipping");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedList$lambda$6(DataStoreKey dataStoreKey) {
        return C.p("Failed to migrate ", dataStoreKey.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$0() {
        return "Starting migration for blocklisted lists";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$1() {
        return "Blocklisted lists already migrated, skipping";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$2() {
        return "Migration for blocklisted lists completed successfully";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateBlocklistedLists$lambda$3() {
        return "Failed to migrate blocklisted lists to DataStore";
    }

    public final AbstractC3257g migrateBlocklistedLists(C2849e sharedPrefs, AbstractC3257g currentData) {
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(11), 7, (Object) null);
        DataStoreKey dataStoreKey = DataStoreKey.BLOCKLISTED_EVENTS;
        C3255e y02 = za.f.y0(dataStoreKey.getKey());
        LinkedHashMap linkedHashMap = ((C3252b) currentData).f44407a;
        if (!linkedHashMap.containsKey(y02)) {
            DataStoreKey dataStoreKey2 = DataStoreKey.BLOCKLISTED_ATTRIBUTES;
            if (!linkedHashMap.containsKey(za.f.y0(dataStoreKey2.getKey()))) {
                DataStoreKey dataStoreKey3 = DataStoreKey.BLOCKLISTED_PURCHASES;
                if (!linkedHashMap.containsKey(za.f.y0(dataStoreKey3.getKey()))) {
                    try {
                        C3252b c2 = currentData.c();
                        migrateBlocklistedList(sharedPrefs, c2, dataStoreKey);
                        migrateBlocklistedList(sharedPrefs, c2, dataStoreKey2);
                        migrateBlocklistedList(sharedPrefs, c2, dataStoreKey3);
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(12), 7, (Object) null);
                        return c2;
                    } catch (Exception e10) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1479c(13), 4, (Object) null);
                        return currentData;
                    }
                }
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(14), 7, (Object) null);
        return currentData;
    }

    private ServerConfigDataStoreProvider$Companion() {
    }
}
