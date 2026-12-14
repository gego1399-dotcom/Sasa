package com.google.android.gms.common.internal;

import Ib.v;
import Ib.x;
import ac.HandlerC1144e;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class GmsClientSupervisor {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f29049a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static int f29050b = 9;

    /* renamed from: c, reason: collision with root package name */
    public static x f29051c = null;

    /* renamed from: d, reason: collision with root package name */
    public static HandlerThread f29052d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Executor f29053e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f29054f = false;

    public static int getDefaultBindFlags() {
        return 4225;
    }

    public static GmsClientSupervisor getInstance(Context context) {
        synchronized (f29049a) {
            try {
                if (f29051c == null) {
                    if (!f29054f) {
                        f29054f = GmsClientFlags.isBindServiceOptimizationEnabled(context.getPackageName());
                    }
                    f29051c = new x(context.getApplicationContext(), f29054f ? getOrStartHandlerThread().getLooper() : context.getMainLooper(), f29053e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f29051c;
    }

    public static HandlerThread getOrStartHandlerThread() {
        synchronized (f29049a) {
            try {
                HandlerThread handlerThread = f29052d;
                if (handlerThread != null && handlerThread.isAlive()) {
                    return f29052d;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f29050b);
                f29052d = handlerThread2;
                handlerThread2.start();
                return f29052d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setDefaultBindExecutor(Executor executor) {
        synchronized (f29049a) {
            x xVar = f29051c;
            if (xVar != null) {
                synchronized (xVar.f7797g) {
                    xVar.n = executor;
                }
            }
            f29053e = executor;
        }
    }

    public static boolean setGamHandlerThreadPriorityIfNotInitialized(int i10) {
        synchronized (f29049a) {
            try {
                if (f29052d != null) {
                    return false;
                }
                f29050b = i10;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setUseHandlerThreadForCallbacks() {
        synchronized (f29049a) {
            try {
                x xVar = f29051c;
                if (xVar != null && !f29054f) {
                    Looper looper = getOrStartHandlerThread().getLooper();
                    synchronized (xVar.f7797g) {
                        xVar.f7799i = new HandlerC1144e(looper, xVar.f7800j);
                    }
                }
                f29054f = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract ConnectionResult a(v vVar, ServiceConnection serviceConnection, String str, Executor executor);

    public abstract void b(v vVar, ServiceConnection serviceConnection);

    public boolean bindService(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return a(new v(componentName), serviceConnection, str, null).f();
    }

    public void unbindService(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        b(new v(componentName), serviceConnection);
    }

    public void unbindService(String str, ServiceConnection serviceConnection, String str2) {
        b(new v(str), serviceConnection);
    }

    public boolean bindService(ComponentName componentName, ServiceConnection serviceConnection, String str, Executor executor) {
        return a(new v(componentName), serviceConnection, str, executor).f();
    }

    public static HandlerThread getOrStartHandlerThread(int i10) {
        synchronized (f29049a) {
            try {
                HandlerThread handlerThread = f29052d;
                if (handlerThread != null && handlerThread.isAlive()) {
                    return f29052d;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", i10);
                f29052d = handlerThread2;
                handlerThread2.start();
                return f29052d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean bindService(String str, ServiceConnection serviceConnection, String str2) {
        return a(new v(str), serviceConnection, str2, null).f();
    }
}
