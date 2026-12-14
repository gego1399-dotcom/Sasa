package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.auth.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2086u0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C2086u0 f29455c = new C2086u0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f29457b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C2065j0 f29456a = new C2065j0();

    public final InterfaceC2092x0 a(Class cls) {
        InterfaceC2092x0 o3;
        Class cls2;
        Charset charset = AbstractC2049b0.f29397a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f29457b;
        InterfaceC2092x0 interfaceC2092x0 = (InterfaceC2092x0) concurrentHashMap.get(cls);
        if (interfaceC2092x0 != null) {
            return interfaceC2092x0;
        }
        C2065j0 c2065j0 = this.f29456a;
        c2065j0.getClass();
        Class cls3 = y0.f29477a;
        if (!Y.class.isAssignableFrom(cls) && (cls2 = y0.f29477a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        C2090w0 a2 = ((C2063i0) c2065j0.f29412b).a(cls);
        int i10 = a2.f29472c;
        M m = a2.f29470a;
        if ((i10 & 2) == 2) {
            if (Y.class.isAssignableFrom(cls)) {
                o3 = new C2079q0(y0.f29479c, W.f29389a, m);
            } else {
                B0 b0 = y0.f29478b;
                V v10 = W.f29390b;
                if (v10 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                o3 = new C2079q0(b0, v10, m);
            }
        } else if (Y.class.isAssignableFrom(cls)) {
            if (((a2.f29472c & 1) != 0 ? 1 : 2) - 1 != 1) {
                int i11 = AbstractC2082s0.f29448a;
                C2059g0 c2059g0 = AbstractC2061h0.f29407b;
                B0 b02 = y0.f29479c;
                V v11 = W.f29389a;
                int i12 = AbstractC2071m0.f29416a;
                o3 = C2077p0.o(a2, c2059g0, b02);
            } else {
                int i13 = AbstractC2082s0.f29448a;
                C2059g0 c2059g02 = AbstractC2061h0.f29407b;
                B0 b03 = y0.f29479c;
                int i14 = AbstractC2071m0.f29416a;
                o3 = C2077p0.o(a2, c2059g02, b03);
            }
        } else {
            if (((a2.f29472c & 1) != 0 ? 1 : 2) - 1 != 1) {
                int i15 = AbstractC2082s0.f29448a;
                C2057f0 c2057f0 = AbstractC2061h0.f29406a;
                B0 b04 = y0.f29478b;
                if (W.f29390b == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                int i16 = AbstractC2071m0.f29416a;
                o3 = C2077p0.o(a2, c2057f0, b04);
            } else {
                int i17 = AbstractC2082s0.f29448a;
                C2057f0 c2057f02 = AbstractC2061h0.f29406a;
                B0 b05 = y0.f29478b;
                int i18 = AbstractC2071m0.f29416a;
                o3 = C2077p0.o(a2, c2057f02, b05);
            }
        }
        InterfaceC2092x0 interfaceC2092x02 = (InterfaceC2092x0) concurrentHashMap.putIfAbsent(cls, o3);
        return interfaceC2092x02 == null ? o3 : interfaceC2092x02;
    }
}
