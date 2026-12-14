package com.oppwa.mobile.connect.provider.threeds.v2;

import com.oppwa.mobile.connect.exception.PaymentError;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f39897a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    private PaymentError f39898b;

    public void a() throws InterruptedException {
        this.f39897a.await();
    }

    public PaymentError b() {
        return this.f39898b;
    }

    public void a(PaymentError paymentError) {
        this.f39898b = paymentError;
        this.f39897a.countDown();
    }
}
