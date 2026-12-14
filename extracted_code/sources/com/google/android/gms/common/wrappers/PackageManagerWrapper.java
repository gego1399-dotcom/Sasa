package com.google.android.gms.common.wrappers;

import Q1.b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.util.PlatformVersion;

/* loaded from: classes.dex */
public class PackageManagerWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final Context f29280a;

    public PackageManagerWrapper(Context context) {
        this.f29280a = context;
    }

    public int checkCallingOrSelfPermission(String str) {
        return this.f29280a.checkCallingOrSelfPermission(str);
    }

    public int checkPermission(String str, String str2) {
        return this.f29280a.getPackageManager().checkPermission(str, str2);
    }

    public ApplicationInfo getApplicationInfo(String str, int i10) throws PackageManager.NameNotFoundException {
        return this.f29280a.getPackageManager().getApplicationInfo(str, i10);
    }

    public CharSequence getApplicationLabel(String str) throws PackageManager.NameNotFoundException {
        Context context = this.f29280a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public b getApplicationLabelAndIcon(String str) throws PackageManager.NameNotFoundException {
        Context context = this.f29280a;
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
        return b.a(context.getPackageManager().getApplicationLabel(applicationInfo), context.getPackageManager().getApplicationIcon(applicationInfo));
    }

    public PackageInfo getPackageInfo(String str, int i10) throws PackageManager.NameNotFoundException {
        return this.f29280a.getPackageManager().getPackageInfo(str, i10);
    }

    public String[] getPackagesForUid(int i10) {
        return this.f29280a.getPackageManager().getPackagesForUid(i10);
    }

    public boolean isCallerInstantApp() {
        String nameForUid;
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.f29280a;
        if (callingUid == myUid) {
            return InstantApps.isInstantApp(context);
        }
        if (!PlatformVersion.isAtLeastO() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }
}
