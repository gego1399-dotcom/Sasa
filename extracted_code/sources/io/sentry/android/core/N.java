package io.sentry.android.core;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.android.SystemUtils;
import io.sentry.ILogger;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: b, reason: collision with root package name */
    public static final N f48191b = new N();

    /* renamed from: a, reason: collision with root package name */
    public Object f48192a;

    public N() {
        this.f48192a = new Handler(Looper.getMainLooper());
    }

    public Activity a() {
        WeakReference weakReference = (WeakReference) this.f48192a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public Boolean b() {
        boolean z5;
        try {
            if (Build.BRAND.startsWith("generic")) {
                if (!Build.DEVICE.startsWith("generic")) {
                }
                z5 = true;
                return Boolean.valueOf(z5);
            }
            String str = Build.FINGERPRINT;
            if (!str.startsWith("generic") && !str.startsWith(SystemUtils.UNKNOWN)) {
                String str2 = Build.HARDWARE;
                if (!str2.contains("goldfish") && !str2.contains("ranchu")) {
                    String str3 = Build.MODEL;
                    if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                        String str4 = Build.PRODUCT;
                        if (!str4.contains("sdk_google") && !str4.contains("google_sdk") && !str4.contains(SentryBaseEvent.JsonKeys.SDK) && !str4.contains("sdk_x86") && !str4.contains("vbox86p") && !str4.contains("emulator") && !str4.contains("simulator")) {
                            z5 = false;
                            return Boolean.valueOf(z5);
                        }
                    }
                }
            }
            z5 = true;
            return Boolean.valueOf(z5);
        } catch (Throwable th2) {
            ((ILogger) this.f48192a).j(SentryLevel.ERROR, "Error checking whether application is running in an emulator.", th2);
            return null;
        }
    }

    public void c(Activity activity) {
        WeakReference weakReference = (WeakReference) this.f48192a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f48192a = new WeakReference(activity);
        }
    }

    public N(ILogger iLogger) {
        io.sentry.util.a.p(iLogger, "The ILogger object is required.");
        this.f48192a = iLogger;
    }
}
