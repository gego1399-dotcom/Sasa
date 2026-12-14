package com.google.android.gms.common.internal;

import android.util.Log;

/* loaded from: classes3.dex */
public final class GmsLogger {

    /* renamed from: a, reason: collision with root package name */
    public final String f29055a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29056b;

    public GmsLogger(String str) {
        this(str, null);
    }

    public final String a(String str) {
        String str2 = this.f29056b;
        return str2 == null ? str : str2.concat(str);
    }

    public boolean canLog(int i10) {
        return Log.isLoggable(this.f29055a, i10);
    }

    public boolean canLogPii() {
        return false;
    }

    public void d(String str, String str2) {
        if (canLog(3)) {
            a(str2);
        }
    }

    public void e(String str, String str2) {
        if (canLog(6)) {
            Log.e(str, a(str2));
        }
    }

    public void efmt(String str, String str2, Object... objArr) {
        if (canLog(6)) {
            String format = String.format(str2, objArr);
            String str3 = this.f29056b;
            if (str3 != null) {
                format = str3.concat(format);
            }
            Log.e(str, format);
        }
    }

    public void i(String str, String str2) {
        if (canLog(4)) {
            a(str2);
        }
    }

    public void pii(String str, String str2) {
    }

    public void v(String str, String str2) {
        if (canLog(2)) {
            a(str2);
        }
    }

    public void w(String str, String str2) {
        if (canLog(5)) {
            Log.w(str, a(str2));
        }
    }

    public void wfmt(String str, String str2, Object... objArr) {
        if (canLog(5)) {
            String format = String.format(str2, objArr);
            String str3 = this.f29056b;
            if (str3 != null) {
                format = str3.concat(format);
            }
            Log.w(this.f29055a, format);
        }
    }

    public void wtf(String str, String str2, Throwable th2) {
        if (canLog(7)) {
            Log.e(str, a(str2), th2);
            Log.wtf(str, a(str2), th2);
        }
    }

    public GmsLogger(String str, String str2) {
        Preconditions.checkNotNull(str, "log tag cannot be null");
        Preconditions.checkArgument(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f29055a = str;
        this.f29056b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public void pii(String str, String str2, Throwable th2) {
    }

    public void d(String str, String str2, Throwable th2) {
        if (canLog(3)) {
            a(str2);
        }
    }

    public void e(String str, String str2, Throwable th2) {
        if (canLog(6)) {
            Log.e(str, a(str2), th2);
        }
    }

    public void i(String str, String str2, Throwable th2) {
        if (canLog(4)) {
            a(str2);
        }
    }

    public void v(String str, String str2, Throwable th2) {
        if (canLog(2)) {
            a(str2);
        }
    }

    public void w(String str, String str2, Throwable th2) {
        if (canLog(5)) {
            Log.w(str, a(str2), th2);
        }
    }
}
