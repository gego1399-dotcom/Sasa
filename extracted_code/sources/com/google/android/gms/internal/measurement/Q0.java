package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Q0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0 f29935c = new Q0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f29937b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final E0 f29936a = new E0(0);

    public final T0 a(Class cls) {
        T0 z5;
        ConcurrentHashMap concurrentHashMap = this.f29937b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (T0) obj;
        }
        E0 e02 = this.f29936a;
        e02.getClass();
        C2215k0 c2215k0 = U0.f29989a;
        if (!AbstractC2245n0.class.isAssignableFrom(cls)) {
            int i10 = O.f29847a;
        }
        S0 b7 = ((E0) e02.f29642a).b(cls);
        if ((b7.f29958d & 2) == 2) {
            int i11 = O.f29847a;
            C2215k0 c2215k02 = U0.f29989a;
            C2215k0 c2215k03 = AbstractC2165f0.f30199a;
            z5 = M0.k(c2215k02, b7.f29955a);
        } else {
            int i12 = O.f29847a;
            int i13 = N0.f29838a;
            int i14 = C0.f29612a;
            C2215k0 c2215k04 = U0.f29989a;
            C2215k0 c2215k05 = b7.a() + (-1) != 1 ? AbstractC2165f0.f30199a : null;
            int i15 = H0.f29719a;
            z5 = L0.z(b7, c2215k04, c2215k05);
        }
        T0 t02 = (T0) concurrentHashMap.putIfAbsent(cls, z5);
        return t02 != null ? t02 : z5;
    }
}
