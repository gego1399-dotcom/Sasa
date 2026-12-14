package com.braze.managers;

import A.B;
import B5.C0192s;
import M5.C0599c;
import Rh.C;
import android.content.Context;
import androidx.room.I;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.managers.k0;
import com.braze.models.FeatureFlag;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.support.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.events.e f24721a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f24722b;

    /* renamed from: c, reason: collision with root package name */
    public final k2 f24723c;

    /* renamed from: d, reason: collision with root package name */
    public final r f24724d;

    /* renamed from: e, reason: collision with root package name */
    public final com.braze.storage.i1 f24725e;

    /* renamed from: f, reason: collision with root package name */
    public List f24726f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f24727g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicInteger f24728h;

    public k0(Context context, String apiKey, String str, com.braze.events.e internalEventPublisher, com.braze.events.e externalEventPublisher, k2 serverConfigStorageProvider, r brazeManager) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(brazeManager, "brazeManager");
        this.f24721a = internalEventPublisher;
        this.f24722b = externalEventPublisher;
        this.f24723c = serverConfigStorageProvider;
        this.f24724d = brazeManager;
        this.f24725e = new com.braze.storage.i1(context, str, apiKey);
        this.f24726f = CollectionsKt.emptyList();
        this.f24727g = new AtomicBoolean(false);
        this.f24728h = new AtomicInteger(0);
        c();
        f();
    }

    public static final String b(String str) {
        return B.m("Not logging a Feature Flag impression for Feature Flag with id ", str, ". The Feature Flag was not part of any matching campaign");
    }

    public static final String g() {
        return "Features flags have moved to disabled. Clearing feature flag data.";
    }

    public final FeatureFlagsUpdatedEvent a(JSONArray featureFlagsData) {
        String str;
        int collectionSizeOrDefault;
        Intrinsics.d(featureFlagsData, "featureFlagsData");
        ArrayList arrayList = new ArrayList();
        al.x n22 = al.m.n2(al.m.e2(CollectionsKt.A(I.U1(0, featureFlagsData.length())), new com.braze.support.k(featureFlagsData)), new l(featureFlagsData));
        Iterator it = n22.f20104a.iterator();
        while (it.hasNext()) {
            FeatureFlag a2 = com.braze.support.m.f25344a.a((JSONObject) n22.f20105b.invoke(it.next()));
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        this.f24726f = arrayList;
        com.braze.storage.i1 i1Var = this.f24725e;
        DataStoreKey dataStoreKey = DataStoreKey.FEATURE_FLAGS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.p0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    str = c5235c.b(arrayList, new C5146e(FeatureFlag.Companion.serializer()));
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = arrayList instanceof Map ? "{}" : "[]";
                }
                i1Var.writeData(dataStoreKey, str);
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.q0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.q(this, 1), 7, (Object) null);
        List list = this.f24726f;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((FeatureFlag) it2.next()).deepcopy$android_sdk_base_release());
        }
        return new FeatureFlagsUpdatedEvent(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public final ArrayList c(String str) {
        ?? r12;
        int collectionSizeOrDefault;
        if (str != null) {
            List list = this.f24726f;
            r12 = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((FeatureFlag) obj).getId(), str)) {
                    r12.add(obj);
                }
            }
        } else {
            r12 = this.f24726f;
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(r12, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = r12.iterator();
        while (it.hasNext()) {
            arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x016c  */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.k0.d(java.lang.String):void");
    }

    public final void e() {
        if (this.f24728h.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.q(this, 0), 7, (Object) null);
            return;
        }
        long nowInSeconds = DateTimeUtils.nowInSeconds();
        Object readData = this.f24725e.readData(DataStoreKey.LAST_REFRESH_IN_SECONDS, 0L);
        Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.Long");
        if (nowInSeconds - ((Long) readData).longValue() >= this.f24723c.m()) {
            this.f24724d.q();
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0192s(this, nowInSeconds, 2), 6, (Object) null);
        ((com.braze.events.d) this.f24721a).b(new com.braze.events.internal.j(), com.braze.events.internal.j.class);
    }

    public final void f() {
        final int i10 = 0;
        ((com.braze.events.d) this.f24721a).c(com.braze.events.internal.r.class, new IEventSubscriber(this) { // from class: M5.p

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f10185b;

            {
                this.f10185b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        k0.a(this.f10185b, (com.braze.events.internal.r) obj);
                        break;
                    case 1:
                        k0.a(this.f10185b, (com.braze.events.internal.q) obj);
                        break;
                    case 2:
                        k0.a(this.f10185b, (com.braze.events.internal.k) obj);
                        break;
                    case 3:
                        k0.a(this.f10185b, (com.braze.events.internal.j) obj);
                        break;
                    default:
                        k0.a(this.f10185b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        ((com.braze.events.d) this.f24721a).c(com.braze.events.internal.q.class, new IEventSubscriber(this) { // from class: M5.p

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f10185b;

            {
                this.f10185b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        k0.a(this.f10185b, (com.braze.events.internal.r) obj);
                        break;
                    case 1:
                        k0.a(this.f10185b, (com.braze.events.internal.q) obj);
                        break;
                    case 2:
                        k0.a(this.f10185b, (com.braze.events.internal.k) obj);
                        break;
                    case 3:
                        k0.a(this.f10185b, (com.braze.events.internal.j) obj);
                        break;
                    default:
                        k0.a(this.f10185b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        ((com.braze.events.d) this.f24721a).c(com.braze.events.internal.k.class, new IEventSubscriber(this) { // from class: M5.p

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f10185b;

            {
                this.f10185b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i12) {
                    case 0:
                        k0.a(this.f10185b, (com.braze.events.internal.r) obj);
                        break;
                    case 1:
                        k0.a(this.f10185b, (com.braze.events.internal.q) obj);
                        break;
                    case 2:
                        k0.a(this.f10185b, (com.braze.events.internal.k) obj);
                        break;
                    case 3:
                        k0.a(this.f10185b, (com.braze.events.internal.j) obj);
                        break;
                    default:
                        k0.a(this.f10185b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i13 = 3;
        ((com.braze.events.d) this.f24721a).c(com.braze.events.internal.j.class, new IEventSubscriber(this) { // from class: M5.p

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f10185b;

            {
                this.f10185b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i13) {
                    case 0:
                        k0.a(this.f10185b, (com.braze.events.internal.r) obj);
                        break;
                    case 1:
                        k0.a(this.f10185b, (com.braze.events.internal.q) obj);
                        break;
                    case 2:
                        k0.a(this.f10185b, (com.braze.events.internal.k) obj);
                        break;
                    case 3:
                        k0.a(this.f10185b, (com.braze.events.internal.j) obj);
                        break;
                    default:
                        k0.a(this.f10185b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i14 = 4;
        ((com.braze.events.d) this.f24721a).c(com.braze.events.internal.d.class, new IEventSubscriber(this) { // from class: M5.p

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f10185b;

            {
                this.f10185b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i14) {
                    case 0:
                        k0.a(this.f10185b, (com.braze.events.internal.r) obj);
                        break;
                    case 1:
                        k0.a(this.f10185b, (com.braze.events.internal.q) obj);
                        break;
                    case 2:
                        k0.a(this.f10185b, (com.braze.events.internal.k) obj);
                        break;
                    case 3:
                        k0.a(this.f10185b, (com.braze.events.internal.j) obj);
                        break;
                    default:
                        k0.a(this.f10185b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
    }

    public final void h() {
        long nowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0599c(nowInSeconds, 4), 6, (Object) null);
        this.f24725e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(nowInSeconds));
    }

    public static final String b(k0 k0Var) {
        return "Added new Feature Flags:" + k0Var.f24726f + " to DataStore.";
    }

    public static final String b() {
        return "Clearing Feature Flags.";
    }

    public final void c() {
        ArrayList arrayList;
        List emptyList;
        com.braze.storage.i1 i1Var = this.f24725e;
        DataStoreKey dataStoreKey = DataStoreKey.FEATURE_FLAGS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.i0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object readData = i1Var.readData(dataStoreKey, "");
                Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                String str = (String) readData;
                if (StringsKt.G1(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.G1(str)) {
                        emptyList = CollectionsKt.emptyList();
                    } else if (Intrinsics.areEqual(StringsKt.g2(str).toString(), "null")) {
                        emptyList = CollectionsKt.emptyList();
                    } else {
                        try {
                            C5235c c5235c = AbstractC5236d.f57785d;
                            c5235c.getClass();
                            emptyList = (List) c5235c.a(str, new C5146e(FeatureFlag.Companion.serializer()));
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                            emptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.I0(emptyList);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.storage.j0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        if (arrayList.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new H5.f(28), 6, (Object) null);
            this.f24726f = CollectionsKt.emptyList();
        } else {
            this.f24726f = arrayList;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new D5.e(2, arrayList), 7, (Object) null);
        }
    }

    public static final String e(String str) {
        return B.m("Stored impression logged for Feature Flag with id:", str, ".");
    }

    public static final void a(k0 k0Var, com.braze.events.internal.d it) {
        Intrinsics.d(it, "it");
        if (!it.f24501a.m || it.f24502b.m) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) k0Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(18), 7, (Object) null);
        k0Var.a();
    }

    public static final void a(k0 k0Var, com.braze.events.internal.r it) {
        Intrinsics.d(it, "it");
        if (it.f24537a instanceof com.braze.requests.i) {
            k0Var.f24728h.incrementAndGet();
        }
    }

    public static final void a(k0 k0Var, com.braze.events.internal.q it) {
        Intrinsics.d(it, "it");
        if (it.f24536a instanceof com.braze.requests.i) {
            k0Var.f24728h.decrementAndGet();
        }
    }

    public static final String a(k0 k0Var, long j10) {
        Object readData = k0Var.f24725e.readData(DataStoreKey.LAST_REFRESH_IN_SECONDS, 0L);
        Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.Long");
        return B.l("Not enough time has passed since last Feature Flags refresh. Not refreshing Feature Flags. ", (((Long) readData).longValue() - j10) + k0Var.f24723c.m(), " seconds remaining until next available flush.");
    }

    public static final String d() {
        return "Did not find stored Feature Flags in DataStore.";
    }

    public static final void a(k0 k0Var, com.braze.events.internal.k it) {
        Intrinsics.d(it, "it");
        k0Var.f24727g.set(true);
        k0Var.h();
    }

    public static final void a(k0 k0Var, com.braze.events.internal.j it) {
        int collectionSizeOrDefault;
        Intrinsics.d(it, "it");
        k0Var.f24727g.set(true);
        if (k0Var.f24727g.get()) {
            List list = k0Var.f24726f;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((FeatureFlag) it2.next()).deepcopy$android_sdk_base_release());
            }
            ((com.braze.events.d) k0Var.f24722b).b(new FeatureFlagsUpdatedEvent(arrayList), FeatureFlagsUpdatedEvent.class);
        }
    }

    public static final String a(k0 k0Var) {
        return C.j(k0Var.f24728h.get(), "Not refreshing Feature Flags since another ", " request is currently in-flight.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0195  */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.k0.a(java.lang.String):void");
    }

    public static final String a(FeatureFlag featureFlag) {
        return B.m("Not logging a Feature Flag impression for Feature Flag with id ", featureFlag.getId(), ". The Feature Flag already had an impression logged in the current session");
    }

    public static final String a(long j10) {
        return B.k(j10, "Updating last Feature Flags refresh time: ");
    }

    public static final String a(List list) {
        return C.j(list.size(), "Loaded ", " Feature Flags from DataStore.");
    }

    public final void a() {
        int collectionSizeOrDefault;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(17), 7, (Object) null);
        this.f24725e.clearData(DataStoreKey.FEATURE_FLAGS);
        this.f24726f = CollectionsKt.emptyList();
        if (this.f24727g.get()) {
            List list = this.f24726f;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
            }
            ((com.braze.events.d) this.f24722b).b(new FeatureFlagsUpdatedEvent(arrayList), FeatureFlagsUpdatedEvent.class);
        }
    }
}
