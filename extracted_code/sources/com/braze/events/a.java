package com.braze.events;

import B5.Y;
import Rh.C;
import android.content.Context;
import com.braze.Braze;
import com.braze.BrazeInternal;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.internal.a0;
import com.braze.events.internal.e0;
import com.braze.events.internal.f0;
import com.braze.events.internal.g0;
import com.braze.events.internal.m;
import com.braze.events.internal.u;
import com.braze.events.internal.w;
import com.braze.events.internal.y;
import com.braze.events.internal.z;
import com.braze.managers.BrazeGeofenceManager;
import com.braze.managers.h0;
import com.braze.managers.j;
import com.braze.managers.k0;
import com.braze.managers.p;
import com.braze.managers.r;
import com.braze.managers.v0;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.k;
import com.braze.models.outgoing.l;
import com.braze.requests.n;
import com.braze.requests.q;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.f2;
import com.braze.storage.h2;
import com.braze.storage.k2;
import com.braze.storage.p0;
import com.braze.storage.q0;
import com.braze.storage.w0;
import com.braze.storage.w2;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.events.g;
import com.braze.triggers.events.i;
import com.braze.triggers.managers.f;
import com.braze.triggers.managers.h;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.C5146e;
import wl.y0;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: A, reason: collision with root package name */
    public final AtomicBoolean f24459A;

    /* renamed from: B, reason: collision with root package name */
    public final AtomicBoolean f24460B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f24461a;

    /* renamed from: b, reason: collision with root package name */
    public final p f24462b;

    /* renamed from: c, reason: collision with root package name */
    public final e f24463c;

    /* renamed from: d, reason: collision with root package name */
    public final r f24464d;

    /* renamed from: e, reason: collision with root package name */
    public final w2 f24465e;

    /* renamed from: f, reason: collision with root package name */
    public final w0 f24466f;

    /* renamed from: g, reason: collision with root package name */
    public final f f24467g;

    /* renamed from: h, reason: collision with root package name */
    public final h f24468h;

    /* renamed from: i, reason: collision with root package name */
    public final h0 f24469i;

    /* renamed from: j, reason: collision with root package name */
    public final BrazeGeofenceManager f24470j;

    /* renamed from: k, reason: collision with root package name */
    public final e f24471k;

    /* renamed from: l, reason: collision with root package name */
    public final BrazeConfigurationProvider f24472l;
    public final com.braze.storage.p m;
    public final f2 n;

    /* renamed from: o, reason: collision with root package name */
    public final k2 f24473o;

    /* renamed from: p, reason: collision with root package name */
    public final k0 f24474p;

    /* renamed from: q, reason: collision with root package name */
    public final v0 f24475q;

    /* renamed from: r, reason: collision with root package name */
    public final j f24476r;

    /* renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f24477s;

    /* renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f24478t;
    public e0 u;

    /* renamed from: v, reason: collision with root package name */
    public final AtomicBoolean f24479v;

    /* renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f24480w;

    /* renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f24481x;

    /* renamed from: y, reason: collision with root package name */
    public final AtomicBoolean f24482y;

    /* renamed from: z, reason: collision with root package name */
    public final AtomicBoolean f24483z;

    public a(Context applicationContext, p locationManager, e internalEventPublisher, r brazeManager, w2 userCache, w0 deviceCache, f triggerManager, h triggerReEligibilityManager, h0 eventStorageManager, BrazeGeofenceManager geofenceManager, e externalEventPublisher, BrazeConfigurationProvider configurationProvider, com.braze.storage.p contentCardsStorageProvider, f2 sdkMetadataCache, k2 serverConfigStorageProvider, k0 featureFlagsManager, v0 pushDeliveryManager, j bannersManager) {
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(locationManager, "locationManager");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(userCache, "userCache");
        Intrinsics.d(deviceCache, "deviceCache");
        Intrinsics.d(triggerManager, "triggerManager");
        Intrinsics.d(triggerReEligibilityManager, "triggerReEligibilityManager");
        Intrinsics.d(eventStorageManager, "eventStorageManager");
        Intrinsics.d(geofenceManager, "geofenceManager");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(configurationProvider, "configurationProvider");
        Intrinsics.d(contentCardsStorageProvider, "contentCardsStorageProvider");
        Intrinsics.d(sdkMetadataCache, "sdkMetadataCache");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(featureFlagsManager, "featureFlagsManager");
        Intrinsics.d(pushDeliveryManager, "pushDeliveryManager");
        Intrinsics.d(bannersManager, "bannersManager");
        this.f24461a = applicationContext;
        this.f24462b = locationManager;
        this.f24463c = internalEventPublisher;
        this.f24464d = brazeManager;
        this.f24465e = userCache;
        this.f24466f = deviceCache;
        this.f24467g = triggerManager;
        this.f24468h = triggerReEligibilityManager;
        this.f24469i = eventStorageManager;
        this.f24470j = geofenceManager;
        this.f24471k = externalEventPublisher;
        this.f24472l = configurationProvider;
        this.m = contentCardsStorageProvider;
        this.n = sdkMetadataCache;
        this.f24473o = serverConfigStorageProvider;
        this.f24474p = featureFlagsManager;
        this.f24475q = pushDeliveryManager;
        this.f24476r = bannersManager;
        this.f24477s = new AtomicBoolean(false);
        this.f24478t = new AtomicBoolean(false);
        this.f24479v = new AtomicBoolean(false);
        this.f24480w = new AtomicBoolean(false);
        this.f24481x = new AtomicBoolean(false);
        this.f24482y = new AtomicBoolean(false);
        this.f24483z = new AtomicBoolean(false);
        this.f24459A = new AtomicBoolean(false);
        this.f24460B = new AtomicBoolean(false);
    }

    public static final String J() {
        return "Requesting Banners refresh on session created event due to configuration.";
    }

    public static final String K() {
        return "Banners already initialized. Not retrieving.";
    }

    public static final String M() {
        return "Requesting Content Card refresh on session created event due to configuration.";
    }

    public static final String N() {
        return "Content Cards already initialized. Not retrieving.";
    }

    public static final String P() {
        return "Starting DUST subscription due to configuration.";
    }

    public static final String Q() {
        return "DUST initial subscription already started. Not starting again.";
    }

    public static final String S() {
        return "Requesting Feature Flags refresh on session created event due to configuration.";
    }

    public static final String T() {
        return "Feature Flags already initialized. Not retrieving.";
    }

    public static final String V() {
        return "Requesting Push Max request on session created event due to configuration.";
    }

    public static final String W() {
        return "Push Max already requested for this session. Not requesting again.";
    }

    public static final String Y() {
        return "Doing Debugger Handshake.";
    }

    public static final String Z() {
        return "Debugger Initialization already attempted. Not doing Debugger initialization again.";
    }

    public static final void a(a aVar, com.braze.events.internal.a aVar2) {
        Intrinsics.d(aVar2, "<destruct>");
        ((d) aVar.f24471k).b(aVar.f24476r.a(aVar2.f24496a), BannersUpdatedEvent.class);
    }

    public static final String b() {
        return "Failed to request a content card refresh.";
    }

    public static final String b0() {
        return "Performing push delivery event flush";
    }

    public static final String c() {
        return "Requesting Braze Geofence refresh on session created event due to configuration.";
    }

    public static final String d() {
        return "Not automatically requesting Braze Geofence refresh on session created event due to configuration.";
    }

    public static final String d0() {
        return "Requesting trigger refresh in next sync";
    }

    public static final String e() {
        return "Session created event for new session received.";
    }

    public static final String f() {
        return "Session start event for new session received.";
    }

    public static final String g() {
        return "Not automatically requesting Content Card refresh on session created event due to server configuration.";
    }

    public static final String h() {
        return "Not automatically requesting Feature Flags refresh on session created event due to server configuration.";
    }

    public static final String i() {
        return "Not automatically requesting Push Max on session created event due to server configuration.";
    }

    public static final String j() {
        return "Not automatically starting DUST subscription on session created event due to server configuration.";
    }

    public static final String k() {
        return "Not automatically requesting Banners refresh on session created event due to server configuration.";
    }

    public static final String l() {
        return "Not automatically starting SDK Debugger on session created event due to server configuration.";
    }

    public static final String m() {
        return "Failed to log the storage exception.";
    }

    public static final String n() {
        return "Requesting trigger update due to trigger-eligible push click event";
    }

    public static final String u() {
        return "Failed to log error.";
    }

    public final IEventSubscriber A() {
        return new J5.a(this, 7);
    }

    public final IEventSubscriber B() {
        return new J5.a(this, 15);
    }

    public final IEventSubscriber C() {
        return new J5.a(this, 2);
    }

    public final IEventSubscriber D() {
        return new J5.a(this, 11);
    }

    public final IEventSubscriber E() {
        return new J5.a(this, 6);
    }

    public final IEventSubscriber F() {
        return new J5.a(this, 4);
    }

    public final IEventSubscriber G() {
        return new J5.a(this, 17);
    }

    public final IEventSubscriber H() {
        return new J5.a(this, 16);
    }

    public final void I() {
        if (!this.f24459A.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(29), 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(28), 7, (Object) null);
            this.f24476r.a();
        }
    }

    public final void L() {
        if (!this.f24480w.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(15), 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(14), 7, (Object) null);
        r rVar = this.f24464d;
        com.braze.storage.p pVar = this.m;
        rVar.a(pVar.f25241d, pVar.f25242e, 0);
    }

    public final void O() {
        if (!this.f24483z.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(1), 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(0), 7, (Object) null);
            this.f24464d.t();
        }
    }

    public final void R() {
        if (!this.f24481x.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(27), 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(26), 7, (Object) null);
            this.f24474p.f24724d.q();
        }
    }

    public final void U() {
        if (!this.f24482y.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(10), 7, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(9), 7, (Object) null);
            this.f24464d.w();
        }
    }

    public final void X() {
        if (!this.f24460B.compareAndSet(false, true)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(3), 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(2), 7, (Object) null);
        ((d) this.f24463c).b(new u(), u.class);
    }

    public final void a0() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(18), 7, (Object) null);
        this.f24464d.a(0L);
    }

    public final void c0() {
        a aVar;
        com.braze.models.outgoing.j jVar = new com.braze.models.outgoing.j();
        if (this.f24464d.f24764t.get()) {
            this.f24477s.set(true);
            aVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(13), 7, (Object) null);
            jVar.f24876b = Boolean.TRUE;
            aVar.f24464d.a(false);
        } else {
            aVar = this;
        }
        if (Intrinsics.areEqual(jVar.f24876b, Boolean.TRUE)) {
            aVar.f24464d.a(jVar);
        }
    }

    public final IEventSubscriber o() {
        return new J5.a(this, 10);
    }

    public final IEventSubscriber p() {
        return new J5.a(this, 13);
    }

    public final IEventSubscriber q() {
        return new J5.a(this, 14);
    }

    public final IEventSubscriber r() {
        return new J5.a(this, 12);
    }

    public final IEventSubscriber s() {
        return new J5.a(this, 0);
    }

    public final IEventSubscriber t() {
        return new J5.a(this, 1);
    }

    public final IEventSubscriber v() {
        return new J5.a(this, 18);
    }

    public final IEventSubscriber w() {
        return new J5.a(this, 5);
    }

    public final IEventSubscriber x() {
        return new J5.a(this, 8);
    }

    public final IEventSubscriber y() {
        return new J5.a(this, 3);
    }

    public final IEventSubscriber z() {
        return new J5.a(this, 9);
    }

    public static final void a(a aVar, com.braze.events.internal.f fVar) {
        e0 e0Var;
        Intrinsics.d(fVar, "<destruct>");
        n nVar = fVar.f24516a;
        com.braze.models.outgoing.h hVar = ((com.braze.requests.b) nVar).f24991h;
        if (hVar != null) {
            aVar.f24466f.a((Object) hVar, false);
        }
        if (nVar instanceof com.braze.requests.f) {
            com.braze.requests.f fVar2 = (com.braze.requests.f) nVar;
            if (fVar2.f25007j.c()) {
                if (aVar.f24477s.compareAndSet(true, false)) {
                    aVar.f24467g.a((i) new com.braze.triggers.events.e());
                }
                if (aVar.f24478t.compareAndSet(true, false) && (e0Var = aVar.u) != null) {
                    aVar.f24467g.a((i) new g(e0Var.f24514a, e0Var.f24515b));
                    aVar.u = null;
                }
                aVar.f24464d.a(true);
            }
            l lVar = fVar2.f25009l;
            if (lVar != null) {
                aVar.f24465e.a((Object) lVar, false);
                if (lVar.f24881a.has("push_token")) {
                    aVar.f24465e.j();
                    aVar.f24466f.e();
                }
            }
            com.braze.models.b bVar = fVar2.m;
            if (bVar != null) {
                for (k kVar : bVar.f24812a) {
                    ((d) aVar.f24463c).b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.f24505b, o.h(kVar), null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
                }
            }
            if (fVar2.f25007j.f24880c != null) {
                aVar.f24473o.M();
            }
        }
        if (nVar instanceof q) {
            aVar.f24475q.b(((q) nVar).f25079j);
        }
    }

    public static final void a(a aVar, com.braze.events.internal.g gVar) {
        String str;
        Intrinsics.d(gVar, "<destruct>");
        n nVar = gVar.f24518a;
        com.braze.models.outgoing.h hVar = ((com.braze.requests.b) nVar).f24991h;
        if (hVar != null) {
            aVar.f24466f.a((Object) hVar, true);
        }
        if (nVar instanceof com.braze.requests.f) {
            com.braze.requests.f fVar = (com.braze.requests.f) nVar;
            l lVar = fVar.f25009l;
            if (lVar != null) {
                aVar.f24465e.a((Object) lVar, true);
            }
            com.braze.models.b bVar = fVar.m;
            if (bVar != null) {
                aVar.f24469i.a(bVar.f24812a);
            }
            if (fVar.f25007j.c()) {
                aVar.f24464d.a(false);
            }
            EnumSet enumSet = fVar.n;
            if (enumSet != null) {
                f2 f2Var = aVar.n;
                f2Var.getClass();
                h2 h2Var = f2Var.f25179a;
                DataStoreKey dataStoreKey = DataStoreKey.SDK_METADATA;
                List G02 = CollectionsKt.G0(com.braze.support.j.a(enumSet));
                if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
                } else {
                    try {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        try {
                            C5235c c5235c = AbstractC5236d.f57785d;
                            c5235c.getClass();
                            str = c5235c.b(G02, new C5146e(y0.f57262a));
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                            str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
                        }
                        h2Var.writeData(dataStoreKey, str);
                    } catch (Exception e11) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
                    }
                }
            }
            if (fVar.f25007j.f24880c != null) {
                aVar.f24473o.M();
            }
        }
        if (nVar instanceof q) {
            aVar.f24475q.a(((q) nVar).f25079j);
        }
    }

    public static final void a(a aVar, com.braze.events.internal.i iVar) {
        Intrinsics.d(iVar, "<destruct>");
        ((d) aVar.f24471k).b(aVar.f24474p.a(iVar.f24525a), FeatureFlagsUpdatedEvent.class);
    }

    public static final void a(a aVar, com.braze.events.internal.l lVar) {
        Intrinsics.d(lVar, "<destruct>");
        aVar.f24470j.registerGeofences(lVar.f24527a);
    }

    public static final void a(a aVar, m mVar) {
        Intrinsics.d(mVar, "<destruct>");
        com.braze.triggers.events.b bVar = mVar.f24528a;
        com.braze.triggers.actions.h hVar = mVar.f24529b;
        IInAppMessage iInAppMessage = mVar.f24530c;
        String str = mVar.f24531d;
        synchronized (aVar.f24468h) {
            try {
                if (aVar.f24468h.a((com.braze.triggers.actions.g) hVar)) {
                    ((d) aVar.f24471k).b(new InAppMessageEvent(bVar, hVar, iInAppMessage, str), InAppMessageEvent.class);
                    aVar.f24468h.a(hVar, DateTimeUtils.nowInSeconds());
                    aVar.f24467g.b(DateTimeUtils.nowInSeconds());
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(hVar, 0), 7, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void a(a aVar, w wVar) {
        Intrinsics.d(wVar, "<destruct>");
        com.braze.models.response.m mVar = wVar.f24540a;
        aVar.f24470j.configureFromServerConfig(mVar);
        if (aVar.f24479v.get()) {
            if (mVar.f24941j) {
                aVar.L();
            }
            if (mVar.m) {
                aVar.R();
            }
            if (mVar.f24944o) {
                aVar.U();
            }
            if (mVar.f24949t) {
                aVar.O();
            }
            if (mVar.f24930F) {
                aVar.I();
            }
            if (mVar.f24953y) {
                aVar.X();
            }
        }
    }

    public static final void a(a aVar, f0 f0Var) {
        Intrinsics.d(f0Var, "<destruct>");
        aVar.f24467g.a((i) f0Var.f24517a);
    }

    public static final void a(a aVar, g0 g0Var) {
        Intrinsics.d(g0Var, "<destruct>");
        aVar.f24467g.a(g0Var.f24519a, g0Var.f24520b);
    }

    public static final void a(a aVar, com.braze.events.internal.h0 h0Var) {
        e0 e0Var;
        Intrinsics.d(h0Var, "<destruct>");
        aVar.f24467g.a(h0Var.f24524a);
        if (aVar.f24477s.compareAndSet(true, false)) {
            aVar.f24467g.a((i) new com.braze.triggers.events.e());
        }
        if (!aVar.f24478t.compareAndSet(true, false) || (e0Var = aVar.u) == null) {
            return;
        }
        aVar.f24467g.a((i) new g(e0Var.f24514a, e0Var.f24515b));
        aVar.u = null;
    }

    public static final void a(a aVar, com.braze.events.internal.d event) {
        Intrinsics.d(event, "event");
        if (!event.f24501a.f24941j || event.f24502b.f24941j) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(12), 7, (Object) null);
        aVar.m.a();
    }

    public static final void a(a aVar, y it) {
        Intrinsics.d(it, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(6), 7, (Object) null);
        aVar.f24480w.set(false);
        aVar.f24481x.set(false);
        aVar.f24482y.set(false);
        aVar.f24483z.set(false);
        aVar.f24460B.set(false);
        aVar.f24462b.g();
        k a2 = com.braze.models.outgoing.event.b.f24849g.a(it.f24542a.f24883a);
        if (a2 != null) {
            ((com.braze.models.outgoing.event.b) a2).a(it.f24542a.f24883a);
        }
        if (a2 != null) {
            aVar.f24464d.a(a2);
        }
        aVar.f24464d.a(true);
        aVar.f24465e.j();
        aVar.f24466f.e();
        aVar.a0();
        if (aVar.f24472l.isAutomaticGeofenceRequestsEnabled()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(7), 7, (Object) null);
            BrazeInternal.requestGeofenceRefresh(aVar.f24461a, false);
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(8), 7, (Object) null);
        }
        aVar.f24474p.f24725e.clearData(DataStoreKey.FEATURE_FLAGS_IMPRESSIONS_MAP);
        aVar.f24476r.h();
        aVar.c0();
    }

    public static final void a(a aVar, a0 it) {
        Intrinsics.d(it, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(19), 7, (Object) null);
        aVar.f24479v.set(true);
        if (aVar.f24473o.D()) {
            aVar.L();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(20), 7, (Object) null);
        }
        if (aVar.f24473o.G()) {
            aVar.R();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(21), 7, (Object) null);
        }
        if (aVar.f24473o.K()) {
            aVar.U();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(22), 7, (Object) null);
        }
        if (aVar.f24473o.E()) {
            aVar.O();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(23), 7, (Object) null);
        }
        if (aVar.f24473o.d()) {
            aVar.I();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(24), 7, (Object) null);
        }
        if (aVar.f24473o.L()) {
            aVar.X();
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) aVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(25), 7, (Object) null);
        }
    }

    public static final void a(a aVar, com.braze.events.internal.n it) {
        Intrinsics.d(it, "it");
        aVar.f24464d.a(true);
        aVar.c0();
    }

    public static final void a(a aVar, z message) {
        Intrinsics.d(message, "message");
        aVar.getClass();
        com.braze.models.p pVar = message.f24543a;
        k a2 = com.braze.models.outgoing.event.b.f24849g.a(pVar.d());
        if (a2 != null) {
            ((com.braze.models.outgoing.event.b) a2).a(pVar.f24883a);
            aVar.f24464d.a(a2);
        }
        Braze.INSTANCE.getInstance(aVar.f24461a).requestImmediateDataFlush();
        aVar.a0();
    }

    public static final void a(a aVar, e0 message) {
        Intrinsics.d(message, "message");
        aVar.f24478t.set(true);
        aVar.u = message;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new H5.b(11), 6, (Object) null);
        r rVar = aVar.f24464d;
        com.braze.models.outgoing.j jVar = new com.braze.models.outgoing.j();
        jVar.f24876b = Boolean.TRUE;
        rVar.a(jVar);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return C.p("Could not publish in-app message with trigger action id: ", ((com.braze.triggers.actions.g) aVar).c());
    }

    public static final void a(a aVar, com.braze.exceptions.b storageException) {
        Intrinsics.d(storageException, "storageException");
        try {
            aVar.f24464d.a((Throwable) storageException, false);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new H5.b(17), 4, (Object) null);
        }
    }

    public static final void a(a aVar, com.braze.events.internal.e it) {
        Intrinsics.d(it, "it");
        try {
            r rVar = aVar.f24464d;
            com.braze.storage.p pVar = aVar.m;
            rVar.a(pVar.f25241d, pVar.f25242e, 0);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new H5.b(5), 4, (Object) null);
        }
    }

    public static final String a() {
        return "Content cards have moved to disabled. Clearing content card data.";
    }

    public final void a(d eventMessenger) {
        Intrinsics.d(eventMessenger, "eventMessenger");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Y(3, eventMessenger), 7, (Object) null);
        eventMessenger.c(com.braze.events.internal.f.class, r());
        eventMessenger.c(com.braze.events.internal.g.class, s());
        eventMessenger.c(y.class, A());
        eventMessenger.c(a0.class, C());
        eventMessenger.c(z.class, B());
        eventMessenger.c(e0.class, E());
        eventMessenger.c(w.class, z());
        eventMessenger.c(Throwable.class, t());
        eventMessenger.c(com.braze.exceptions.b.class, D());
        eventMessenger.c(com.braze.events.internal.h0.class, H());
        eventMessenger.c(com.braze.events.internal.n.class, y());
        eventMessenger.c(com.braze.events.internal.l.class, w());
        eventMessenger.c(com.braze.events.internal.i.class, v());
        eventMessenger.c(com.braze.events.internal.a.class, o());
        eventMessenger.c(f0.class, F());
        eventMessenger.c(m.class, x());
        eventMessenger.c(g0.class, G());
        eventMessenger.c(com.braze.events.internal.e.class, q());
        eventMessenger.c(com.braze.events.internal.d.class, p());
    }

    public static final String a(e eVar) {
        return "Subscribing to events with " + eVar;
    }

    public static final void a(a aVar, Semaphore semaphore, Throwable th2) {
        if (th2 != null) {
            try {
                try {
                    aVar.f24464d.a(th2, true);
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) aVar, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new H5.b(16), 4, (Object) null);
                    if (semaphore == null) {
                        return;
                    }
                }
            } finally {
            }
        }
        if (semaphore == null) {
            return;
        }
        semaphore.release();
    }
}
