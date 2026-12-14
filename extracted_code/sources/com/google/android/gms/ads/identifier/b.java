package com.google.android.gms.ads.identifier;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class b extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f28571a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28572b;

    /* renamed from: c, reason: collision with root package name */
    public final CountDownLatch f28573c = new CountDownLatch(1);

    /* renamed from: d, reason: collision with root package name */
    public boolean f28574d = false;

    public b(AdvertisingIdClient advertisingIdClient, long j10) {
        this.f28571a = new WeakReference(advertisingIdClient);
        this.f28572b = j10;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AdvertisingIdClient advertisingIdClient;
        WeakReference weakReference = this.f28571a;
        try {
            if (this.f28573c.await(this.f28572b, TimeUnit.MILLISECONDS) || (advertisingIdClient = (AdvertisingIdClient) weakReference.get()) == null) {
                return;
            }
            advertisingIdClient.zza();
            this.f28574d = true;
        } catch (InterruptedException unused) {
            AdvertisingIdClient advertisingIdClient2 = (AdvertisingIdClient) weakReference.get();
            if (advertisingIdClient2 != null) {
                advertisingIdClient2.zza();
                this.f28574d = true;
            }
        }
    }
}
