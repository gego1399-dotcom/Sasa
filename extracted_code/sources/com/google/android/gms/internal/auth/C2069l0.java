package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2069l0 {
    public static final C2067k0 a(Object obj, Object obj2) {
        C2067k0 c2067k0 = (C2067k0) obj;
        C2067k0 c2067k02 = (C2067k0) obj2;
        if (!c2067k02.isEmpty()) {
            if (!c2067k0.f29415a) {
                if (c2067k0.isEmpty()) {
                    c2067k0 = new C2067k0();
                } else {
                    C2067k0 c2067k03 = new C2067k0(c2067k0);
                    c2067k03.f29415a = true;
                    c2067k0 = c2067k03;
                }
            }
            c2067k0.a();
            if (!c2067k02.isEmpty()) {
                c2067k0.putAll(c2067k02);
            }
        }
        return c2067k0;
    }
}
