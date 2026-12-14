package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2216k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2310t6 f30286a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile String f30287b;

    /* renamed from: c, reason: collision with root package name */
    public static final E0 f30288c;

    static {
        C2206j1 c2206j1 = C2206j1.f30264b;
        int i10 = hd.S.f46242c;
        C2350x6 c2350x6 = new C2350x6(c2206j1, true, hd.s0.f46331j);
        H6 h6 = new H6();
        h6.f29726a = c2350x6;
        f30288c = new E0(h6);
        f30286a = new C2310t6("__phenotype_server_token", h6, "");
        f30287b = null;
    }

    public static String a() {
        return (String) f30286a.get();
    }
}
