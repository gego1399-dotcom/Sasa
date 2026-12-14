package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public class ServiceStarter {
    public static final int ERROR_UNKNOWN = 500;

    /* renamed from: e, reason: collision with root package name */
    public static ServiceStarter f33090e;

    /* renamed from: a, reason: collision with root package name */
    public String f33091a = null;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f33092b = null;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f33093c = null;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f33094d = new ArrayDeque();

    private ServiceStarter() {
    }

    public static synchronized ServiceStarter a() {
        ServiceStarter serviceStarter;
        synchronized (ServiceStarter.class) {
            try {
                if (f33090e == null) {
                    f33090e = new ServiceStarter();
                }
                serviceStarter = f33090e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return serviceStarter;
    }

    public final boolean b(Context context) {
        if (this.f33093c == null) {
            this.f33093c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f33092b.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.f33093c.booleanValue();
    }

    public final boolean c(Context context) {
        if (this.f33092b == null) {
            this.f33092b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f33092b.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.f33092b.booleanValue();
    }
}
