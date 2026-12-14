package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: c, reason: collision with root package name */
    public static final a0 f32911c = new a0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f32913b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C2620o f32912a = new C2620o();

    public final e0 a(Class cls) {
        Class cls2;
        E.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f32913b;
        e0 e0Var = (e0) concurrentHashMap.get(cls);
        if (e0Var == null) {
            C2620o c2620o = this.f32912a;
            c2620o.getClass();
            Class cls3 = f0.f32929a;
            if (!A.class.isAssignableFrom(cls) && (cls2 = f0.f32929a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            c0 a2 = ((N) c2620o.f32962a).a(cls);
            int i10 = a2.f32923d;
            AbstractC2606a abstractC2606a = a2.f32920a;
            e0Var = (i10 & 2) == 2 ? A.class.isAssignableFrom(cls) ? V.k(f0.f32932d, AbstractC2625u.f32976a, abstractC2606a) : V.k(f0.f32930b, AbstractC2625u.a(), abstractC2606a) : A.class.isAssignableFrom(cls) ? (a2.f32923d & 1) == 1 ? U.x(a2, X.f32910b, L.f32886b, f0.f32932d, AbstractC2625u.f32976a, Q.f32891b) : U.x(a2, X.f32910b, L.f32886b, f0.f32932d, null, Q.f32891b) : (a2.f32923d & 1) == 1 ? U.x(a2, X.f32909a, L.f32885a, f0.f32930b, AbstractC2625u.a(), Q.f32890a) : U.x(a2, X.f32909a, L.f32885a, f0.f32931c, null, Q.f32890a);
            e0 e0Var2 = (e0) concurrentHashMap.putIfAbsent(cls, e0Var);
            if (e0Var2 != null) {
                return e0Var2;
            }
        }
        return e0Var;
    }
}
