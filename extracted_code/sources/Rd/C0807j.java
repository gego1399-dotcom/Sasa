package Rd;

import io.sentry.SentryBaseEvent;

/* renamed from: Rd.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0807j implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0807j f14188a = new C0807j();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f14189b = se.c.a("generator");

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f14190c = se.c.a("identifier");

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f14191d = se.c.a("appQualitySessionId");

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f14192e = se.c.a("startedAt");

    /* renamed from: f, reason: collision with root package name */
    public static final se.c f14193f = se.c.a("endedAt");

    /* renamed from: g, reason: collision with root package name */
    public static final se.c f14194g = se.c.a("crashed");

    /* renamed from: h, reason: collision with root package name */
    public static final se.c f14195h = se.c.a("app");

    /* renamed from: i, reason: collision with root package name */
    public static final se.c f14196i = se.c.a(SentryBaseEvent.JsonKeys.USER);

    /* renamed from: j, reason: collision with root package name */
    public static final se.c f14197j = se.c.a("os");

    /* renamed from: k, reason: collision with root package name */
    public static final se.c f14198k = se.c.a("device");

    /* renamed from: l, reason: collision with root package name */
    public static final se.c f14199l = se.c.a("events");
    public static final se.c m = se.c.a("generatorType");

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        se.e eVar = (se.e) obj2;
        K k10 = (K) ((T0) obj);
        eVar.f(f14189b, k10.f13996a);
        eVar.f(f14190c, k10.f13997b.getBytes(U0.f14066a));
        eVar.f(f14191d, k10.f13998c);
        eVar.d(f14192e, k10.f13999d);
        eVar.f(f14193f, k10.f14000e);
        eVar.e(f14194g, k10.f14001f);
        eVar.f(f14195h, k10.f14002g);
        eVar.f(f14196i, k10.f14003h);
        eVar.f(f14197j, k10.f14004i);
        eVar.f(f14198k, k10.f14005j);
        eVar.f(f14199l, k10.f14006k);
        eVar.c(m, k10.f14007l);
    }
}
