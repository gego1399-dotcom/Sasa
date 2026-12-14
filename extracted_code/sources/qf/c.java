package Qf;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.http.HttpResponseCache;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import io.sentry.SentryReplayEvent;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12900a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12901b;

    public c(Application application, GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        this.f12900a = application;
        this.f12901b = googleApiAvailabilityLight;
    }

    public HttpURLConnection a(URL url) {
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f12900a;
        if (i10 >= 30 && SdkExtensions.getExtensionVersion(31) >= 7) {
            return b.b(context, url);
        }
        HttpResponseCache installed = HttpResponseCache.getInstalled();
        this.f12901b = installed;
        if (installed == null) {
            try {
                this.f12901b = HttpResponseCache.install(new File(context.getCacheDir(), "omid_http_cache"), SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE);
            } catch (IOException e10) {
                com.bumptech.glide.c.l("HttpConnectionFactory: HTTP response cache installation failed:" + e10);
            }
        }
        return (HttpURLConnection) url.openConnection();
    }

    public boolean b() {
        try {
            List<PackageInfo> installedPackages = this.f12900a.getPackageManager().getInstalledPackages(0);
            if ((installedPackages instanceof Collection) && installedPackages.isEmpty()) {
                return false;
            }
            Iterator<T> it = installedPackages.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((PackageInfo) it.next()).packageName, "com.android.vending")) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public String c() {
        try {
            Context context = this.f12900a;
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                String initiatingPackageName = packageManager.getInstallSourceInfo(packageName).getInitiatingPackageName();
                return initiatingPackageName == null ? "" : initiatingPackageName;
            }
            String installerPackageName = packageManager.getInstallerPackageName(packageName);
            return installerPackageName == null ? "" : installerPackageName;
        } catch (Exception unused) {
            return "";
        }
    }

    public int d() {
        int isGooglePlayServicesAvailable = ((GoogleApiAvailabilityLight) this.f12901b).isGooglePlayServicesAvailable(this.f12900a);
        return (isGooglePlayServicesAvailable == 1 || isGooglePlayServicesAvailable == 3 || isGooglePlayServicesAvailable == 9) ? 4 : 3;
    }

    public c(Context context) {
        this.f12900a = context;
    }
}
