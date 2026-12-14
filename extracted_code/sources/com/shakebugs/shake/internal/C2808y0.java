package com.shakebugs.shake.internal;

import java.util.List;

/* renamed from: com.shakebugs.shake.internal.y0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2808y0 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f41430a;

    /* renamed from: b, reason: collision with root package name */
    private final C2811z0 f41431b = new C2811z0();

    public C2808y0(InterfaceC2758k1 interfaceC2758k1) {
        this.f41430a = interfaceC2758k1;
    }

    public void a() {
        try {
            List a2 = this.f41431b.a();
            this.f41430a.k();
            this.f41430a.d(a2);
        } catch (Exception e10) {
            d4.a("Failed to dump console logs", e10);
        }
    }

    public List b() {
        return this.f41430a.e();
    }
}
