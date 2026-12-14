package com.google.android.gms.internal.measurement;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class U8 extends T8 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2362y8 f30008d = new C2362y8(3);

    /* renamed from: e, reason: collision with root package name */
    public static final Bd.a f30009e = new Bd.a(8);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f30010c = new AtomicInteger();

    public static T8 b(H8 h82, L8 l82) {
        Integer num = (Integer) h82.e(G8.f29702c);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        U8 u82 = (U8) f30008d.f(l82, h82);
        AtomicInteger atomicInteger = u82.f30010c;
        return (((Random) f30009e.get()).nextInt(num.intValue()) == 0 ? atomicInteger.incrementAndGet() : atomicInteger.get()) > 0 ? u82 : T8.f29986a;
    }

    @Override // com.google.android.gms.internal.measurement.T8
    public final void a() {
        this.f30010c.decrementAndGet();
    }
}
