package Rd;

import org.mp4parser.boxes.UserBox;

/* renamed from: Rd.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0811l implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0811l f14214a = new C0811l();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f14215b = se.c.a("baseAddress");

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f14216c = se.c.a("size");

    /* renamed from: d, reason: collision with root package name */
    public static final se.c f14217d = se.c.a("name");

    /* renamed from: e, reason: collision with root package name */
    public static final se.c f14218e = se.c.a(UserBox.TYPE);

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        se.e eVar = (se.e) obj2;
        W w6 = (W) ((D0) obj);
        eVar.d(f14215b, w6.f14072a);
        eVar.d(f14216c, w6.f14073b);
        eVar.f(f14217d, w6.f14074c);
        String str = w6.f14075d;
        eVar.f(f14218e, str != null ? str.getBytes(U0.f14066a) : null);
    }
}
