package com.shakebugs.shake.internal.domain.models.deviceinfo;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.checkout.components.wallet.BuildConfig;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.domain.models.Permission;
import com.shakebugs.shake.internal.w5;
import com.shakebugs.shake.internal.z3;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 :2\u00020\u0001:\u0001:B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0019J\u0006\u0010\u001f\u001a\u00020\nJ\u0006\u0010 \u001a\u00020\u0019J\u0006\u0010!\u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\u001dJ\u0006\u0010#\u001a\u00020\u0016J\u0006\u0010$\u001a\u00020\nJ\u0010\u0010%\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0006\u0010&\u001a\u00020\nJ\u0006\u0010'\u001a\u00020\u0019J\u0006\u0010(\u001a\u00020\nJ\u0006\u0010)\u001a\u00020\u0019J\u0006\u0010*\u001a\u00020\nJ\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020-0,j\b\u0012\u0004\u0012\u00020-`.J\u0006\u0010/\u001a\u00020\nJ\u0006\u00100\u001a\u00020\nJ\u0006\u00101\u001a\u00020\nJ\u0006\u00102\u001a\u00020\nJ\u0006\u00103\u001a\u00020\nJ\u0006\u00104\u001a\u00020\u0016J\u0006\u00105\u001a\u000206J\b\u00107\u001a\u000208H\u0003J\u0006\u00109\u001a\u000208R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/shakebugs/shake/internal/domain/models/deviceinfo/DeviceInfo;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "activityManager", "Landroid/app/ActivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager;", "oSVersion", "", "getOSVersion", "()Ljava/lang/String;", "packageManager", "Landroid/content/pm/PackageManager;", "powerManager", "Landroid/os/PowerManager;", "wifiManager", "Landroid/net/wifi/WifiManager;", "windowManager", "Landroid/view/WindowManager;", "getAppUsedMemory", "", "getAppVersion", "getAuthentication", "", "getAvailableDiskSpace", "getAvailableMemory", "getBatteryLevel", "", "getBatteryStatus", "getBuildVersion", "getDensity", "getDevice", "getFontScale", "getFreeDiskSpace", "getLocale", "getNavigationBarHeight", "getNetworkType", "getNfcStatus", "getOS", "getOrientation", "getPackageName", "getPermissions", "Ljava/util/ArrayList;", "Lcom/shakebugs/shake/internal/domain/models/Permission;", "Lkotlin/collections/ArrayList;", "getPlatform", "getSSID", "getScreenHeight", "getScreenWidth", "getTimeZone", "getUsedDiskSpace", "getUsedMemory", "", "hasNavBar", "", "isPowerSaveModeEnabled", "Companion", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DeviceInfo {
    private static final int NFC_STATUS_DISABLED = 2;
    private static final int NFC_STATUS_ENABLED = 1;
    private static final int NFC_STATUS_NOT_SUPPORTED = 0;
    private static final String UNKNOWN_SSID = "<unknown ssid>";
    private final ActivityManager activityManager;
    private final ConnectivityManager connectivityManager;
    private final Context context;
    private final PackageManager packageManager;
    private final PowerManager powerManager;
    private final WifiManager wifiManager;
    private final WindowManager windowManager;

    public DeviceInfo(Context context) {
        Intrinsics.d(context, "context");
        this.context = context;
        Object systemService = context.getSystemService("activity");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.activityManager = (ActivityManager) systemService;
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.c(packageManager, "context.packageManager");
        this.packageManager = packageManager;
        Object systemService2 = context.getApplicationContext().getSystemService("window");
        Intrinsics.b(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService2;
        Object systemService3 = context.getSystemService("connectivity");
        Intrinsics.b(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService3;
        Object systemService4 = context.getApplicationContext().getSystemService("wifi");
        Intrinsics.b(systemService4, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        this.wifiManager = (WifiManager) systemService4;
        Object systemService5 = context.getSystemService("power");
        Intrinsics.b(systemService5, "null cannot be cast to non-null type android.os.PowerManager");
        this.powerManager = (PowerManager) systemService5;
    }

    private final int getNavigationBarHeight(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.heightPixels;
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        if (i11 > i10) {
            return i11 - i10;
        }
        return 0;
    }

    private final boolean hasNavBar() {
        int identifier = this.context.getResources().getIdentifier("config_showNavigationBar", "bool", BuildConfig.PLATFORM_TYPE);
        return identifier > 0 && this.context.getResources().getBoolean(identifier);
    }

    public final long getAppUsedMemory() {
        ActivityManager activityManager = this.activityManager;
        Debug.MemoryInfo[] processMemoryInfo = activityManager != null ? activityManager.getProcessMemoryInfo(new int[]{Process.myPid()}) : null;
        int i10 = 0;
        if (processMemoryInfo != null) {
            C4073c g8 = A.g(processMemoryInfo);
            while (g8.hasNext()) {
                Debug.MemoryInfo memoryInfo = (Debug.MemoryInfo) g8.next();
                i10 = memoryInfo.getTotalPrivateClean() + memoryInfo.getTotalPrivateDirty();
            }
        }
        return i10 / 1024;
    }

    public final String getAppVersion() {
        String str;
        try {
            str = this.packageManager.getPackageInfo(this.context.getPackageName(), 0).versionName;
            Intrinsics.c(str, "pInfo.versionName");
        } catch (Exception unused) {
            str = "";
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z5 = false;
        while (i10 <= length) {
            boolean z6 = Intrinsics.e(str.charAt(!z5 ? i10 : length), 32) <= 0;
            if (z5) {
                if (!z6) {
                    break;
                }
                length--;
            } else if (z6) {
                i10++;
            } else {
                z5 = true;
            }
        }
        return Intrinsics.areEqual(str.subSequence(i10, length + 1).toString(), "") ? "1.0.0" : str;
    }

    public final int getAuthentication() {
        Object systemService = this.context.getSystemService("keyguard");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((KeyguardManager) systemService).isKeyguardSecure() ? 1 : 0;
    }

    public final long getAvailableDiskSpace() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
        return (statFs.getBlockSizeLong() * statFs.getBlockCountLong()) / SentryOptions.MAX_EVENT_SIZE_BYTES;
    }

    public final long getAvailableMemory() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = this.activityManager;
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        return memoryInfo.totalMem / SentryOptions.MAX_EVENT_SIZE_BYTES;
    }

    public final float getBatteryLevel() {
        int i10;
        int i11;
        Intent registerReceiver = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            i10 = registerReceiver.getIntExtra("level", -1);
            i11 = registerReceiver.getIntExtra("scale", -1);
        } else {
            i10 = 0;
            i11 = 0;
        }
        return i10 / i11;
    }

    public final int getBatteryStatus() {
        Intent registerReceiver = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("status", 1);
        }
        return 0;
    }

    public final String getBuildVersion() {
        try {
            PackageInfo packageInfo = this.packageManager.getPackageInfo(this.context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        } catch (Exception e10) {
            d4.a("Failed retrieving build version", e10);
            return "0";
        }
    }

    public final int getDensity() {
        return this.context.getResources().getDisplayMetrics().densityDpi;
    }

    public final String getDevice() {
        return Build.MANUFACTURER + ' ' + Build.MODEL;
    }

    public final float getFontScale() {
        return this.context.getResources().getConfiguration().fontScale;
    }

    public final long getFreeDiskSpace() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
        return (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong()) / SentryOptions.MAX_EVENT_SIZE_BYTES;
    }

    public final String getLocale() {
        Locale locale = Locale.getDefault();
        Intrinsics.c(locale, "getDefault()");
        return z3.a(locale);
    }

    public final String getNetworkType() {
        String value;
        Network activeNetwork = this.connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            String value2 = NetworkType.OFFLINE.getValue();
            Intrinsics.c(value2, "OFFLINE.value");
            return value2;
        }
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            String value3 = NetworkType.OFFLINE.getValue();
            Intrinsics.c(value3, "OFFLINE.value");
            return value3;
        }
        if (networkCapabilities.hasTransport(1)) {
            value = NetworkType.WIFI.getValue();
        } else {
            if (networkCapabilities.hasTransport(0)) {
                return "0";
            }
            value = NetworkType.OFFLINE.getValue();
        }
        Intrinsics.c(value, "{\n            val nw = c…e\n            }\n        }");
        return value;
    }

    public final int getNfcStatus() {
        Object systemService = this.context.getSystemService("nfc");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.nfc.NfcManager");
        NfcAdapter defaultAdapter = ((NfcManager) systemService).getDefaultAdapter();
        if (defaultAdapter == null) {
            return 0;
        }
        if (defaultAdapter.isEnabled()) {
            return 1;
        }
        return !defaultAdapter.isEnabled() ? 2 : 0;
    }

    public final String getOS() {
        return "Android";
    }

    public final String getOSVersion() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.c(RELEASE, "RELEASE");
        return RELEASE;
    }

    public final int getOrientation() {
        return this.windowManager.getDefaultDisplay().getRotation();
    }

    public final String getPackageName() {
        String packageName = this.context.getPackageName();
        Intrinsics.c(packageName, "context.packageName");
        return packageName;
    }

    public final ArrayList<Permission> getPermissions() {
        ArrayList<Permission> a2 = w5.a(this.context);
        Intrinsics.c(a2, "getDangerousPermissions(context)");
        return a2;
    }

    public final String getPlatform() {
        return "Android";
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r3 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getSSID() {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            java.lang.String r2 = ""
            if (r0 < r1) goto L34
            android.net.ConnectivityManager r0 = r4.connectivityManager
            android.net.Network r0 = r0.getActiveNetwork()
            android.net.ConnectivityManager r1 = r4.connectivityManager
            android.net.NetworkCapabilities r0 = r1.getNetworkCapabilities(r0)
            if (r0 == 0) goto L32
            r1 = 1
            boolean r3 = r0.hasTransport(r1)
            if (r3 != r1) goto L32
            android.net.TransportInfo r0 = r0.getTransportInfo()
            boolean r1 = r0 instanceof android.net.wifi.WifiInfo
            r3 = 0
            if (r1 == 0) goto L29
            android.net.wifi.WifiInfo r0 = (android.net.wifi.WifiInfo) r0
            goto L2a
        L29:
            r0 = r3
        L2a:
            if (r0 == 0) goto L30
            java.lang.String r3 = r0.getSSID()
        L30:
            if (r3 != 0) goto L3e
        L32:
            r3 = r2
            goto L3e
        L34:
            android.net.wifi.WifiManager r0 = r4.wifiManager
            android.net.wifi.WifiInfo r0 = r0.getConnectionInfo()
            java.lang.String r3 = r0.getSSID()
        L3e:
            java.lang.String r0 = "<unknown ssid>"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L47
            return r2
        L47:
            java.lang.String r0 = "ssid"
            kotlin.jvm.internal.Intrinsics.c(r3, r0)
            java.lang.String r0 = "\""
            java.lang.String r0 = kotlin.text.p.k1(r3, r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo.getSSID():java.lang.String");
    }

    public final String getScreenHeight() {
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
            Intrinsics.c(bounds, "windowManager.currentWindowMetrics.bounds");
            return String.valueOf(bounds.height());
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.heightPixels;
        if (hasNavBar()) {
            i10 += getNavigationBarHeight(this.windowManager);
        }
        return String.valueOf(i10);
    }

    public final String getScreenWidth() {
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
            Intrinsics.c(bounds, "windowManager.currentWindowMetrics.bounds");
            return String.valueOf(bounds.width());
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return String.valueOf(displayMetrics.widthPixels);
    }

    public final String getTimeZone() {
        String id2 = TimeZone.getDefault().getID();
        Intrinsics.c(id2, "getDefault().id");
        return id2;
    }

    public final long getUsedDiskSpace() {
        return getAvailableDiskSpace() - getFreeDiskSpace();
    }

    public final double getUsedMemory() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = this.activityManager;
        Intrinsics.checkNotNull(activityManager);
        activityManager.getMemoryInfo(memoryInfo);
        return (memoryInfo.totalMem / SentryOptions.MAX_EVENT_SIZE_BYTES) - (memoryInfo.availMem / SentryOptions.MAX_EVENT_SIZE_BYTES);
    }

    public final boolean isPowerSaveModeEnabled() {
        return this.powerManager.isPowerSaveMode();
    }
}
