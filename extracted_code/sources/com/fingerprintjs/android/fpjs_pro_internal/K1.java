package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Build;

/* loaded from: classes3.dex */
public abstract class K1 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f27222a;

    static {
        f27222a = Build.VERSION.SDK_INT >= 35 ? "content://com.google.android.gsf.gservices/prefix" : "content://com.google.android.gsf.gservices";
    }
}
