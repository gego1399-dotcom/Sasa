package com.braze.managers;

import A.B;
import B5.D;
import B5.Y;
import M5.C0599c;
import Rh.C;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.braze.BrazeFlushPushDeliveryReceiver;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.events.IEventSubscriber;
import com.braze.storage.e2;
import com.braze.storage.k2;
import com.braze.storage.v1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.IntentUtils;
import com.braze.support.JsonUtils;
import dl.InterfaceC3061p0;
import dl.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r implements m0 {
    public static final String[] u = {"android.os.deadsystemexception"};

    /* renamed from: a, reason: collision with root package name */
    public final Context f24747a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24748b;

    /* renamed from: c, reason: collision with root package name */
    public final w f24749c;

    /* renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f24750d;

    /* renamed from: e, reason: collision with root package name */
    public final BrazeConfigurationProvider f24751e;

    /* renamed from: f, reason: collision with root package name */
    public final k2 f24752f;

    /* renamed from: g, reason: collision with root package name */
    public final h0 f24753g;

    /* renamed from: h, reason: collision with root package name */
    public final s f24754h;

    /* renamed from: i, reason: collision with root package name */
    public final e2 f24755i;

    /* renamed from: j, reason: collision with root package name */
    public final y0 f24756j;

    /* renamed from: k, reason: collision with root package name */
    public final v0 f24757k;

    /* renamed from: l, reason: collision with root package name */
    public final v1 f24758l;
    public final com.braze.storage.u0 m;
    public final AtomicInteger n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicInteger f24759o;

    /* renamed from: p, reason: collision with root package name */
    public final ReentrantLock f24760p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC3061p0 f24761q;

    /* renamed from: r, reason: collision with root package name */
    public final com.braze.storage.d1 f24762r;

    /* renamed from: s, reason: collision with root package name */
    public volatile String f24763s;

    /* renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f24764t;

    public r(Context context, String str, String apiKey, w sessionManager, com.braze.events.e internalEventPublisher, BrazeConfigurationProvider configurationProvider, k2 serverConfigStorageProvider, h0 eventStorageManager, s messagingSessionManager, e2 sdkEnablementProvider, y0 pushMaxManager, v0 pushDeliveryManager, v1 pushIdentifierStorageProvider, com.braze.storage.u0 delayedInitializationProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(sessionManager, "sessionManager");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(configurationProvider, "configurationProvider");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(eventStorageManager, "eventStorageManager");
        Intrinsics.d(messagingSessionManager, "messagingSessionManager");
        Intrinsics.d(sdkEnablementProvider, "sdkEnablementProvider");
        Intrinsics.d(pushMaxManager, "pushMaxManager");
        Intrinsics.d(pushDeliveryManager, "pushDeliveryManager");
        Intrinsics.d(pushIdentifierStorageProvider, "pushIdentifierStorageProvider");
        Intrinsics.d(delayedInitializationProvider, "delayedInitializationProvider");
        this.f24747a = context;
        this.f24748b = str;
        this.f24749c = sessionManager;
        this.f24750d = internalEventPublisher;
        this.f24751e = configurationProvider;
        this.f24752f = serverConfigStorageProvider;
        this.f24753g = eventStorageManager;
        this.f24754h = messagingSessionManager;
        this.f24755i = sdkEnablementProvider;
        this.f24756j = pushMaxManager;
        this.f24757k = pushDeliveryManager;
        this.f24758l = pushIdentifierStorageProvider;
        this.m = delayedInitializationProvider;
        this.n = new AtomicInteger(0);
        this.f24759o = new AtomicInteger(0);
        this.f24760p = new ReentrantLock();
        this.f24761q = J.c();
        this.f24762r = new com.braze.storage.d1(context, str, apiKey);
        this.f24763s = "";
        this.f24764t = new AtomicBoolean(false);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.s(7), 6, (Object) null);
        final int i10 = 0;
        com.braze.events.d dVar = (com.braze.events.d) internalEventPublisher;
        dVar.c(com.braze.events.internal.s.class, new IEventSubscriber(this) { // from class: M5.x

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.r f10200b;

            {
                this.f10200b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        A.B.u(obj);
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.s) null);
                        break;
                    case 1:
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.u) obj);
                        break;
                    default:
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.v) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        dVar.c(com.braze.events.internal.u.class, new IEventSubscriber(this) { // from class: M5.x

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.r f10200b;

            {
                this.f10200b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        A.B.u(obj);
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.s) null);
                        break;
                    case 1:
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.u) obj);
                        break;
                    default:
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.v) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        dVar.c(com.braze.events.internal.v.class, new IEventSubscriber(this) { // from class: M5.x

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.managers.r f10200b;

            {
                this.f10200b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i12) {
                    case 0:
                        A.B.u(obj);
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.s) null);
                        break;
                    case 1:
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.u) obj);
                        break;
                    default:
                        com.braze.managers.r.a(this.f10200b, (com.braze.events.internal.v) obj);
                        break;
                }
            }
        });
    }

    public static final String a() {
        return "BrazeManager init called";
    }

    public static final String c(r rVar) {
        return "SDK delayed initialization mode: " + rVar.m.c() + " and GDPR disabled mode: " + rVar.f24755i.a() + ". Not closing session.";
    }

    public static final String e() {
        return "BrazeManager got SdkDebuggerInitializationRequestedEvent";
    }

    public static final String f() {
        return "Braze SDK Debugger logs being sent";
    }

    public static final String g() {
        return "Failed to log error.";
    }

    public static final String h() {
        return "Publishing an internal push body clicked event for any awaiting triggers.";
    }

    public static final String i() {
        return "Adding push click to dispatcher pending list";
    }

    public static final String j() {
        return "Session in background, data syncing event on delay";
    }

    public static final String k() {
        return "Logging push max campaign";
    }

    public static final String m() {
        return "Flushing Push Delivery Events now";
    }

    public static final String n() {
        return "Attempted to flush Push Delivery events, but no events are available";
    }

    public static final String p() {
        return "Posting banners refresh request.";
    }

    public static final String r() {
        return "Posting feature flags refresh request.";
    }

    public static final String s() {
        return "Disallowing Content Cards sync due to Content Cards not being enabled.";
    }

    public static final String u() {
        return "Requesting DUST mite";
    }

    public static final String x() {
        return "Sending Push Max data";
    }

    public static final String y() {
        return "Posting SDK Debugger Logs request.";
    }

    public final void b(a activity) {
        Intrinsics.d(activity, "activity");
        if (this.f24755i.a() || this.m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new M5.w(this, 4), 6, (Object) null);
        } else {
            this.f24749c.c(activity.f24624a.toString());
            this.f24754h.b();
        }
    }

    public final void d() {
        if (this.f24755i.a() || this.m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new M5.w(this, 1), 6, (Object) null);
        } else {
            this.f24749c.l();
        }
    }

    public final void l() {
        if (this.f24755i.a() || this.m.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new M5.w(this, 2), 6, (Object) null);
        } else {
            this.f24749c.c((String) null);
        }
    }

    public final void q() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(6), 7, (Object) null);
        a(new com.braze.requests.i(this.f24752f, this.f24751e.getBaseUrlForRequests(), this.f24748b));
    }

    public final void t() {
        if (this.f24752f.E()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.v(13), 6, (Object) null);
            a(new com.braze.requests.g(this.f24752f, this.f24751e.getBaseUrlForRequests(), this.f24748b));
        }
    }

    public final void w() {
        int collectionSizeOrDefault;
        List G02;
        if (this.f24752f.K()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(11), 7, (Object) null);
            k2 k2Var = this.f24752f;
            String baseUrlForRequests = this.f24751e.getBaseUrlForRequests();
            String str = this.f24748b;
            y0 y0Var = this.f24756j;
            Object readData = y0Var.f24806b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) readData).longValue() - y0Var.f24805a.u();
            List a2 = y0Var.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : a2) {
                if (((w0) obj).f24796b > longValue) {
                    arrayList.add(obj);
                }
            }
            List G03 = CollectionsKt.G0(arrayList);
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(G03, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            Iterator it = G03.iterator();
            while (it.hasNext()) {
                arrayList2.add(((w0) it.next()).f24795a);
            }
            Object readData2 = this.f24756j.f24806b.readData(DataStoreKey.PUSH_MAX_LAST_UPDATE, -1L);
            Intrinsics.b(readData2, "null cannot be cast to non-null type kotlin.Long");
            long longValue2 = ((Long) readData2).longValue();
            v1 v1Var = this.f24758l;
            long v10 = this.f24752f.v();
            if (v10 <= 0) {
                G02 = CollectionsKt.emptyList();
            } else {
                long nowInSeconds = DateTimeUtils.nowInSeconds() - v10;
                Map a10 = v1Var.a();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : a10.entrySet()) {
                    if (((Number) entry.getValue()).longValue() >= nowInSeconds) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                G02 = CollectionsKt.G0(linkedHashMap.keySet());
            }
            a(new com.braze.requests.r(k2Var, baseUrlForRequests, str, arrayList2, longValue2, G02));
        }
    }

    public static final void a(r rVar, com.braze.events.internal.s it) {
        Intrinsics.d(it, "it");
        throw null;
    }

    public static final String e(r rVar) {
        return "SDK delayed initialization mode: " + rVar.m.c() + " and GDPR disabled mode: " + rVar.f24755i.a() + ". Not opening session.";
    }

    public static final String f(r rVar) {
        return "SDK delayed initialization mode: " + rVar.m.c() + " and GDPR disabled mode: " + rVar.f24755i.a() + ". Not opening session.";
    }

    public static final void a(r rVar, com.braze.events.internal.u it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) rVar, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.v(3), 6, (Object) null);
        rVar.b();
    }

    public static final String c(com.braze.models.k kVar) {
        return "Not processing event after validation failed: " + kVar;
    }

    public static final String d(r rVar) {
        return "SDK delayed initialization mode: " + rVar.m.c() + " and GDPR disabled mode: " + rVar.f24755i.a() + ". Not force closing session.";
    }

    public static final String e(com.braze.models.k kVar) {
        return C.p("Not adding user id to event: ", JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getJsonKey()));
    }

    public static final String f(com.braze.models.k kVar) {
        return C.p("Attempting to log event: ", JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getJsonKey()));
    }

    public final void c(String campaignId) {
        Intrinsics.d(campaignId, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(2), 7, (Object) null);
        this.f24756j.a(campaignId);
    }

    public static final void a(r rVar, com.braze.events.internal.v it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) rVar, BrazeLogger.Priority.f25325D, (Throwable) null, true, (Function0) new M5.v(4), 2, (Object) null);
        rVar.b(it.f24539a);
    }

    public static final String c() {
        return "Requesting SDK Debugger Handshake";
    }

    public static final String d(com.braze.models.k kVar) {
        return C.p("Not adding session id to event: ", JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getJsonKey()));
    }

    public static final String b(com.braze.models.k kVar) {
        return C.p("BrazeManager logEvent called for: ", JsonUtils.getPrettyPrintedString((JSONObject) ((com.braze.models.outgoing.event.b) kVar).getJsonKey()));
    }

    public final void a(boolean z5) {
        this.f24764t.set(z5);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.w(this, 3), 6, (Object) null);
    }

    public static final String a(r rVar) {
        return "Updated shouldRequestTriggersInNextRequest to: " + rVar.f24764t;
    }

    public final void a(a activity) {
        Intrinsics.d(activity, "activity");
        if (!this.f24755i.a() && !this.m.c()) {
            this.f24754h.e();
            w wVar = this.f24749c;
            String cls = activity.f24624a.toString();
            Intrinsics.c(cls, "toString(...)");
            wVar.a(cls);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new M5.w(this, 0), 6, (Object) null);
    }

    public static final String b(r rVar) {
        return "SDK delayed initialization mode: " + rVar.m.c() + " and GDPR disabled mode: " + rVar.f24755i.a() + ". Not adding request to dispatch.";
    }

    public final void b(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25325D, (Throwable) null, true, (Function0) new M5.v(7), 2, (Object) null);
        a(new com.braze.requests.w(this.f24752f, this.f24751e.getBaseUrlForRequests(), this.f24748b, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.braze.models.k r15) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.r.a(com.braze.models.k):boolean");
    }

    public static final String b(Throwable th2) {
        return "Not logging duplicate error: " + th2;
    }

    public static final String b(long j10) {
        return B.l("Scheduling Push Delivery Events Flush in ", j10, " ms");
    }

    public static final String b(String str) {
        return C.p("Logging push delivery event for campaign id: ", str);
    }

    public final void b() {
        if (this.f24752f.L()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.v(8), 6, (Object) null);
            a(new com.braze.requests.v(this.f24752f, this.f24751e.getBaseUrlForRequests(), this.f24748b));
        }
    }

    public static final String a(r rVar, com.braze.models.k kVar) {
        return "SDK delayed initialization mode: " + rVar.m.c() + " and GDPR disabled mode: " + rVar.f24755i.a() + ". Not logging event: " + kVar;
    }

    public final void a(com.braze.models.outgoing.j respondWithBuilder) {
        Intrinsics.d(respondWithBuilder, "respondWithBuilder");
        Pair a2 = this.f24752f.a();
        if (a2 != null) {
            respondWithBuilder.f24877c = new com.braze.models.outgoing.i(((Number) a2.getFirst()).longValue(), ((Boolean) a2.getSecond()).booleanValue());
        }
        if (this.f24764t.get()) {
            respondWithBuilder.f24876b = Boolean.TRUE;
        }
        respondWithBuilder.f24875a = this.f24748b;
        a(new com.braze.requests.f(this.f24752f, this.f24751e.getBaseUrlForRequests(), respondWithBuilder.a()));
        this.f24764t.set(false);
    }

    public final void a(ArrayList ids) {
        Intrinsics.d(ids, "ids");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(9), 7, (Object) null);
        a(new com.braze.requests.a(ids, this.f24752f, this.f24751e.getBaseUrlForRequests(), this.f24748b));
    }

    public final void a(com.braze.requests.b request) {
        Intrinsics.d(request, "request");
        if (!this.f24755i.a() && !this.m.c()) {
            request.f24985b = this.f24748b;
            ((com.braze.events.d) this.f24750d).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.f24507d, null, null, request, 6), com.braze.events.internal.dispatchmanager.c.class);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Y(7, this), 6, (Object) null);
    }

    public final void a(long j10, long j11, int i10) {
        if (!this.f24752f.D()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new M5.v(14), 6, (Object) null);
        } else {
            a(new com.braze.requests.e(this.f24752f, this.f24751e.getBaseUrlForRequests(), j10, j11, this.f24748b, i10));
        }
    }

    public final boolean a(Throwable th2) {
        ReentrantLock reentrantLock = this.f24760p;
        reentrantLock.lock();
        try {
            this.n.getAndIncrement();
            if (Intrinsics.areEqual(this.f24763s, th2.getMessage()) && this.f24759o.get() > 3 && this.n.get() < 25) {
                reentrantLock.unlock();
                return true;
            }
            if (Intrinsics.areEqual(this.f24763s, th2.getMessage())) {
                this.f24759o.getAndIncrement();
            } else {
                this.f24759o.set(0);
            }
            if (this.n.get() >= 25) {
                this.n.set(0);
            }
            this.f24763s = th2.getMessage();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(Throwable throwable, boolean z5) {
        com.braze.models.k a2;
        Intrinsics.d(throwable, "throwable");
        try {
            if (a(throwable)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new D(1, throwable), 6, (Object) null);
                return;
            }
            String th2 = throwable.toString();
            String str = u[0];
            Locale US = Locale.US;
            Intrinsics.c(US, "US");
            String lowerCase = th2.toLowerCase(US);
            Intrinsics.c(lowerCase, "toLowerCase(...)");
            if (StringsKt.w1(lowerCase, str, false) || (a2 = com.braze.models.outgoing.event.b.f24849g.a(throwable, this.f24749c.h(), z5)) == null) {
                return;
            }
            a(a2);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.v(12), 4, (Object) null);
        }
    }

    public final void a(long j10) {
        Object systemService = this.f24747a.getSystemService("alarm");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        Intent intent = new Intent(this.f24747a, (Class<?>) BrazeFlushPushDeliveryReceiver.class);
        intent.setAction("com.braze.FLUSH_PUSH_DELIVERY");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f24747a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 134217728);
        if (j10 <= 0) {
            alarmManager.cancel(broadcast);
            v0 v0Var = this.f24757k;
            v0Var.getClass();
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = v0Var.f24778a;
            reentrantLock.lock();
            try {
                Iterator it = v0Var.f24779b.iterator();
                while (it.hasNext()) {
                    com.braze.models.push.a aVar = (com.braze.models.push.a) it.next();
                    if (arrayList.size() >= 32) {
                        break;
                    } else {
                        arrayList.add(aVar);
                    }
                }
                v0Var.f24779b.removeAll(arrayList);
                reentrantLock.unlock();
                if (!arrayList.isEmpty()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(5), 7, (Object) null);
                    a(new com.braze.requests.q(this.f24752f, this.f24751e.getBaseUrlForRequests(), this.f24748b, arrayList));
                    return;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(10), 7, (Object) null);
                    return;
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(j10, 6), 7, (Object) null);
        alarmManager.set(2, SystemClock.elapsedRealtime() + j10, broadcast);
    }

    public final void a(String campaignId) {
        Intrinsics.d(campaignId, "campaignId");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.m(campaignId, 10), 7, (Object) null);
        this.f24757k.a(campaignId);
    }
}
