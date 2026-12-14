package He;

import android.os.Build;

/* renamed from: He.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0422c implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0422c f6397a = new C0422c();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f6398b = se.c.a("packageName");

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f6399c = se.c.a("versionName");

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f6400d = se.c.a("appBuildVersion");

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f6401e = se.c.a("deviceManufacturer");

    /* renamed from: f, reason: collision with root package name */
    public static final se.c f6402f = se.c.a("currentProcessDetails");

    /* renamed from: g, reason: collision with root package name */
    public static final se.c f6403g = se.c.a("appProcessDetails");

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        C0420a c0420a = (C0420a) obj;
        se.e eVar = (se.e) obj2;
        eVar.f(f6398b, c0420a.f6384a);
        eVar.f(f6399c, c0420a.f6385b);
        eVar.f(f6400d, c0420a.f6386c);
        eVar.f(f6401e, Build.MANUFACTURER);
        eVar.f(f6402f, c0420a.f6387d);
        eVar.f(f6403g, c0420a.f6388e);
    }
}
