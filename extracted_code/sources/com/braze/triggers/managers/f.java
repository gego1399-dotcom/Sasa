package com.braze.triggers.managers;

import A.B;
import B5.Y;
import M5.C0599c;
import Rh.C;
import android.content.Context;
import c6.C1595h;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.events.internal.c0;
import com.braze.managers.r;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.i0;
import com.braze.storage.j0;
import com.braze.storage.p0;
import com.braze.storage.q0;
import com.braze.storage.v2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.triggers.events.i;
import d6.C2868a;
import g6.C3357d;
import g6.C3358e;
import g6.C3359f;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.l;
import org.json.JSONObject;
import wl.C5146e;
import wl.y0;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: p, reason: collision with root package name */
    public static final c f25436p = new c();

    /* renamed from: q, reason: collision with root package name */
    public static final long f25437q = TimeUnit.SECONDS.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    public final Context f25438a;

    /* renamed from: b, reason: collision with root package name */
    public final r f25439b;

    /* renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f25440c;

    /* renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f25441d;

    /* renamed from: e, reason: collision with root package name */
    public final long f25442e;

    /* renamed from: f, reason: collision with root package name */
    public final v2 f25443f;

    /* renamed from: g, reason: collision with root package name */
    public final b f25444g;

    /* renamed from: h, reason: collision with root package name */
    public final h f25445h;

    /* renamed from: i, reason: collision with root package name */
    public final Queue f25446i;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f25447j;

    /* renamed from: k, reason: collision with root package name */
    public long f25448k;

    /* renamed from: l, reason: collision with root package name */
    public volatile long f25449l;
    public final ReentrantLock m;
    public final ReentrantLock n;

    /* renamed from: o, reason: collision with root package name */
    public final com.braze.requests.framework.g f25450o;

    public f(Context context, r brazeManager, com.braze.events.e internalEventPublisher, com.braze.events.e externalEventPublisher, BrazeConfigurationProvider configurationProvider, String str, String apiKey, com.braze.requests.framework.g requestFramework) {
        Intrinsics.d(context, "context");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(configurationProvider, "configurationProvider");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(requestFramework, "requestFramework");
        this.m = new ReentrantLock();
        this.n = new ReentrantLock();
        this.f25438a = context.getApplicationContext();
        this.f25439b = brazeManager;
        this.f25440c = internalEventPublisher;
        this.f25441d = externalEventPublisher;
        this.f25442e = configurationProvider.getTriggerActionMinimumTimeIntervalInSeconds();
        v2 v2Var = new v2(context, str, apiKey);
        this.f25443f = v2Var;
        this.f25444g = new b(context, apiKey);
        this.f25445h = new h(v2Var);
        this.f25447j = g();
        this.f25446i = new ArrayDeque();
        this.f25450o = requestFramework;
        l();
    }

    public static final String a(long j10) {
        return B.k(j10, "TriggerManager lastDisplayTimeSeconds updated to ");
    }

    public static final String c(List list) {
        return C.j(list.size(), "Successfully saved ", " triggered actions to DataStore");
    }

    public static final String d(com.braze.triggers.actions.a aVar) {
        return B.m("Registering triggered action id ", ((com.braze.triggers.actions.g) aVar).c(), " ");
    }

    public static final String e() {
        return "Test triggered actions found, triggering test event.";
    }

    public static final String f() {
        return "No test triggered actions found.";
    }

    public static final String g(com.braze.triggers.actions.a aVar) {
        return C.p("Fallback trigger has expired. Trigger id: ", ((com.braze.triggers.actions.g) aVar).c());
    }

    public static final String h() {
        return "No triggered actions found in DataStore";
    }

    public static final String i() {
        return "Skipping blank triggered action string from DataStore";
    }

    public static final String j() {
        return "Triggered action has no trigger metadata and cannot fallback. Doing nothing.";
    }

    public static final String k() {
        return "Triggered action has no fallback action to perform. Doing nothing.";
    }

    public static final String m() {
        return "Subscribing to trigger dispatch events.";
    }

    public static final String n() {
        return "Executing pending events after trigger dispatch completed.";
    }

    public final void b(long j10) {
        this.f25448k = this.f25449l;
        this.f25449l = j10;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(j10, 11), 7, (Object) null);
    }

    public final void l() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.di.a(10), 6, (Object) null);
        ((com.braze.events.d) this.f25440c).c(c0.class, new C5.e(4, this));
    }

    public static final String e(com.braze.triggers.events.b bVar) {
        return B.m("Failed to match triggered action for incoming <", bVar.a(), ">.");
    }

    public static final String f(com.braze.triggers.actions.a aVar) {
        return B.m("Trigger manager received failed triggered action with id: <", ((com.braze.triggers.actions.g) aVar).c(), ">. Will attempt to perform fallback triggered actions, if present.");
    }

    public static final String b(List list) {
        return C.j(list.size(), "Registering ", " new triggered actions.");
    }

    public final void a(List triggeredActions) {
        int collectionSizeOrDefault;
        String str;
        Intrinsics.d(triggeredActions, "triggeredActions");
        com.braze.triggers.events.h hVar = new com.braze.triggers.events.h();
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            this.f25447j.clear();
            v2 v2Var = this.f25443f;
            if (v2Var != null) {
                v2Var.clearData(DataStoreKey.TRIGGERED_ACTIONS);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.e(4, triggeredActions), 7, (Object) null);
                Iterator it = triggeredActions.iterator();
                boolean z5 = false;
                while (it.hasNext()) {
                    try {
                        com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
                        try {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(aVar, 5), 7, (Object) null);
                            this.f25447j.put(((com.braze.triggers.actions.g) aVar).f25369a, aVar);
                            if (((com.braze.triggers.actions.g) aVar).b(hVar)) {
                                z5 = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            reentrantLock.unlock();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(triggeredActions, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it2 = triggeredActions.iterator();
                while (it2.hasNext()) {
                    arrayList.add(String.valueOf(((com.braze.triggers.actions.a) it2.next()).getValue()));
                }
                v2 v2Var2 = this.f25443f;
                if (v2Var2 != null) {
                    DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
                    if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
                    } else {
                        try {
                            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                            try {
                                C5235c c5235c = AbstractC5236d.f57785d;
                                c5235c.getClass();
                                str = c5235c.b(arrayList, new C5146e(y0.f57262a));
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                                str = arrayList instanceof Map ? "{}" : "[]";
                            }
                            v2Var2.writeData(dataStoreKey, str);
                        } catch (Exception e11) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
                        }
                    }
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.e(5, triggeredActions), 7, (Object) null);
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    this.f25445h.a(triggeredActions);
                    this.f25444g.a(triggeredActions);
                    if (z5) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C1595h(21), 6, (Object) null);
                        a((i) hVar);
                        return;
                    } else {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1595h(22), 7, (Object) null);
                        return;
                    }
                }
                Intrinsics.k("triggerDataStoreProvider");
                throw null;
            }
            Intrinsics.k("triggerDataStoreProvider");
            throw null;
        } catch (Throwable th4) {
            th = th4;
            reentrantLock.unlock();
            throw th;
        }
    }

    public final LinkedHashMap g() {
        ArrayList arrayList;
        List emptyList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        v2 v2Var = this.f25443f;
        if (v2Var != null) {
            DataStoreKey dataStoreKey = DataStoreKey.TRIGGERED_ACTIONS;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey), 12, (Object) null);
                arrayList = new ArrayList();
            } else {
                try {
                    Object readData = v2Var.readData(dataStoreKey, "");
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
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                                emptyList = CollectionsKt.emptyList();
                            }
                        }
                        arrayList = CollectionsKt.I0(emptyList);
                    }
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new j0(dataStoreKey), 8, (Object) null);
                    arrayList = new ArrayList();
                }
            }
            ArrayList<String> arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.di.a(13), 7, (Object) null);
                return linkedHashMap;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new D5.e(3, arrayList2), 7, (Object) null);
            for (String str2 : arrayList2) {
                if (StringsKt.G1(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.di.a(14), 7, (Object) null);
                } else {
                    try {
                        com.braze.triggers.actions.h b7 = com.braze.triggers.utils.c.f25459a.b(new JSONObject(str2), this.f25439b);
                        if (b7 != null) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Y(27, b7), 7, (Object) null);
                            linkedHashMap.put(b7.f25369a, b7);
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception e12) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new C3357d(str2, 0), 4, (Object) null);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Y(25, linkedHashMap), 7, (Object) null);
            return linkedHashMap;
        }
        Intrinsics.k("triggerDataStoreProvider");
        throw null;
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return B.m("Trigger manager received reenqueue with action with id: <", ((com.braze.triggers.actions.g) aVar).c(), ">.");
    }

    public static final String d() {
        return "Trigger request is in-flight. Not processing trigger event.";
    }

    public static final String e(com.braze.triggers.actions.a aVar) {
        return B.m("Retrieving templated triggered action id ", ((com.braze.triggers.actions.g) aVar).c(), " from DataStore.");
    }

    public final com.braze.triggers.actions.a d(com.braze.triggers.events.b bVar) {
        com.braze.triggers.events.b bVar2;
        com.braze.triggers.events.b event = bVar;
        Intrinsics.d(event, "event");
        ReentrantLock reentrantLock = this.m;
        reentrantLock.lock();
        try {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f25447j.values().iterator();
            int i10 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) it.next());
                if (gVar.b(event) && this.f25445h.a(gVar)) {
                    bVar2 = event;
                    if (f25436p.a(event, gVar, this.f25449l, this.f25442e)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Y(26, gVar), 7, (Object) null);
                        int i11 = gVar.f25370b.f25396c;
                        if (i11 > i10) {
                            objectRef.f50892a = gVar;
                            i10 = i11;
                        }
                        arrayList.add(gVar);
                    }
                } else {
                    bVar2 = event;
                }
                event = bVar2;
            }
            com.braze.triggers.events.b bVar3 = event;
            Object obj = objectRef.f50892a;
            if (obj == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3358e(bVar3, 2), 7, (Object) null);
                reentrantLock.unlock();
                return null;
            }
            arrayList.remove(obj);
            ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) objectRef.f50892a)).f25372d = new com.braze.triggers.utils.b(arrayList);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C2868a(2, bVar3, objectRef), 7, (Object) null);
            com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) objectRef.f50892a;
            reentrantLock.unlock();
            return aVar;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void b(com.braze.triggers.actions.a action) {
        Intrinsics.d(action, "action");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(action, 7), 7, (Object) null);
        b(this.f25448k);
        this.f25448k = 0L;
        this.f25445h.d(action);
    }

    public static final String b(com.braze.triggers.events.b bVar) {
        return B.m("New incoming <", bVar.a(), ">. Searching for matching triggers.");
    }

    public static final String c(com.braze.triggers.events.b bVar) {
        return B.m("No action found for ", bVar.a(), " event, publishing NoMatchingTriggerEvent");
    }

    public static final String c() {
        return "In flight trigger requests is empty. Executing any pending trigger events.";
    }

    public final void b() {
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            if (a()) {
                reentrantLock.unlock();
                return;
            }
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.di.a(12), 7, (Object) null);
                while (!((ArrayDeque) this.f25446i).isEmpty()) {
                    com.braze.triggers.events.b bVar = (com.braze.triggers.events.b) ((ArrayDeque) this.f25446i).poll();
                    if (bVar != null) {
                        a(bVar);
                    }
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                th = th2;
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final String d(List list) {
        return C.j(list.size(), "Retrieved ", " triggered actions from DataStore");
    }

    public final void a(i triggerEvent) {
        Intrinsics.d(triggerEvent, "triggerEvent");
        ReentrantLock reentrantLock = this.n;
        reentrantLock.lock();
        try {
            ((ArrayDeque) this.f25446i).add(triggerEvent);
            if (!a()) {
                b();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.di.a(11), 7, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void a(com.braze.triggers.events.b triggerEvent, com.braze.triggers.actions.a failedAction) {
        Intrinsics.d(triggerEvent, "triggerEvent");
        Intrinsics.d(failedAction, "failedAction");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(failedAction, 4), 7, (Object) null);
        com.braze.triggers.utils.b bVar = ((com.braze.triggers.actions.g) failedAction).f25372d;
        if (bVar == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1595h(20), 7, (Object) null);
            return;
        }
        com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) bVar.f25458a.poll();
        if (aVar == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1595h(23), 7, (Object) null);
            return;
        }
        com.braze.triggers.actions.g gVar = (com.braze.triggers.actions.g) aVar;
        gVar.f25372d = bVar;
        Map remoteAssetToLocalAssetPaths = this.f25444g.a(aVar);
        Intrinsics.d(remoteAssetToLocalAssetPaths, "remoteAssetToLocalAssetPaths");
        ((com.braze.triggers.actions.h) aVar).f25374f = new HashMap(remoteAssetToLocalAssetPaths);
        long j10 = ((i) triggerEvent).f25419b;
        long j11 = gVar.f25370b.f25398e;
        long millis = TimeUnit.SECONDS.toMillis(r1.f25397d);
        long j12 = j11 != -1 ? j11 + j10 : j10 + millis + f25437q;
        if (j12 < DateTimeUtils.nowInMilliseconds()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(aVar, 6), 7, (Object) null);
            a(triggerEvent, aVar);
        } else {
            long max = Math.max(0L, (millis + j10) - DateTimeUtils.nowInMilliseconds());
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3359f(aVar, max, 0), 7, (Object) null);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(max), null, new e(aVar, this, triggerEvent, j12, null), 2, null);
        }
    }

    public static final String a(com.braze.triggers.actions.a aVar, long j10) {
        return "Performing fallback triggered action with id: <" + ((com.braze.triggers.actions.g) aVar).c() + "> with a delay: " + j10 + " ms";
    }

    public static final void a(f fVar, c0 it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) fVar, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C1595h(19), 6, (Object) null);
        fVar.b();
    }

    public final void a(com.braze.triggers.events.b triggerEvent) {
        Intrinsics.d(triggerEvent, "triggerEvent");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3358e(triggerEvent, 0), 7, (Object) null);
        com.braze.triggers.actions.a d7 = d(triggerEvent);
        if (d7 != null) {
            Map remoteAssetToLocalAssetPaths = this.f25444g.a(d7);
            Intrinsics.d(remoteAssetToLocalAssetPaths, "remoteAssetToLocalAssetPaths");
            ((com.braze.triggers.actions.h) d7).f25374f = new HashMap(remoteAssetToLocalAssetPaths);
            int i10 = ((com.braze.triggers.actions.g) d7).f25370b.f25398e;
            long j10 = i10 != -1 ? ((i) triggerEvent).f25419b + i10 : -1L;
            long millis = TimeUnit.SECONDS.toMillis(r0.f25397d);
            BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(millis), null, new d(this, d7, triggerEvent, j10, millis, null), 2, null);
            return;
        }
        String a2 = triggerEvent.a();
        int hashCode = a2.hashCode();
        if (hashCode != 3417674) {
            if (hashCode != 717572172) {
                if (hashCode != 1743324417 || !a2.equals("purchase")) {
                    return;
                }
            } else if (!a2.equals("custom_event")) {
                return;
            }
        } else if (!a2.equals("open")) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3358e(triggerEvent, 1), 7, (Object) null);
        com.braze.events.e eVar = this.f25441d;
        if (eVar != null) {
            String a10 = triggerEvent.a();
            Intrinsics.c(a10, "getTriggerEventType(...)");
            ((com.braze.events.d) eVar).b(new NoMatchingTriggerEvent(a10), NoMatchingTriggerEvent.class);
            return;
        }
        Intrinsics.k("externalEventMessenger");
        throw null;
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return B.m("Found potential triggered action for incoming trigger event. Action id ", ((com.braze.triggers.actions.g) aVar).c(), ".");
    }

    public static final String a(com.braze.triggers.events.b bVar, Ref.ObjectRef objectRef) {
        String str;
        i iVar = (i) bVar;
        if (iVar.b() != null) {
            str = JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) iVar.b()).getValue());
        } else {
            str = "";
        }
        return l.Y0("\n     Found best triggered action for incoming trigger event " + str + ".\n     Matched Action id: " + ((com.braze.triggers.actions.g) ((com.braze.triggers.actions.a) objectRef.f50892a)).c() + ".\n                ");
    }

    public static final String a(String str) {
        return B.m("Failed to parse triggered action JSON:'", str, "' from DataStore.");
    }

    public static final String a(Map map) {
        return C.j(map.size(), "Successfully loaded ", " triggered actions from DataStore");
    }

    public final boolean a() {
        com.braze.requests.framework.b bVar = (com.braze.requests.framework.b) this.f25450o.f25035e.get(m.f25069f);
        if (bVar == null || !(bVar instanceof com.braze.requests.framework.queue.c)) {
            return false;
        }
        ArrayList arrayList = ((com.braze.requests.framework.queue.c) bVar).f25018e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.braze.requests.framework.h hVar = (com.braze.requests.framework.h) it.next();
            n nVar = hVar.f25043a;
            if ((nVar instanceof com.braze.requests.f) && ((com.braze.requests.f) nVar).f25007j.c() && hVar.f25046d == com.braze.requests.framework.i.f25053c) {
                return true;
            }
        }
        return false;
    }
}
