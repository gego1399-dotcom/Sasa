package com.google.android.gms.security;

import Rj.J;
import V2.r;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import cc.k;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ProviderInstaller {

    /* renamed from: a, reason: collision with root package name */
    public static final GoogleApiAvailabilityLight f30893a = GoogleApiAvailabilityLight.getInstance();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f30894b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static Method f30895c = null;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f30896d = false;

    public static void a(Context context) {
        Context context2;
        Preconditions.checkNotNull(context, "Context must not be null");
        f30893a.verifyGooglePlayServicesIsAvailable(context, 11925000);
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (f30894b) {
            Context context3 = null;
            if (!f30896d) {
                try {
                    context2 = DynamiteModule.load(context, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.providerinstaller.dynamite").getModuleContext();
                } catch (DynamiteModule.LoadingException e10) {
                    Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e10.getMessage())));
                    context2 = null;
                }
                if (context2 != null) {
                    b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                    return;
                }
            }
            boolean z5 = f30896d;
            Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
            if (remoteContext != null) {
                f30896d = true;
                if (!z5) {
                    try {
                        long uptimeMillis2 = SystemClock.uptimeMillis();
                        ClassLoader classLoader = remoteContext.getClassLoader();
                        int i10 = 14;
                        r rVar = new r(i10, Context.class, context);
                        Class cls = Long.TYPE;
                        J.Y(classLoader.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", rVar, new k(i10, cls, Long.valueOf(uptimeMillis)), new k(i10, cls, Long.valueOf(uptimeMillis2)));
                    } catch (Exception e11) {
                        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e11.toString()));
                    }
                }
                context3 = remoteContext;
            }
            if (context3 != null) {
                b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
            } else {
                Log.e("ProviderInstaller", "Failed to get remote context");
                throw new b(8);
            }
        }
    }

    public static void b(Context context, String str) {
        try {
            if (f30895c == null) {
                f30895c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f30895c.invoke(null, context);
        } catch (Exception e10) {
            Throwable cause = e10.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e10.toString() : cause.toString())));
            }
            throw new b(8);
        }
    }
}
