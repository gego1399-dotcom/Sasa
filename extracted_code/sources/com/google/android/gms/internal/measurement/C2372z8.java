package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.internal.measurement.z8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2372z8 extends T8 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2362y8 f30533d = new C2362y8(0);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f30534c = new AtomicLong(2147483647L);

    public static T8 b(H8 h82, L8 l82) {
        Integer num = (Integer) h82.e(G8.f29701b);
        if (num == null) {
            return null;
        }
        C2372z8 c2372z8 = (C2372z8) f30533d.f(l82, h82);
        return c2372z8.f30534c.incrementAndGet() >= ((long) num.intValue()) ? c2372z8 : T8.f29986a;
    }

    @Override // com.google.android.gms.internal.measurement.T8
    public final void a() {
        this.f30534c.set(0L);
    }
}
