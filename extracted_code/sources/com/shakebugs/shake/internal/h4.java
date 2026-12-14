package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h4 {

    /* renamed from: a, reason: collision with root package name */
    public static final h4 f40587a = new h4();

    private h4() {
    }

    public final Integer a(Context context, String key) {
        Intrinsics.d(context, "context");
        Intrinsics.d(key, "key");
        try {
            Bundle a2 = a(context);
            if (a2 == null || !a2.containsKey(key)) {
                return null;
            }
            return Integer.valueOf(a2.getInt(key));
        } catch (Exception unused) {
            return null;
        }
    }

    private final Bundle a(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.c(applicationInfo, "context.packageManager.g…T_META_DATA\n            )");
            return applicationInfo.metaData;
        } catch (Exception unused) {
            return null;
        }
    }
}
