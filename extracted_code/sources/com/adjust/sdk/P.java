package com.adjust.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class P implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final long f24170a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f24171b = false;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue f24172c = new LinkedBlockingQueue(1);

    public P(long j10) {
        this.f24170a = j10;
    }

    public final IBinder a() {
        if (this.f24171b) {
            throw new IllegalStateException();
        }
        this.f24171b = true;
        return (IBinder) this.f24172c.poll(this.f24170a, TimeUnit.MILLISECONDS);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f24172c.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
