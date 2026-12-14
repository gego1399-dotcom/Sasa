package Rd;

import io.sentry.SentryEvent;

/* renamed from: Rd.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0813m implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0813m f14223a = new C0813m();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f14224b = se.c.a(SentryEvent.JsonKeys.THREADS);

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f14225c = se.c.a(SentryEvent.JsonKeys.EXCEPTION);

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f14226d = se.c.a("appExitInfo");

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f14227e = se.c.a("signal");

    /* renamed from: f, reason: collision with root package name */
    public static final se.c f14228f = se.c.a("binaries");

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        se.e eVar = (se.e) obj2;
        U u = (U) ((I0) obj);
        eVar.f(f14224b, u.f14061a);
        eVar.f(f14225c, u.f14062b);
        eVar.f(f14226d, u.f14063c);
        eVar.f(f14227e, u.f14064d);
        eVar.f(f14228f, u.f14065e);
    }
}
