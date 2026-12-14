package ug;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final Context f55530a;

    /* renamed from: b, reason: collision with root package name */
    public final int f55531b;

    /* renamed from: c, reason: collision with root package name */
    public final int f55532c;

    /* renamed from: d, reason: collision with root package name */
    public Activity f55533d;

    /* renamed from: e, reason: collision with root package name */
    public ai.i f55534e;

    /* renamed from: f, reason: collision with root package name */
    public ai.i f55535f;

    public F(Context context, int i10, int i11) {
        Intrinsics.d(context, "context");
        this.f55530a = context;
        this.f55531b = i10;
        this.f55532c = i11;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (d("android.permission.ACCESS_FINE_LOCATION")) {
            if (!c("android.permission.ACCESS_FINE_LOCATION")) {
                arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                return arrayList;
            }
        } else if (d("android.permission.ACCESS_COARSE_LOCATION") && !c("android.permission.ACCESS_COARSE_LOCATION")) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    public final ArrayList b(boolean z5) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 31) {
            if (!c("android.permission.BLUETOOTH")) {
                arrayList.add("android.permission.BLUETOOTH");
            }
            arrayList.addAll(a());
            return arrayList;
        }
        if (!c("android.permission.BLUETOOTH_SCAN")) {
            arrayList.add("android.permission.BLUETOOTH_SCAN");
        }
        if (!c("android.permission.BLUETOOTH_CONNECT")) {
            arrayList.add("android.permission.BLUETOOTH_CONNECT");
        }
        if (z5) {
            arrayList.addAll(a());
        }
        return arrayList;
    }

    public final boolean c(String str) {
        return F1.b.c(this.f55530a, str) == 0;
    }

    public final boolean d(String str) {
        Context context = this.f55530a;
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                if (ArraysKt.s(strArr, str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            Log.e("PermissionHandler", "Error checking permission in manifest: " + e10.getMessage());
            return false;
        }
    }

    public final C4946s e(boolean z5) {
        int i10 = Build.VERSION.SDK_INT;
        ArrayList arrayList = new ArrayList();
        boolean z6 = d("android.permission.ACCESS_FINE_LOCATION") || d("android.permission.ACCESS_COARSE_LOCATION");
        if (i10 >= 31) {
            if (!d("android.permission.BLUETOOTH_SCAN")) {
                arrayList.add("android.permission.BLUETOOTH_SCAN");
            }
            if (!d("android.permission.BLUETOOTH_CONNECT")) {
                arrayList.add("android.permission.BLUETOOTH_CONNECT");
            }
            if (z5 && !z6) {
                arrayList.add("android.permission.ACCESS_FINE_LOCATION or android.permission.ACCESS_COARSE_LOCATION");
            }
        } else {
            if (!d("android.permission.BLUETOOTH")) {
                arrayList.add("android.permission.BLUETOOTH");
            }
            if (!z6) {
                arrayList.add("android.permission.ACCESS_FINE_LOCATION or android.permission.ACCESS_COARSE_LOCATION");
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return S.a(Q.f55573d, "Required permissions are not declared in AndroidManifest.xml", "Missing permissions: " + CollectionsKt.T(arrayList, ", ", null, null, null, 62) + ". Please add these permissions to your AndroidManifest.xml file. See README.md for more information.");
    }
}
