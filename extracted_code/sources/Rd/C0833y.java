package Rd;

import io.sentry.SentryBaseEvent;

/* renamed from: Rd.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0833y implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0833y f14309a = new C0833y();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f14310b = se.c.a(SentryBaseEvent.JsonKeys.PLATFORM);

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f14311c = se.c.a("version");

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f14312d = se.c.a("buildVersion");

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f14313e = se.c.a("jailbroken");

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        se.e eVar = (se.e) obj2;
        C0820p0 c0820p0 = (C0820p0) ((R0) obj);
        eVar.c(f14310b, c0820p0.f14251a);
        eVar.f(f14311c, c0820p0.f14252b);
        eVar.f(f14312d, c0820p0.f14253c);
        eVar.e(f14313e, c0820p0.f14254d);
    }
}
