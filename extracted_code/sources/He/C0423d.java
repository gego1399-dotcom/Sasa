package He;

import android.os.Build;

/* renamed from: He.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0423d implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0423d f6407a = new C0423d();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f6408b = se.c.a("appId");

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f6409c = se.c.a("deviceModel");

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f6410d = se.c.a("sessionSdkVersion");

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f6411e = se.c.a("osVersion");

    /* renamed from: f, reason: collision with root package name */
    public static final se.c f6412f = se.c.a("logEnvironment");

    /* renamed from: g, reason: collision with root package name */
    public static final se.c f6413g = se.c.a("androidAppInfo");

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        C0421b c0421b = (C0421b) obj;
        se.e eVar = (se.e) obj2;
        eVar.f(f6408b, c0421b.f6392a);
        eVar.f(f6409c, Build.MODEL);
        eVar.f(f6410d, "3.0.5");
        eVar.f(f6411e, Build.VERSION.RELEASE);
        eVar.f(f6412f, EnumC0444z.f6504b);
        eVar.f(f6413g, c0421b.f6393b);
    }
}
