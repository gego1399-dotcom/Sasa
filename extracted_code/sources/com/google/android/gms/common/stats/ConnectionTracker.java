package com.google.android.gms.common.stats;

import Ib.w;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.UserHandle;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class ConnectionTracker {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f29220b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static volatile ConnectionTracker f29221c;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f29222a = new ConcurrentHashMap();

    private ConnectionTracker() {
    }

    public static final boolean c(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            return false;
        }
        return (Wrappers.packageManager(context).getApplicationInfo(component.getPackageName(), 0).flags & 2097152) != 0;
    }

    public static ConnectionTracker getInstance() {
        if (f29221c == null) {
            synchronized (f29220b) {
                try {
                    if (f29221c == null) {
                        f29221c = new ConnectionTracker();
                    }
                } finally {
                }
            }
        }
        ConnectionTracker connectionTracker = f29221c;
        Preconditions.checkNotNull(connectionTracker);
        return connectionTracker;
    }

    public final boolean a(Context context, String str, Intent intent, w wVar, UserHandle userHandle) {
        if (!c(context, intent)) {
            return context.bindServiceAsUser(intent, wVar, 4225, userHandle);
        }
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    }

    public final boolean b(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        if (c(context, intent)) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
        }
        if (serviceConnection instanceof w) {
            if (executor == null) {
                executor = null;
            }
            return (!PlatformVersion.isAtLeastQ() || executor == null) ? context.bindService(intent, serviceConnection, i10) : context.bindService(intent, i10, executor, serviceConnection);
        }
        ConcurrentHashMap concurrentHashMap = this.f29222a;
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean bindService = (!PlatformVersion.isAtLeastQ() || executor == null) ? context.bindService(intent, serviceConnection, i10) : context.bindService(intent, i10, executor, serviceConnection);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    public boolean bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i10) {
        return b(context, context.getClass().getName(), intent, serviceConnection, i10, null);
    }

    public void unbindService(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof w)) {
            ConcurrentHashMap concurrentHashMap = this.f29222a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public void unbindServiceSafe(Context context, ServiceConnection serviceConnection) {
        try {
            unbindService(context, serviceConnection);
        } catch (IllegalArgumentException unused) {
        }
    }
}
