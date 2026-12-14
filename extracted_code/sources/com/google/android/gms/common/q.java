package com.google.android.gms.common;

import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes3.dex */
public class q {

    /* renamed from: d, reason: collision with root package name */
    public static final q f29158d = new q(3, null, null, true);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29159a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29160b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f29161c;

    public q(int i10, String str, Throwable th2, boolean z5) {
        this.f29159a = z5;
        this.f29160b = str;
        this.f29161c = th2;
    }

    public static q b(String str) {
        return new q(1, str, null, false);
    }

    public static q c(String str, Exception exc) {
        return new q(1, str, exc, false);
    }

    public static q e(int i10) {
        return new q(i10, null, null, true);
    }

    public static q f(int i10, String str, PackageManager.NameNotFoundException nameNotFoundException) {
        return new q(i10, str, nameNotFoundException, false);
    }

    public void a() {
    }

    public final void d() {
        if (this.f29159a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f29161c != null) {
            a();
        } else {
            a();
        }
    }
}
