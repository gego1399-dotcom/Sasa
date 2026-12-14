package com.google.android.gms.net;

import android.content.Context;
import android.content.Intent;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final GoogleApiAvailabilityLight f30874a = GoogleApiAvailabilityLight.getInstance();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f30875b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static DynamiteModule f30876c = null;

    /* renamed from: d, reason: collision with root package name */
    public static String f30877d = "0";

    /* renamed from: e, reason: collision with root package name */
    public static boolean f30878e;

    public static boolean a() {
        boolean z5;
        Object obj = f30875b;
        synchronized (obj) {
            try {
                if (f30878e) {
                    return true;
                }
                synchronized (obj) {
                    z5 = f30876c != null;
                }
                return z5;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void b(Context context) {
        synchronized (f30875b) {
            try {
                if (a()) {
                    return;
                }
                c cVar = new c(context, 37401, 1.0f);
                try {
                    Trace.beginSection("PlayServices CronetProviderInstaller#installIfNeeded");
                    try {
                        Preconditions.checkNotNull(context, "Context must not be null");
                        if (HttpEngineProviderSingleton.getInstance(context).shouldUseHttpEngine()) {
                            f30878e = true;
                            cVar.f30888f = 0;
                            Trace.endSection();
                            cVar.close();
                            return;
                        }
                        try {
                            ((ClassLoader) Preconditions.checkNotNull(a.class.getClassLoader())).loadClass("org.chromium.net.CronetEngine");
                            int apiLevel = ApiVersion.getApiLevel();
                            Trace.beginSection("PlayServices CronetProviderInstaller#installIfNeeded verifyGooglePlayServicesIsAvailable");
                            try {
                                GoogleApiAvailabilityLight googleApiAvailabilityLight = f30874a;
                                googleApiAvailabilityLight.verifyGooglePlayServicesIsAvailable(context, 11925000);
                                Trace.endSection();
                                try {
                                    Trace.beginSection("CronetProviderInstaller#installIfNeeded DynamiteModule#load");
                                    try {
                                        DynamiteModule load = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.cronet_dynamite");
                                        Trace.endSection();
                                        try {
                                            Trace.beginSection("PlayServices CronetProviderInstaller#installIfNeeded loading class");
                                            try {
                                                Class<?> loadClass = load.getModuleContext().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                                                if (loadClass.getClassLoader() == a.class.getClassLoader()) {
                                                    Log.e("a", "ImplVersion class is missing from Cronet module.");
                                                    throw new com.google.android.gms.common.b(8);
                                                }
                                                Method method = loadClass.getMethod("getApiLevel", null);
                                                Method method2 = loadClass.getMethod("getCronetVersion", null);
                                                int intValue = ((Integer) Preconditions.checkNotNull((Integer) method.invoke(null, null))).intValue();
                                                f30877d = (String) Preconditions.checkNotNull((String) method2.invoke(null, null));
                                                Trace.endSection();
                                                if (apiLevel <= intValue) {
                                                    f30876c = load;
                                                    cVar.f30888f = 0;
                                                    Trace.endSection();
                                                    cVar.close();
                                                    return;
                                                }
                                                Intent errorResolutionIntent = googleApiAvailabilityLight.getErrorResolutionIntent(context, 2, "cr");
                                                if (errorResolutionIntent == null) {
                                                    Log.e("a", "Unable to fetch error resolution intent");
                                                    throw new com.google.android.gms.common.b(2);
                                                }
                                                String str = f30877d;
                                                StringBuilder sb2 = new StringBuilder(String.valueOf(apiLevel).length() + 113 + String.valueOf(intValue).length() + 39 + String.valueOf(str).length());
                                                sb2.append("Google Play Services update is required. The API Level of the client is ");
                                                sb2.append(apiLevel);
                                                sb2.append(". The API Level of the implementation is ");
                                                sb2.append(intValue);
                                                sb2.append(". The Cronet implementation version is ");
                                                sb2.append(str);
                                                throw new com.google.android.gms.common.c(sb2.toString(), errorResolutionIntent);
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        } catch (Exception e10) {
                                            Log.e("a", "Unable to read Cronet version from the Cronet module ", e10);
                                            throw ((com.google.android.gms.common.b) new com.google.android.gms.common.b(8).initCause(e10));
                                        }
                                    } finally {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                    }
                                } catch (DynamiteModule.LoadingException e11) {
                                    Log.e("a", "Unable to load Cronet module", e11);
                                    throw ((com.google.android.gms.common.b) new com.google.android.gms.common.b(8).initCause(e11));
                                }
                            } finally {
                            }
                        } catch (ClassNotFoundException e12) {
                            Log.e("a", "Cronet API is not available. Have you included all required dependencies?");
                            throw ((com.google.android.gms.common.b) new com.google.android.gms.common.b(10).initCause(e12));
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
