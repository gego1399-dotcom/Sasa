package com.braze.dispatch;

import C5.o;
import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.enums.DeviceKey;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.managers.j1;
import com.braze.managers.n0;
import com.braze.managers.r0;
import com.braze.managers.x;
import com.braze.managers.y;
import com.braze.models.k;
import com.braze.models.outgoing.l;
import com.braze.models.q;
import com.braze.requests.n;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.f2;
import com.braze.storage.h2;
import com.braze.storage.i0;
import com.braze.storage.j0;
import com.braze.storage.p;
import com.braze.storage.w0;
import com.braze.storage.w2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import wl.C5146e;
import wl.y0;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final g f24407d = new g();

    /* renamed from: a, reason: collision with root package name */
    public final j1 f24408a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f24409b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f24410c;

    public h(j1 udm) {
        Intrinsics.d(udm, "udm");
        this.f24408a = udm;
        this.f24409b = new ConcurrentHashMap();
        this.f24410c = new ConcurrentHashMap();
        udm.n.c(com.braze.events.internal.dispatchmanager.c.class, new C5.e(1, this));
    }

    public static final void a(h hVar, com.braze.events.internal.dispatchmanager.c cVar) {
        Intrinsics.d(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.f24510a;
        List<k> events = cVar.f24511b;
        q qVar = cVar.f24512c;
        int ordinal = bVar.ordinal();
        if (ordinal == 0) {
            hVar.getClass();
            Intrinsics.d(events, "events");
            for (k kVar : events) {
                hVar.f24410c.putIfAbsent(((com.braze.models.outgoing.event.b) kVar).f24854d, kVar);
            }
            return;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                return;
            }
            hVar.a(qVar);
        } else {
            hVar.getClass();
            Intrinsics.d(events, "events");
            for (k kVar2 : events) {
                hVar.f24409b.putIfAbsent(((com.braze.models.outgoing.event.b) kVar2).f24854d, kVar2);
            }
        }
    }

    public static final String b() {
        return "Push permissions were granted, but blocking automatic opt-in";
    }

    public static final String c() {
        return "Push permissions were granted, setting user push notifications to opt-in";
    }

    public static final String d() {
        return "Flushing pending events to dispatcher map";
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        com.braze.support.BrazeLogger.brazelog$default(r4, (java.lang.Object) r12, com.braze.support.BrazeLogger.Priority.f25327I, (java.lang.Throwable) null, false, (kotlin.jvm.functions.Function0) new H5.f(1), 6, (java.lang.Object) null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.braze.models.b e() {
        /*
            r12 = this;
            monitor-enter(r12)
            java.util.concurrent.ConcurrentHashMap r0 = r12.f24409b     // Catch: java.lang.Throwable -> L58
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L58
            java.lang.String r1 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)     // Catch: java.lang.Throwable -> L58
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L58
            r1.<init>()     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L58
        L15:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L58
            java.lang.String r4 = "next(...)"
            kotlin.jvm.internal.Intrinsics.c(r3, r4)     // Catch: java.lang.Throwable -> L58
            com.braze.models.k r3 = (com.braze.models.k) r3     // Catch: java.lang.Throwable -> L58
            r1.add(r3)     // Catch: java.lang.Throwable -> L58
            r0.remove(r3)     // Catch: java.lang.Throwable -> L58
            com.braze.support.BrazeLogger r4 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L58
            H5.g r9 = new H5.g     // Catch: java.lang.Throwable -> L58
            r5 = 0
            r9.<init>(r3, r5)     // Catch: java.lang.Throwable -> L58
            r10 = 7
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r5 = r12
            com.braze.support.BrazeLogger.brazelog$default(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L56
            int r3 = r1.size()     // Catch: java.lang.Throwable -> L58
            r5 = 32
            if (r3 < r5) goto L5b
            com.braze.support.BrazeLogger$Priority r6 = com.braze.support.BrazeLogger.Priority.f25327I     // Catch: java.lang.Throwable -> L58
            H5.f r9 = new H5.f     // Catch: java.lang.Throwable -> L58
            r0 = 1
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L58
            r10 = 6
            r11 = 0
            r7 = 0
            r8 = 0
            r5 = r12
            com.braze.support.BrazeLogger.brazelog$default(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L56
            goto L5e
        L56:
            r0 = move-exception
            goto L65
        L58:
            r0 = move-exception
            r5 = r12
            goto L65
        L5b:
            r5 = r12
            goto L15
        L5d:
            r5 = r12
        L5e:
            com.braze.models.b r0 = new com.braze.models.b     // Catch: java.lang.Throwable -> L56
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r12)
            return r0
        L65:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L56
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.dispatch.h.e():com.braze.models.b");
    }

    public final r0 f() {
        return this.f24408a;
    }

    public final void a(com.braze.requests.f dataSyncRequest) {
        ArrayList arrayList;
        List emptyList;
        String jsonKey;
        Intrinsics.d(dataSyncRequest, "dataSyncRequest");
        j1 j1Var = this.f24408a;
        dataSyncRequest.f25010o = ((x) j1Var.f24701e).f24799c;
        dataSyncRequest.f25008k = j1Var.f24698b.getSdkFlavor();
        dataSyncRequest.f25011p = ((x) this.f24408a.f24701e).c();
        j1 j1Var2 = this.f24408a;
        n0 n0Var = j1Var2.f24701e;
        w0 w0Var = j1Var2.m;
        if (w0Var != null) {
            x xVar = (x) n0Var;
            xVar.getClass();
            w0Var.f25301e = xVar.b();
            com.braze.models.outgoing.h hVar = (com.braze.models.outgoing.h) w0Var.a();
            dataSyncRequest.f24991h = hVar;
            if (hVar != null && hVar.f24872l) {
                if (this.f24408a.f24698b.getShouldOptInWhenPushAuthorized()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new o(29), 6, (Object) null);
                    w2 d7 = this.f24408a.d();
                    NotificationSubscriptionType notificationSubscriptionType = NotificationSubscriptionType.OPTED_IN;
                    synchronized (d7) {
                        if (notificationSubscriptionType != null) {
                            try {
                                jsonKey = notificationSubscriptionType.getJsonKey();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } else {
                            jsonKey = null;
                        }
                        d7.c("push_subscribe", jsonKey);
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new H5.f(0), 6, (Object) null);
                }
            }
            if (hVar != null && hVar.getJsonKey().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey())) {
                this.f24408a.d().j();
            }
            dataSyncRequest.f25009l = (l) this.f24408a.d().a();
            com.braze.models.b e10 = e();
            dataSyncRequest.m = e10;
            LinkedHashSet linkedHashSet = e10.f24812a;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (((com.braze.models.outgoing.event.b) ((k) it.next())).f24851a == com.braze.enums.d.f24445y) {
                    j1 j1Var3 = this.f24408a;
                    f2 f2Var = j1Var3.f24717x;
                    EnumSet<BrazeSdkMetadata> newSdkMetadata = j1Var3.f24698b.getSdkMetadata();
                    f2Var.getClass();
                    Intrinsics.d(newSdkMetadata, "newSdkMetadata");
                    h2 h2Var = f2Var.f25179a;
                    DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                    if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey), 12, (Object) null);
                        arrayList = new ArrayList();
                    } else {
                        try {
                            Object readData = h2Var.readData(dataStoreKey, "");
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
                                        emptyList = (List) c5235c.a(str, new C5146e(y0.f57262a));
                                    } catch (Exception e11) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                                        emptyList = CollectionsKt.emptyList();
                                    }
                                }
                                arrayList = CollectionsKt.I0(emptyList);
                            }
                        } catch (Exception e12) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new j0(dataStoreKey), 8, (Object) null);
                            arrayList = new ArrayList();
                        }
                    }
                    dataSyncRequest.n = Intrinsics.areEqual(j.a(newSdkMetadata), CollectionsKt.K0(arrayList)) ? null : newSdkMetadata;
                    return;
                }
            }
            return;
        }
        Intrinsics.k("deviceCache");
        throw null;
    }

    public static final String a(k kVar) {
        com.braze.models.outgoing.event.b bVar = (com.braze.models.outgoing.event.b) kVar;
        return "Event dispatched: " + bVar.getJsonKey() + " with uid: " + bVar.e();
    }

    public static final String a() {
        return "Max number of events per dispatch reached: 32 . No more events will be included in this dispatch";
    }

    public final void a(q qVar) {
        if (qVar != null) {
            ConcurrentHashMap concurrentHashMap = this.f24410c;
            if (!concurrentHashMap.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(3), 7, (Object) null);
                Collection values = concurrentHashMap.values();
                Intrinsics.c(values, "<get-values>(...)");
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    ((com.braze.models.outgoing.event.b) ((k) it.next())).a(qVar);
                }
                this.f24409b.putAll(concurrentHashMap);
                Set keySet = concurrentHashMap.keySet();
                Intrinsics.c(keySet, "<get-keys>(...)");
                Iterator it2 = keySet.iterator();
                while (it2.hasNext()) {
                    this.f24410c.remove((String) it2.next());
                }
            }
        }
    }

    public final n a(n brazeRequest) {
        Intrinsics.d(brazeRequest, "brazeRequest");
        g gVar = f24407d;
        j1 j1Var = this.f24408a;
        gVar.a(j1Var.f24698b, j1Var.f24715v, brazeRequest, ((y) j1Var.f24699c).a());
        if (brazeRequest instanceof com.braze.requests.f) {
            a((com.braze.requests.f) brazeRequest);
            return brazeRequest;
        }
        if (brazeRequest instanceof com.braze.requests.q) {
            ((com.braze.requests.q) brazeRequest).f24991h = ((x) this.f24408a.f24701e).b();
            return brazeRequest;
        }
        if (brazeRequest instanceof com.braze.requests.e) {
            p pVar = this.f24408a.f24693D;
            com.braze.requests.e eVar = (com.braze.requests.e) brazeRequest;
            eVar.f25004j = pVar.f25241d;
            eVar.f25005k = pVar.f25242e;
        }
        return brazeRequest;
    }
}
