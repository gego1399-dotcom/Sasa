package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public final class B8 extends T8 {

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f29611c = new AtomicLong(-1);

    static {
        new C2362y8(1);
    }

    public static void b(H8 h82) {
        if (h82.e(G8.f29703d) != null) {
            throw new ClassCastException();
        }
    }

    @Override // com.google.android.gms.internal.measurement.T8
    public final void a() {
        AtomicLong atomicLong = this.f29611c;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
