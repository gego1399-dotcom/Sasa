package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.util.PlatformVersion;

/* loaded from: classes.dex */
public class InstantApps {

    /* renamed from: a, reason: collision with root package name */
    public static Context f29278a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f29279b;

    public static synchronized boolean isInstantApp(Context context) {
        Boolean bool;
        synchronized (InstantApps.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f29278a;
            if (context2 != null && (bool = f29279b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f29279b = null;
            if (PlatformVersion.isAtLeastO()) {
                f29279b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f29279b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f29279b = Boolean.FALSE;
                }
            }
            f29278a = applicationContext;
            return f29279b.booleanValue();
        }
    }
}
