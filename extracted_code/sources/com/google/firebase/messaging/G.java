package com.google.firebase.messaging;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class G implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f33068f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f33069g;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f33070h;

    /* renamed from: a, reason: collision with root package name */
    public final Context f33071a;

    /* renamed from: b, reason: collision with root package name */
    public final s f33072b;

    /* renamed from: c, reason: collision with root package name */
    public final PowerManager.WakeLock f33073c;

    /* renamed from: d, reason: collision with root package name */
    public final E f33074d;

    /* renamed from: e, reason: collision with root package name */
    public final long f33075e;

    public G(E e10, Context context, s sVar, long j10) {
        this.f33074d = e10;
        this.f33071a = context;
        this.f33075e = j10;
        this.f33072b = sVar;
        this.f33073c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean booleanValue;
        synchronized (f33068f) {
            try {
                Boolean bool = f33070h;
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else {
                    booleanValue = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
                    if (!booleanValue) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                }
                f33070h = Boolean.valueOf(booleanValue);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return booleanValue;
    }

    public static boolean b(Context context) {
        boolean booleanValue;
        synchronized (f33068f) {
            try {
                Boolean bool = f33069g;
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else {
                    booleanValue = context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
                    if (!booleanValue) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                }
                f33069g = Boolean.valueOf(booleanValue);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return booleanValue;
    }

    public final synchronized boolean c() {
        boolean z5;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f33071a.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                z5 = activeNetworkInfo.isConnected();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z5;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        E e10 = this.f33074d;
        Context context = this.f33071a;
        boolean b7 = b(context);
        PowerManager.WakeLock wakeLock = this.f33073c;
        if (b7) {
            wakeLock.acquire(AbstractC2636f.f33115a);
        }
        try {
            try {
                try {
                    e10.e(true);
                    if (!this.f33072b.d()) {
                        e10.e(false);
                        if (b(context)) {
                            try {
                                wakeLock.release();
                                return;
                            } catch (RuntimeException unused) {
                                return;
                            }
                        }
                        return;
                    }
                    if (!a(context) || c()) {
                        if (e10.g()) {
                            e10.e(false);
                        } else {
                            e10.h(this.f33075e);
                        }
                        if (b(context)) {
                            wakeLock.release();
                            return;
                        }
                        return;
                    }
                    F f6 = new F();
                    f6.f33063a = this;
                    Log.isLoggable("FirebaseMessaging", 3);
                    context.registerReceiver(f6, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    if (b(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused2) {
                        }
                    }
                } catch (RuntimeException unused3) {
                }
            } catch (IOException e11) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e11.getMessage());
                e10.e(false);
                if (b(context)) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th2) {
            if (b(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused4) {
                }
            }
            throw th2;
        }
    }
}
