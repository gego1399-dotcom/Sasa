package Rd;

import io.sentry.SentryBaseEvent;

/* renamed from: Rd.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795d implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0795d f14118a = new C0795d();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f14119b = se.c.a("sdkVersion");

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f14120c = se.c.a("gmpAppId");

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f14121d = se.c.a(SentryBaseEvent.JsonKeys.PLATFORM);

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f14122e = se.c.a("installationUuid");

    /* renamed from: f, reason: collision with root package name */
    public static final se.c f14123f = se.c.a("firebaseInstallationId");

    /* renamed from: g, reason: collision with root package name */
    public static final se.c f14124g = se.c.a("firebaseAuthenticationToken");

    /* renamed from: h, reason: collision with root package name */
    public static final se.c f14125h = se.c.a("appQualitySessionId");

    /* renamed from: i, reason: collision with root package name */
    public static final se.c f14126i = se.c.a("buildVersion");

    /* renamed from: j, reason: collision with root package name */
    public static final se.c f14127j = se.c.a("displayVersion");

    /* renamed from: k, reason: collision with root package name */
    public static final se.c f14128k = se.c.a("session");

    /* renamed from: l, reason: collision with root package name */
    public static final se.c f14129l = se.c.a("ndkPayload");
    public static final se.c m = se.c.a("appExitInfo");

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        se.e eVar = (se.e) obj2;
        B b7 = (B) ((U0) obj);
        eVar.f(f14119b, b7.f13942b);
        eVar.f(f14120c, b7.f13943c);
        eVar.c(f14121d, b7.f13944d);
        eVar.f(f14122e, b7.f13945e);
        eVar.f(f14123f, b7.f13946f);
        eVar.f(f14124g, b7.f13947g);
        eVar.f(f14125h, b7.f13948h);
        eVar.f(f14126i, b7.f13949i);
        eVar.f(f14127j, b7.f13950j);
        eVar.f(f14128k, b7.f13951k);
        eVar.f(f14129l, b7.f13952l);
        eVar.f(m, b7.m);
    }
}
