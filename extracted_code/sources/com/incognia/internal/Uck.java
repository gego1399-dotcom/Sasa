package com.incognia.internal;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Uck {
    public static final PackageInfo b(PackageManager packageManager, String str, int i10) {
        return Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(i10)) : packageManager.getPackageInfo(str, i10);
    }

    public static final List b(PackageManager packageManager, int i10) {
        if (Build.VERSION.SDK_INT >= 33) {
            return packageManager.getInstalledPackages(PackageManager.PackageInfoFlags.of(i10));
        }
        return packageManager.getInstalledPackages(i10);
    }

    public static final List b(PackageManager packageManager, Intent intent) {
        if (Build.VERSION.SDK_INT >= 33) {
            return packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0));
        }
        return packageManager.queryIntentActivities(intent, 0);
    }
}
