package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.recaptcha.internal.s0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2535s0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C2535s0 f32620c = new C2535s0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f32622b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C2446i0 f32621a = new C2446i0(0);

    public final InterfaceC2580x0 a(Class cls) {
        InterfaceC2580x0 y6;
        ConcurrentHashMap concurrentHashMap = this.f32622b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (InterfaceC2580x0) obj;
        }
        C2446i0 c2446i0 = this.f32621a;
        c2446i0.getClass();
        P p10 = AbstractC2550t6.f32665a;
        P p11 = AbstractC2589y0.f32819a;
        if (!T.class.isAssignableFrom(cls)) {
            int i10 = AbstractC2570w.f32705a;
        }
        int i11 = AbstractC2570w.f32705a;
        C2553u0 b7 = ((C2446i0) c2446i0.f32377a).b(cls);
        if ((b7.f32674d & 2) == 2) {
            y6 = new C2500o0(AbstractC2589y0.f32819a, b7.f32671a);
        } else {
            int i12 = AbstractC2509p0.f32582a;
            int i13 = AbstractC2428g0.f32335a;
            P p12 = AbstractC2589y0.f32819a;
            if (b7.a() - 1 == 1) {
                p10 = null;
            }
            int i14 = AbstractC2464k0.f32460a;
            y6 = C2491n0.y(b7, p12, p10);
        }
        InterfaceC2580x0 interfaceC2580x0 = (InterfaceC2580x0) concurrentHashMap.putIfAbsent(cls, y6);
        return interfaceC2580x0 != null ? interfaceC2580x0 : y6;
    }
}
