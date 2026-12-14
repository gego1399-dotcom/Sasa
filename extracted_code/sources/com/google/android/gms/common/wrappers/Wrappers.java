package com.google.android.gms.common.wrappers;

import android.content.Context;

/* loaded from: classes.dex */
public class Wrappers {

    /* renamed from: b, reason: collision with root package name */
    public static final Wrappers f29281b = new Wrappers();

    /* renamed from: a, reason: collision with root package name */
    public PackageManagerWrapper f29282a = null;

    public static PackageManagerWrapper packageManager(Context context) {
        PackageManagerWrapper packageManagerWrapper;
        Wrappers wrappers = f29281b;
        synchronized (wrappers) {
            try {
                if (wrappers.f29282a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    wrappers.f29282a = new PackageManagerWrapper(context);
                }
                packageManagerWrapper = wrappers.f29282a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return packageManagerWrapper;
    }
}
