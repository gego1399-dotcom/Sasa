package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tc.C4881q;

/* loaded from: classes.dex */
public final class L implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f33082a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f33083b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f33084c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f33085d;

    /* renamed from: e, reason: collision with root package name */
    public J f33086e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f33087f;

    public L(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f33085d = new ArrayDeque();
        this.f33087f = false;
        Context applicationContext = context.getApplicationContext();
        this.f33082a = applicationContext;
        this.f33083b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f33084c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        try {
            Log.isLoggable("FirebaseMessaging", 3);
            while (!this.f33085d.isEmpty()) {
                Log.isLoggable("FirebaseMessaging", 3);
                J j10 = this.f33086e;
                if (j10 == null || !j10.isBinderAlive()) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    if (!this.f33087f) {
                        this.f33087f = true;
                        try {
                        } catch (SecurityException e10) {
                            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
                        }
                        if (!ConnectionTracker.getInstance().bindService(this.f33082a, this.f33083b, this, 65)) {
                            Log.e("FirebaseMessaging", "binding to the service failed");
                            this.f33087f = false;
                            ArrayDeque arrayDeque = this.f33085d;
                            while (!arrayDeque.isEmpty()) {
                                ((K) arrayDeque.poll()).f33081b.d(null);
                            }
                        }
                    }
                    return;
                }
                Log.isLoggable("FirebaseMessaging", 3);
                this.f33086e.a((K) this.f33085d.poll());
            }
        } finally {
        }
    }

    public final synchronized C4881q b(Intent intent) {
        K k10;
        Log.isLoggable("FirebaseMessaging", 3);
        k10 = new K(intent);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f33084c;
        k10.f33081b.f55147a.b(scheduledThreadPoolExecutor, new B5.K(16, scheduledThreadPoolExecutor.schedule(new A2.a(11, k10), 20L, TimeUnit.SECONDS)));
        this.f33085d.add(k10);
        a();
        return k10.f33081b.f55147a;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.f33087f = false;
            if (iBinder instanceof J) {
                this.f33086e = (J) iBinder;
                a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            ArrayDeque arrayDeque = this.f33085d;
            while (!arrayDeque.isEmpty()) {
                ((K) arrayDeque.poll()).f33081b.d(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        a();
    }
}
