package com.google.firebase.messaging;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f33036a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f33037b;

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseMessaging f33038c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadPoolExecutor f33039d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    public A(FirebaseMessaging firebaseMessaging, long j10) {
        this.f33038c = firebaseMessaging;
        this.f33036a = j10;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.getApplicationContext().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f33037b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f33038c.getApplicationContext().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean b() {
        try {
            if (this.f33038c.blockingGetToken() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e10) {
            String message = e10.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceStarter a2 = ServiceStarter.a();
        FirebaseMessaging firebaseMessaging = this.f33038c;
        boolean c2 = a2.c(firebaseMessaging.getApplicationContext());
        PowerManager.WakeLock wakeLock = this.f33037b;
        if (c2) {
            wakeLock.acquire();
        }
        try {
            try {
                firebaseMessaging.setSyncScheduledOrRunning(true);
                if (!firebaseMessaging.isGmsCorePresent()) {
                    firebaseMessaging.setSyncScheduledOrRunning(false);
                    if (ServiceStarter.a().c(firebaseMessaging.getApplicationContext())) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (ServiceStarter.a().b(firebaseMessaging.getApplicationContext()) && !a()) {
                    new z(this).a();
                    if (ServiceStarter.a().c(firebaseMessaging.getApplicationContext())) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (b()) {
                    firebaseMessaging.setSyncScheduledOrRunning(false);
                } else {
                    firebaseMessaging.syncWithDelaySecondsInternal(this.f33036a);
                }
                if (ServiceStarter.a().c(firebaseMessaging.getApplicationContext())) {
                    wakeLock.release();
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                firebaseMessaging.setSyncScheduledOrRunning(false);
                if (ServiceStarter.a().c(firebaseMessaging.getApplicationContext())) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th2) {
            if (ServiceStarter.a().c(firebaseMessaging.getApplicationContext())) {
                wakeLock.release();
            }
            throw th2;
        }
    }
}
