package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.protobuf.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2685v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C2685v0 f33528c = new C2685v0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f33530b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C2654f0 f33529a = new C2654f0();

    public final y0 a(Class cls) {
        Class cls2;
        V.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f33530b;
        y0 y0Var = (y0) concurrentHashMap.get(cls);
        if (y0Var == null) {
            C2654f0 c2654f0 = this.f33529a;
            c2654f0.getClass();
            Class cls3 = z0.f33543a;
            if (!J.class.isAssignableFrom(cls) && (cls2 = z0.f33543a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            x0 a2 = c2654f0.f33453a.a(cls);
            int i10 = a2.f33540d;
            InterfaceC2668m0 interfaceC2668m0 = a2.f33537a;
            if ((i10 & 2) == 2) {
                if (J.class.isAssignableFrom(cls)) {
                    y0Var = C2676q0.k(z0.f33546d, AbstractC2690z.f33541a, interfaceC2668m0);
                } else {
                    E0 e02 = z0.f33544b;
                    C2689y c2689y = AbstractC2690z.f33542b;
                    if (c2689y == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    y0Var = C2676q0.k(e02, c2689y, interfaceC2668m0);
                }
            } else if (J.class.isAssignableFrom(cls)) {
                y0Var = (a2.f33540d & 1) == 1 ? C2674p0.D(a2, AbstractC2679s0.f33521b, AbstractC2648c0.f33441b, z0.f33546d, AbstractC2690z.f33541a, AbstractC2662j0.f33462b) : C2674p0.D(a2, AbstractC2679s0.f33521b, AbstractC2648c0.f33441b, z0.f33546d, null, AbstractC2662j0.f33462b);
            } else if ((a2.f33540d & 1) == 1) {
                C2677r0 c2677r0 = AbstractC2679s0.f33520a;
                C2644a0 c2644a0 = AbstractC2648c0.f33440a;
                E0 e03 = z0.f33544b;
                C2689y c2689y2 = AbstractC2690z.f33542b;
                if (c2689y2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                y0Var = C2674p0.D(a2, c2677r0, c2644a0, e03, c2689y2, AbstractC2662j0.f33461a);
            } else {
                y0Var = C2674p0.D(a2, AbstractC2679s0.f33520a, AbstractC2648c0.f33440a, z0.f33545c, null, AbstractC2662j0.f33461a);
            }
            y0 y0Var2 = (y0) concurrentHashMap.putIfAbsent(cls, y0Var);
            if (y0Var2 != null) {
                return y0Var2;
            }
        }
        return y0Var;
    }
}
