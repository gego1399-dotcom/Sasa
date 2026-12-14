package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.d1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1930d1 implements InterfaceC1915a1 {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f28019a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f28020b;

    public final void a(Location location) {
        if (this.f28019a.getCount() == 0) {
            return;
        }
        this.f28020b = location;
        this.f28019a.countDown();
    }

    public final Object b() {
        this.f28019a.await();
        if (this.f28019a.getCount() == 0) {
            return this.f28020b;
        }
        throw new IllegalStateException("Check failed.");
    }
}
