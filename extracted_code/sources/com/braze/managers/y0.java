package com.braze.managers;

import B5.C0197x;
import B5.W;
import Rh.C;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.k2;
import com.braze.storage.x1;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import wl.Q;
import wl.V;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final k2 f24805a;

    /* renamed from: b, reason: collision with root package name */
    public final x1 f24806b;

    public y0(Context context, String apiKey, String str, com.braze.events.d internalEventPublisher, k2 serverConfigStorageProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        this.f24805a = serverConfigStorageProvider;
        this.f24806b = new x1(context, str, apiKey);
        internalEventPublisher.c(com.braze.events.internal.p.class, new C5.e(3, this));
        c();
    }

    public static final void a(y0 y0Var, com.braze.events.internal.p it) {
        Intrinsics.d(it, "it");
        y0Var.f24806b.writeData(DataStoreKey.PUSH_MAX_LAST_UPDATE, Long.valueOf(it.f24535a));
    }

    public static final String b(String str) {
        return C.p("Adding push campaign to storage with uid ", str);
    }

    public final void c() {
        int collectionSizeOrDefault;
        String str;
        long nowInSeconds = DateTimeUtils.nowInSeconds() - TimeUnit.DAYS.toSeconds(45L);
        List a2 = a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : a2) {
            if (((w0) obj).b() >= nowInSeconds) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != a2.size()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0197x(5, a2, arrayList), 7, (Object) null);
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
            if (l10 < 16) {
                l10 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                w0 w0Var = (w0) it.next();
                Pair pair = new Pair(w0Var.a(), Long.valueOf(w0Var.b()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            if (linkedHashMap.isEmpty()) {
                this.f24806b.clearData(DataStoreKey.PUSH_MAX_CAMPAIGNS);
                return;
            }
            x1 x1Var = this.f24806b;
            DataStoreKey dataStoreKey = DataStoreKey.PUSH_MAX_CAMPAIGNS;
            if (dataStoreKey.getType() != DataStoreValueType.MAP) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.r0(dataStoreKey), 12, (Object) null);
                return;
            }
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    str = c5235c.b(linkedHashMap, new Q(wl.y0.f57262a, V.f57177a));
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = "{}";
                }
                x1Var.writeData(dataStoreKey, str);
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.s0(dataStoreKey), 8, (Object) null);
            }
        }
    }

    public final void a(String pushCampaign) {
        Intrinsics.d(pushCampaign, "pushCampaign");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.m(pushCampaign, 14), 7, (Object) null);
        if (StringsKt.G1(pushCampaign)) {
            return;
        }
        a(pushCampaign, DateTimeUtils.nowInSeconds());
    }

    public static final String a(List list, List list2) {
        return C.j(list.size() - list2.size(), "Pruning ", " expired campaigns");
    }

    public static final String b(String str, long j10) {
        return "Adding push campaign to storage with uid " + str + " and time " + j10;
    }

    public static final String b() {
        return "Error reading push max campaign data from DataStore.";
    }

    public final void a(String pushCampaign, long j10) {
        int collectionSizeOrDefault;
        String str;
        Intrinsics.d(pushCampaign, "pushCampaign");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new W(1, j10, pushCampaign), 7, (Object) null);
        List<w0> a2 = a();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        for (w0 w0Var : a2) {
            Pair pair = new Pair(w0Var.a(), Long.valueOf(w0Var.b()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap A9 = kotlin.collections.y.A(linkedHashMap);
        A9.put(pushCampaign, Long.valueOf(j10));
        x1 x1Var = this.f24806b;
        DataStoreKey dataStoreKey = DataStoreKey.PUSH_MAX_CAMPAIGNS;
        if (dataStoreKey.getType() != DataStoreValueType.MAP) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.r0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(A9, new Q(wl.y0.f57262a, V.f57177a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = "{}";
            }
            x1Var.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.s0(dataStoreKey), 8, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x016f A[Catch: Exception -> 0x002a, LOOP:0: B:6:0x0169->B:8:0x016f, LOOP_END, TRY_LEAVE, TryCatch #3 {Exception -> 0x002a, blocks: (B:2:0x0000, B:4:0x000c, B:5:0x0158, B:6:0x0169, B:8:0x016f, B:62:0x013d, B:14:0x002e, B:16:0x0042, B:17:0x004d, B:20:0x0059, B:53:0x0123, B:59:0x0134), top: B:1:0x0000, inners: #4 }] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List a() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.y0.a():java.util.List");
    }
}
