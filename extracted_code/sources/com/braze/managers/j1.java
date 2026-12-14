package com.braze.managers;

import android.app.AlarmManager;
import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.storage.b2;
import com.braze.storage.e2;
import com.braze.storage.f2;
import com.braze.storage.k2;
import com.braze.storage.q2;
import com.braze.storage.v1;
import com.braze.storage.w2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j1 implements r0 {

    /* renamed from: A, reason: collision with root package name */
    public final p f24690A;

    /* renamed from: B, reason: collision with root package name */
    public final k0 f24691B;

    /* renamed from: C, reason: collision with root package name */
    public final j f24692C;

    /* renamed from: D, reason: collision with root package name */
    public final com.braze.storage.p f24693D;

    /* renamed from: E, reason: collision with root package name */
    public final com.braze.requests.h f24694E;

    /* renamed from: F, reason: collision with root package name */
    public final com.braze.requests.framework.g f24695F;

    /* renamed from: G, reason: collision with root package name */
    public final com.braze.triggers.managers.f f24696G;

    /* renamed from: a, reason: collision with root package name */
    public final Context f24697a;

    /* renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f24698b;

    /* renamed from: c, reason: collision with root package name */
    public final o0 f24699c;

    /* renamed from: d, reason: collision with root package name */
    public final v0 f24700d;

    /* renamed from: e, reason: collision with root package name */
    public final n0 f24701e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f24702f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24703g;

    /* renamed from: h, reason: collision with root package name */
    public final String f24704h;

    /* renamed from: i, reason: collision with root package name */
    public final e2 f24705i;

    /* renamed from: j, reason: collision with root package name */
    public final com.braze.storage.u0 f24706j;

    /* renamed from: k, reason: collision with root package name */
    public final com.braze.requests.util.a f24707k;

    /* renamed from: l, reason: collision with root package name */
    public final w2 f24708l;
    public final com.braze.storage.w0 m;
    public final com.braze.events.d n;

    /* renamed from: o, reason: collision with root package name */
    public final k2 f24709o;

    /* renamed from: p, reason: collision with root package name */
    public final g0 f24710p;

    /* renamed from: q, reason: collision with root package name */
    public final com.braze.events.a f24711q;

    /* renamed from: r, reason: collision with root package name */
    public final com.braze.dispatch.f f24712r;

    /* renamed from: s, reason: collision with root package name */
    public final w f24713s;

    /* renamed from: t, reason: collision with root package name */
    public final h0 f24714t;
    public final y0 u;

    /* renamed from: v, reason: collision with root package name */
    public final b2 f24715v;

    /* renamed from: w, reason: collision with root package name */
    public final v1 f24716w;

    /* renamed from: x, reason: collision with root package name */
    public final f2 f24717x;

    /* renamed from: y, reason: collision with root package name */
    public final r f24718y;

    /* renamed from: z, reason: collision with root package name */
    public final BrazeGeofenceManager f24719z;

    public j1(Context applicationContext, com.braze.configuration.e offlineUserStorageProvider, BrazeConfigurationProvider configurationProvider, com.braze.events.e externalEventPublisher, o0 deviceIdProvider, q0 registrationDataProvider, v0 pushDeliveryManager, boolean z5, boolean z6, n0 deviceDataProvider, boolean z10) {
        Context context;
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(offlineUserStorageProvider, "offlineUserStorageProvider");
        Intrinsics.d(configurationProvider, "configurationProvider");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(deviceIdProvider, "deviceIdProvider");
        Intrinsics.d(registrationDataProvider, "registrationDataProvider");
        Intrinsics.d(pushDeliveryManager, "pushDeliveryManager");
        Intrinsics.d(deviceDataProvider, "deviceDataProvider");
        this.f24697a = applicationContext;
        this.f24698b = configurationProvider;
        this.f24699c = deviceIdProvider;
        this.f24700d = pushDeliveryManager;
        this.f24701e = deviceDataProvider;
        this.f24702f = z10;
        String a2 = offlineUserStorageProvider.a();
        this.f24703g = a2;
        String str = configurationProvider.getBrazeApiKey().f24848a;
        this.f24704h = str;
        e2 e2Var = new e2(applicationContext);
        this.f24705i = e2Var;
        com.braze.storage.u0 u0Var = new com.braze.storage.u0(applicationContext);
        this.f24706j = u0Var;
        com.braze.requests.util.a aVar = new com.braze.requests.util.a(applicationContext);
        this.f24707k = aVar;
        com.braze.events.d dVar = new com.braze.events.d(e2Var, u0Var, true);
        this.n = dVar;
        k2 k2Var = new k2(applicationContext, str, dVar);
        this.f24709o = k2Var;
        com.braze.communication.dust.i iVar = new com.braze.communication.dust.i();
        int k10 = k2Var.k();
        this.f24710p = new g0(applicationContext, a2, str, k2Var, dVar, iVar, new com.braze.requests.util.b(k2Var.j(), k2Var.k(), k10, k2Var.l()));
        new h1(k2Var, dVar, applicationContext);
        com.braze.storage.y0 y0Var = new com.braze.storage.y0(new q2(applicationContext, a2, str), dVar);
        com.braze.dispatch.f fVar = new com.braze.dispatch.f(applicationContext, dVar, new com.braze.dispatch.a(applicationContext));
        this.f24712r = fVar;
        Object systemService = applicationContext.getSystemService("alarm");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        w wVar = new w(applicationContext, y0Var, dVar, externalEventPublisher, (AlarmManager) systemService, configurationProvider.getSessionTimeoutSeconds(), configurationProvider.isSessionStartBasedTimeoutEnabled());
        this.f24713s = wVar;
        h0 h0Var = new h0(new com.braze.storage.f1(new com.braze.storage.j(applicationContext, a2, str), dVar));
        this.f24714t = h0Var;
        y0 y0Var2 = new y0(applicationContext, str, a2, dVar, k2Var);
        this.u = y0Var2;
        this.f24715v = new b2(applicationContext, a2, str);
        s sVar = new s(applicationContext, dVar, k2Var);
        v1 v1Var = new v1(applicationContext, str, a2);
        this.f24716w = v1Var;
        f2 f2Var = new f2(applicationContext, a2, str);
        this.f24717x = f2Var;
        r rVar = new r(applicationContext, a2, str, wVar, dVar, configurationProvider, k2Var, h0Var, sVar, e2Var, y0Var2, pushDeliveryManager, v1Var, u0Var);
        this.f24718y = rVar;
        BrazeGeofenceManager brazeGeofenceManager = new BrazeGeofenceManager(applicationContext, str, rVar, configurationProvider, k2Var, dVar);
        this.f24719z = brazeGeofenceManager;
        p pVar = new p(applicationContext, rVar, configurationProvider);
        this.f24690A = pVar;
        k0 k0Var = new k0(applicationContext, str, a2, dVar, externalEventPublisher, k2Var, rVar);
        this.f24691B = k0Var;
        j jVar = new j(applicationContext, str, a2, dVar, externalEventPublisher, k2Var, rVar);
        this.f24692C = jVar;
        com.braze.storage.p pVar2 = new com.braze.storage.p(applicationContext, a2, str, rVar, "40.1.1");
        this.f24693D = pVar2;
        int i10 = com.braze.communication.c.f24312a;
        com.braze.requests.u uVar = new com.braze.requests.u(new com.braze.communication.e(new com.braze.communication.b(com.braze.communication.c.f24312a)), dVar, externalEventPublisher, k2Var, pVar2, rVar, aVar);
        this.f24694E = new com.braze.requests.h(dVar, rVar);
        com.braze.requests.framework.g gVar = new com.braze.requests.framework.g(new com.braze.dispatch.h(this), uVar, z5, z10);
        this.f24695F = gVar;
        com.braze.triggers.managers.f fVar2 = new com.braze.triggers.managers.f(applicationContext, rVar, dVar, externalEventPublisher, configurationProvider, a2, str, gVar);
        this.f24696G = fVar2;
        if (Intrinsics.areEqual(a2, "")) {
            context = applicationContext;
            this.f24708l = new w2(context, registrationDataProvider, e2Var, u0Var, null, null);
            this.m = new com.braze.storage.w0(context, null, null);
        } else {
            context = applicationContext;
            this.f24708l = new w2(context, registrationDataProvider, e2Var, u0Var, a2, str);
            this.m = new com.braze.storage.w0(context, a2, str);
        }
        synchronized (fVar) {
            try {
                fVar.f24406l = z6;
                fVar.b();
                if (z6) {
                    fVar.f();
                } else {
                    fVar.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        w2 d7 = d();
        com.braze.storage.w0 w0Var = this.m;
        if (w0Var != null) {
            this.f24711q = new com.braze.events.a(context, pVar, dVar, rVar, d7, w0Var, fVar2, fVar2.f25445h, h0Var, brazeGeofenceManager, externalEventPublisher, configurationProvider, pVar2, f2Var, k2Var, k0Var, pushDeliveryManager, jVar);
        } else {
            Intrinsics.k("deviceCache");
            throw null;
        }
    }

    public final String a() {
        return this.f24704h;
    }

    public final Context b() {
        return this.f24697a;
    }

    public final String c() {
        return this.f24703g;
    }

    public final w2 d() {
        w2 w2Var = this.f24708l;
        if (w2Var != null) {
            return w2Var;
        }
        Intrinsics.k("userCache");
        throw null;
    }
}
