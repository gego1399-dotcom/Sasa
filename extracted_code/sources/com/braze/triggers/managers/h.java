package com.braze.triggers.managers;

import A.B;
import B5.C0192s;
import Rh.C;
import c6.C1596i;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.r0;
import com.braze.storage.s0;
import com.braze.storage.v2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.managers.h;
import g6.C3359f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.Q;
import wl.V;
import wl.y0;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final v2 f25452a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f25453b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f25454c;

    public h(v2 triggerDataStoreProvider) {
        Intrinsics.d(triggerDataStoreProvider, "triggerDataStoreProvider");
        this.f25452a = triggerDataStoreProvider;
        this.f25453b = a();
        this.f25454c = new LinkedHashMap();
    }

    public static final String b(String str) {
        return B.m("Deleting outdated triggered action id ", str, " from stored re-eligibility list.");
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return B.m("Triggered action id ", ((com.braze.triggers.actions.g) aVar).c(), " no longer eligible due to having been triggered in the past and is only eligible once.");
    }

    public final boolean a(com.braze.triggers.actions.g triggeredAction) {
        Intrinsics.d(triggeredAction, "triggeredAction");
        final com.braze.triggers.config.b bVar = triggeredAction.f25370b.f25399f;
        if (bVar.f25393a == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(triggeredAction, 9), 7, (Object) null);
            return true;
        }
        if (!this.f25453b.containsKey(triggeredAction.f25369a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(triggeredAction, 10), 7, (Object) null);
            return true;
        }
        if (bVar.e()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(triggeredAction, 8), 7, (Object) null);
            return false;
        }
        Long l10 = (Long) this.f25453b.get(triggeredAction.f25369a);
        final long longValue = l10 != null ? l10.longValue() : 0L;
        if (DateTimeUtils.nowInSeconds() + triggeredAction.f25370b.f25397d >= (bVar.d() != null ? r0.intValue() : 0) + longValue) {
            final int i10 = 0;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: g6.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return h.b(longValue, bVar);
                        default:
                            return h.a(longValue, bVar);
                    }
                }
            }, 7, (Object) null);
            return true;
        }
        final int i11 = 1;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: g6.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return h.b(longValue, bVar);
                    default:
                        return h.a(longValue, bVar);
                }
            }
        }, 7, (Object) null);
        return false;
    }

    public final void d(com.braze.triggers.actions.a triggeredAction) {
        String str;
        Intrinsics.d(triggeredAction, "triggeredAction");
        com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) triggeredAction;
        if (gVar.d().e().e()) {
            this.f25453b.remove(gVar.c());
        } else {
            Long l10 = (Long) this.f25454c.get(gVar.c());
            long longValue = l10 != null ? l10.longValue() : 0L;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0192s(gVar, longValue, 4), 7, (Object) null);
            this.f25453b.put(gVar.c(), Long.valueOf(longValue));
        }
        v2 v2Var = this.f25452a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        Map map = this.f25453b;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(map, new Q(y0.f57262a, V.f57177a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            v2Var.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new s0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String b(com.braze.triggers.actions.a aVar) {
        return B.m("Triggered action id ", ((com.braze.triggers.actions.g) aVar).c(), " always eligible via never having been triggered. Returning true for eligibility status");
    }

    public static final String c(String str) {
        return B.m("Retrieving triggered action id ", str, " eligibility information from DataStore.");
    }

    public static final String b(long j10, com.braze.triggers.config.a aVar) {
        return "Trigger action is re-eligible for display since " + (DateTimeUtils.nowInSeconds() - j10) + " seconds have passed since the last time it was triggered (minimum interval: " + ((com.braze.triggers.config.b) aVar).d() + ").";
    }

    public static final String b(com.braze.triggers.actions.a aVar, long j10) {
        return "Resetting re-eligibility for action Id " + ((com.braze.triggers.actions.g) aVar).c() + " to " + j10;
    }

    public static final String b(Map map) {
        return C.j(map.size(), "Retrieved ", " trigger re-eligibility entries from DataStore");
    }

    public static final String a(String str) {
        return B.m("Retaining triggered action ", str, " in re-eligibility list.");
    }

    public static final String b() {
        return "No trigger re-eligibility information found in DataStore";
    }

    public static final String a(Map map) {
        return C.j(map.size(), "Successfully updated re-eligibility map in DataStore with ", " entries");
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return B.m("Triggered action id ", ((com.braze.triggers.actions.g) aVar).c(), " always eligible via configuration. Returning true for eligibility status");
    }

    public static final String a(long j10, com.braze.triggers.config.a aVar) {
        return "Trigger action is not re-eligible for display since only " + (DateTimeUtils.nowInSeconds() - j10) + " seconds have passed since the last time it was triggered (minimum interval: " + ((com.braze.triggers.config.b) aVar).d() + ").";
    }

    public final void a(com.braze.triggers.actions.h triggeredAction, long j10) {
        String str;
        Intrinsics.d(triggeredAction, "triggeredAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3359f(triggeredAction, j10, 1), 7, (Object) null);
        LinkedHashMap linkedHashMap = this.f25454c;
        String c2 = triggeredAction.c();
        Long l10 = (Long) this.f25453b.get(triggeredAction.c());
        linkedHashMap.put(c2, Long.valueOf(l10 != null ? l10.longValue() : 0L));
        this.f25453b.put(triggeredAction.c(), Long.valueOf(j10));
        v2 v2Var = this.f25452a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        Map map = this.f25453b;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(map, new Q(y0.f57262a, V.f57177a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(map instanceof Map) && (map instanceof List)) ? "[]" : "{}";
            }
            v2Var.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new s0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j10) {
        return "Updating re-eligibility for action Id " + ((com.braze.triggers.actions.g) aVar).c() + " to time " + j10 + ".";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x015b  */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map a() {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.triggers.managers.h.a():java.util.Map");
    }

    public final void a(List triggeredActions) {
        int collectionSizeOrDefault;
        String str;
        h hVar = this;
        Intrinsics.d(triggeredActions, "triggeredActions");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(triggeredActions, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = triggeredActions.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next())).c());
        }
        Map map = hVar.f25453b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            boolean contains = arrayList.contains(str2);
            if (contains) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1596i(str2, 15), 7, (Object) null);
                hVar = this;
            } else {
                hVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1596i(str2, 16), 7, (Object) null);
            }
            if (contains) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        v2 v2Var = hVar.f25452a;
        DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS_IMPRESSION_MAP;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new r0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    str = c5235c.b(linkedHashMap, new Q(y0.f57262a, V.f57177a));
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = "{}";
                }
                v2Var.writeData(dataStoreKey, str);
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new s0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) hVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.e(linkedHashMap, 5), 7, (Object) null);
    }
}
