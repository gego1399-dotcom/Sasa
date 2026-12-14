package com.braze.managers;

import A.B;
import B.C0132e;
import B.I;
import B5.C0179e;
import B5.C0182h;
import B5.Z;
import Fi.J;
import M5.C0599c;
import M5.l;
import Rh.C;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.BannersUpdatedEvent;
import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.IEventSubscriber;
import com.braze.models.Banner;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import dl.InterfaceC3061p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: j, reason: collision with root package name */
    public static InterfaceC3061p0 f24679j;

    /* renamed from: a, reason: collision with root package name */
    public final String f24682a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f24683b;

    /* renamed from: c, reason: collision with root package name */
    public final k2 f24684c;

    /* renamed from: d, reason: collision with root package name */
    public final r f24685d;

    /* renamed from: e, reason: collision with root package name */
    public final com.braze.storage.e f24686e;

    /* renamed from: f, reason: collision with root package name */
    public List f24687f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicInteger f24688g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f24677h = new g();

    /* renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f24678i = new LinkedHashMap();

    /* renamed from: k, reason: collision with root package name */
    public static final ReentrantLock f24680k = new ReentrantLock();

    /* renamed from: l, reason: collision with root package name */
    public static final ArrayList f24681l = new ArrayList();
    public static final ReentrantLock m = new ReentrantLock();
    public static final ArrayList n = new ArrayList();

    public j(Context context, String apiKey, String str, com.braze.events.e internalEventPublisher, com.braze.events.e externalEventPublisher, k2 serverConfigStorageProvider, r brazeManager) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(brazeManager, "brazeManager");
        this.f24682a = str;
        this.f24683b = externalEventPublisher;
        this.f24684c = serverConfigStorageProvider;
        this.f24685d = brazeManager;
        this.f24686e = new com.braze.storage.e(context, str, apiKey);
        this.f24687f = CollectionsKt.emptyList();
        final int i10 = 0;
        this.f24688g = new AtomicInteger(0);
        e();
        com.braze.events.d dVar = (com.braze.events.d) internalEventPublisher;
        dVar.c(com.braze.events.internal.q.class, new IEventSubscriber(this) { // from class: M5.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.j f10175b;

            {
                this.f10175b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.q) obj);
                        break;
                    case 1:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.c) obj);
                        break;
                    case 2:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.b) obj);
                        break;
                    case 3:
                        com.braze.managers.j.a(this.f10175b, (BrazeUserChangeEvent) obj);
                        break;
                    default:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        dVar.c(com.braze.events.internal.c.class, new IEventSubscriber(this) { // from class: M5.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.j f10175b;

            {
                this.f10175b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.q) obj);
                        break;
                    case 1:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.c) obj);
                        break;
                    case 2:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.b) obj);
                        break;
                    case 3:
                        com.braze.managers.j.a(this.f10175b, (BrazeUserChangeEvent) obj);
                        break;
                    default:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        dVar.c(com.braze.events.internal.b.class, new IEventSubscriber(this) { // from class: M5.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.j f10175b;

            {
                this.f10175b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i12) {
                    case 0:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.q) obj);
                        break;
                    case 1:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.c) obj);
                        break;
                    case 2:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.b) obj);
                        break;
                    case 3:
                        com.braze.managers.j.a(this.f10175b, (BrazeUserChangeEvent) obj);
                        break;
                    default:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i13 = 3;
        dVar.d(BrazeUserChangeEvent.class, new IEventSubscriber(this) { // from class: M5.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.j f10175b;

            {
                this.f10175b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i13) {
                    case 0:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.q) obj);
                        break;
                    case 1:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.c) obj);
                        break;
                    case 2:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.b) obj);
                        break;
                    case 3:
                        com.braze.managers.j.a(this.f10175b, (BrazeUserChangeEvent) obj);
                        break;
                    default:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
        final int i14 = 4;
        dVar.c(com.braze.events.internal.d.class, new IEventSubscriber(this) { // from class: M5.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.j f10175b;

            {
                this.f10175b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i14) {
                    case 0:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.q) obj);
                        break;
                    case 1:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.c) obj);
                        break;
                    case 2:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.b) obj);
                        break;
                    case 3:
                        com.braze.managers.j.a(this.f10175b, (BrazeUserChangeEvent) obj);
                        break;
                    default:
                        com.braze.managers.j.a(this.f10175b, (com.braze.events.internal.d) obj);
                        break;
                }
            }
        });
    }

    public static final void a(j jVar, com.braze.events.internal.d it) {
        Intrinsics.d(it, "it");
        if (!it.f24501a.f24930F || it.f24502b.f24930F) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(13), 7, (Object) null);
        jVar.getClass();
        jVar.f24687f = CollectionsKt.emptyList();
        jVar.f24686e.clearData(DataStoreKey.BANNERS);
        jVar.j();
    }

    public static final String b(BrazeUserChangeEvent brazeUserChangeEvent) {
        return B.m("Done updating banners because of user change to ", brazeUserChangeEvent.getCurrentUserId(), ".");
    }

    public static final String c() {
        return "Refreshing Banners on forced internal refresh.";
    }

    public static final String d() {
        return "Banners have moved to disabled. Clearing banners data.";
    }

    public static final String e(String str) {
        return B.m("Not logging a Banner click for Banner with placement id ", str, ". The Banner was not present in cache.");
    }

    public static final String g(String str) {
        return B.m("Not logging a Banner impression for Banner with placement id ", str, ". The Banner was not present in cache.");
    }

    public static final String h(String str) {
        return B.m("Logging impression for Banner with placement id ", str, ".");
    }

    public static final String i() {
        return "Resetting BannersManager for new session.";
    }

    public static final String k() {
        return "View is not an IBannerView. Cannot update banner data.";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0389 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.j.f(java.lang.String):boolean");
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ReentrantLock reentrantLock = f24680k;
        reentrantLock.lock();
        try {
            List<d> G02 = CollectionsKt.G0(f24681l);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            for (final d dVar : G02) {
                try {
                    KeyEvent.Callback callback = (View) dVar.f24635b.get();
                    if (callback == null) {
                        arrayList.add(dVar);
                        final int i10 = 0;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: M5.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i10) {
                                    case 0:
                                        return com.braze.managers.j.a(dVar);
                                    default:
                                        return com.braze.managers.j.b(dVar);
                                }
                            }
                        }, 7, (Object) null);
                    } else if (callback instanceof IBannerView) {
                        ((IBannerView) callback).initBanner(dVar.f24634a);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new H5.f(25), 6, (Object) null);
                        arrayList.add(dVar);
                    }
                } catch (Exception e10) {
                    final int i11 = 1;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, new Function0() { // from class: M5.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i11) {
                                case 0:
                                    return com.braze.managers.j.a(dVar);
                                default:
                                    return com.braze.managers.j.b(dVar);
                            }
                        }
                    }, 4, (Object) null);
                    arrayList.add(dVar);
                }
            }
            f24680k.lock();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f24681l.remove((d) it.next());
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void l() {
        long nowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0599c(nowInSeconds, 3), 6, (Object) null);
        this.f24686e.writeData(DataStoreKey.LAST_REFRESH_IN_SECONDS, Long.valueOf(nowInSeconds));
    }

    public static final String c(String str) {
        return B.m("Banner with placement id ", str, " not found in cache. Returning null for this Banner.");
    }

    public static final String d(String str) {
        return C.p("Encountered unexpected exception while parsing stored banner: ", str);
    }

    public static final String b() {
        return "Cached Banners placement IDs are empty. Not refreshing Banners on forced internal call.";
    }

    public static final String g() {
        return "Received blank serialized Banner string from DataStore. Not parsing.";
    }

    public final void e() {
        ArrayList<String> arrayList;
        List emptyList;
        com.braze.storage.e eVar = this.f24686e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.i0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object readData = eVar.readData(dataStoreKey, "");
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
                            emptyList = (List) c5235c.a(str, new C5146e(wl.y0.f57262a));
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
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.f(26), 7, (Object) null);
            this.f24687f = CollectionsKt.emptyList();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : arrayList) {
            try {
                if (StringsKt.G1(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new H5.f(27), 6, (Object) null);
                } else {
                    Banner a2 = Banner.Companion.a(new JSONObject(str2));
                    if (a2 != null) {
                        arrayList2.add(a2);
                    }
                }
            } catch (Exception e12) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new C0182h(str2, 10), 4, (Object) null);
            }
        }
        this.f24687f = arrayList2;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new D5.e(1, arrayList2), 7, (Object) null);
    }

    public final void h() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.h(16), 6, (Object) null);
        this.f24686e.clearData(DataStoreKey.BANNERS_IMPRESSION_MAP);
        g.a();
    }

    public static final String c(Banner banner) {
        return "Error converting Banner to JSON: " + banner;
    }

    public final boolean b(List ids) {
        String str;
        Object obj;
        Intrinsics.d(ids, "ids");
        if (this.f24688g.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I(19, this), 7, (Object) null);
            return false;
        }
        if (ids.size() > this.f24684c.p()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0132e(16, this, ids), 7, (Object) null);
        }
        this.f24688g.incrementAndGet();
        List<String> ids2 = CollectionsKt.z0(ids, this.f24684c.p());
        Intrinsics.d(ids2, "ids");
        ArrayList arrayList = new ArrayList();
        for (String str2 : ids2) {
            Iterator it = this.f24687f.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((Banner) obj).getPlacementId(), str2)) {
                    break;
                }
            }
            Banner banner = (Banner) obj;
            if (banner != null) {
                str = banner.getTrackingId();
            }
            arrayList.add(new Pair(str2, str));
        }
        this.f24685d.a(arrayList);
        return true;
    }

    public static final void a(j jVar, com.braze.events.internal.q it) {
        Intrinsics.d(it, "it");
        if (it.f24536a instanceof com.braze.requests.a) {
            jVar.f24688g.decrementAndGet();
        }
    }

    public static final String c(List list) {
        return C.j(list.size(), "Added ", " new Banners to DataStore.");
    }

    public static final void a(j jVar, com.braze.events.internal.c it) {
        Intrinsics.d(it, "it");
        jVar.l();
    }

    public static final void a(j jVar, com.braze.events.internal.b it) {
        Intrinsics.d(it, "it");
        ((com.braze.events.d) jVar.f24683b).b(it, com.braze.events.internal.b.class);
    }

    public static final void a(j jVar, BrazeUserChangeEvent it) {
        Intrinsics.d(it, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.o(it, 0), 7, (Object) null);
        jVar.j();
        BrazeLogger.brazelog$default(brazeLogger, (Object) jVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.o(it, 1), 7, (Object) null);
    }

    public static final String a(BrazeUserChangeEvent brazeUserChangeEvent) {
        return B.m("Updating banners because of user change to ", brazeUserChangeEvent.getCurrentUserId(), ".");
    }

    public static final String b(String str) {
        return B.m("Returning test Banner with placement id ", str, ".");
    }

    public final void a() {
        ReentrantLock reentrantLock = m;
        reentrantLock.lock();
        try {
            ArrayList I02 = CollectionsKt.I0(n);
            reentrantLock.unlock();
            if (I02.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(14), 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(15), 7, (Object) null);
                b(I02);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String b(Banner banner) {
        return "Not logging a Banner impression for Banner " + banner + ". The Banner already had an impression logged in the current session";
    }

    public static final String b(String str, String str2) {
        return B.o("Logging click for Banner with placement id ", str, " with buttonID of ", str2, ".");
    }

    public static final String a(j jVar) {
        return C.j(jVar.f24688g.get(), "Not refreshing Banners since another ", " request is currently in-flight.");
    }

    public static final String a(j jVar, List list) {
        int p10 = jVar.f24684c.p();
        int size = list.size();
        List z02 = CollectionsKt.z0(list, jVar.f24684c.p());
        List subList = list.subList(jVar.f24684c.p(), list.size());
        StringBuilder k10 = j0.f.k(p10, size, "The number of Banner placements requested exceeds the maximum allowed by the server. The server allows a maximum of ", " placements, but ", " were requested. Truncating request to fit.\nPlacements that will be requested: ");
        k10.append(z02);
        k10.append("\nTruncated placements not requested: ");
        k10.append(subList);
        return k10.toString();
    }

    public static final String b(d dVar) {
        return B.m("Error checking banner visibility for ", dVar.a(), ".Removing banner from visibility monitoring.");
    }

    public final Banner a(String id2) {
        Object obj;
        Intrinsics.d(id2, "id");
        Banner banner = (Banner) f24678i.get(id2);
        if (banner != null) {
            if (banner.isExpired()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new l(banner, 0), 6, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new Z(id2, 28), 6, (Object) null);
                banner.setUserId(this.f24682a);
                return banner;
            }
        }
        Iterator it = this.f24687f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Banner) obj).getPlacementId(), id2)) {
                break;
            }
        }
        Banner banner2 = (Banner) obj;
        if (banner2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new Z(id2, 29), 6, (Object) null);
            return null;
        }
        if (banner2.isExpired()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0132e(17, id2, banner2), 6, (Object) null);
            return null;
        }
        banner2.setUserId(this.f24682a);
        return banner2;
    }

    public static final String a(Banner banner) {
        return "Found test banner, but it is expired. Attempting to find non-test banner. " + banner;
    }

    public static final String a(String str, Banner banner) {
        return "Banner with placement id " + str + " has expired. Returning null for this Banner " + banner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    public final void a(String id2, String str) {
        Banner banner;
        Intrinsics.d(id2, "id");
        Banner banner2 = (Banner) f24678i.get(id2);
        if (banner2 == null) {
            Iterator it = this.f24687f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    banner = 0;
                    break;
                } else {
                    banner = it.next();
                    if (Intrinsics.areEqual(id2, ((Banner) banner).getPlacementId())) {
                        break;
                    }
                }
            }
            banner2 = banner;
        }
        if (banner2 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new M5.m(id2, 0), 6, (Object) null);
            return;
        }
        String trackingId = banner2.getTrackingId();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0179e(id2, str, 11), 7, (Object) null);
        com.braze.models.k c2 = com.braze.models.outgoing.event.b.f24849g.c(trackingId, str);
        if (c2 != null) {
            this.f24685d.a(c2);
        }
    }

    public final BannersUpdatedEvent a(JSONObject bannerData) {
        String str;
        int collectionSizeOrDefault;
        String str2;
        Intrinsics.d(bannerData, "bannerData");
        Banner.Companion.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = bannerData.keys();
        Intrinsics.c(keys, "keys(...)");
        while (keys.hasNext()) {
            Banner a2 = Banner.Companion.a(bannerData.optJSONObject(keys.next()));
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        ArrayList<Banner> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Banner) next).getIsTestSend()) {
                arrayList2.add(next);
            } else {
                arrayList3.add(next);
            }
        }
        for (Banner banner : arrayList2) {
            f24678i.put(banner.getPlacementId(), banner);
        }
        this.f24687f = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!((Banner) obj).isExpired()) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            Banner banner2 = (Banner) it2.next();
            try {
                str2 = banner2.getJsonKey().toString();
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new l(banner2, 1), 4, (Object) null);
                str2 = null;
            }
            if (str2 != null) {
                arrayList5.add(str2);
            }
        }
        com.braze.storage.e eVar = this.f24686e;
        DataStoreKey dataStoreKey = DataStoreKey.BANNERS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new com.braze.storage.p0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    str = c5235c.b(arrayList5, new C5146e(wl.y0.f57262a));
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = arrayList5 instanceof Map ? "{}" : "[]";
                }
                eVar.writeData(dataStoreKey, str);
            } catch (Exception e12) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new com.braze.storage.q0(dataStoreKey), 8, (Object) null);
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J(2, arrayList5), 7, (Object) null);
        j();
        List list = this.f24687f;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList6 = new ArrayList(collectionSizeOrDefault);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((Banner) it3.next()).deepcopy$android_sdk_base_release());
        }
        return new BannersUpdatedEvent(arrayList6);
    }

    public static final String f() {
        return "Did not find stored Banners in DataStore.";
    }

    public static final String a(long j10) {
        return B.k(j10, "Updating last Banners refresh time: ");
    }

    public static final String a(List list) {
        return C.j(list.size(), "Loaded ", " banners from DataStore.");
    }

    public static final String a(d dVar) {
        return B.m("Banner ", dVar.a(), " removed because view is null");
    }
}
