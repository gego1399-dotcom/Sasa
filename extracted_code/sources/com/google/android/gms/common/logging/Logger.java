package com.google.android.gms.common.logging;

import android.util.Log;
import com.google.android.gms.common.internal.GmsLogger;
import java.util.Locale;

/* loaded from: classes3.dex */
public class Logger {

    /* renamed from: a, reason: collision with root package name */
    public final String f29124a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29125b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29126c;

    public Logger(String str, String... strArr) {
        String sb2;
        if (strArr.length == 0) {
            sb2 = "";
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('[');
            for (String str2 : strArr) {
                if (sb3.length() > 1) {
                    sb3.append(",");
                }
                sb3.append(str2);
            }
            sb3.append("] ");
            sb2 = sb3.toString();
        }
        this.f29125b = sb2;
        this.f29124a = str;
        new GmsLogger(str);
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f29124a, i10)) {
            i10++;
        }
        this.f29126c = i10;
    }

    public void d(String str, Object... objArr) {
        if (isLoggable(3)) {
            format(str, objArr);
        }
    }

    public void e(String str, Throwable th2, Object... objArr) {
        Log.e(this.f29124a, format(str, objArr), th2);
    }

    public String format(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f29125b.concat(str);
    }

    public String getTag() {
        return this.f29124a;
    }

    public void i(String str, Object... objArr) {
        format(str, objArr);
    }

    public boolean isLoggable(int i10) {
        return this.f29126c <= i10;
    }

    public void v(String str, Throwable th2, Object... objArr) {
        if (isLoggable(2)) {
            format(str, objArr);
        }
    }

    public void w(String str, Object... objArr) {
        Log.w(this.f29124a, format(str, objArr));
    }

    public void wtf(String str, Throwable th2, Object... objArr) {
        Log.wtf(this.f29124a, format(str, objArr), th2);
    }

    public void e(String str, Object... objArr) {
        Log.e(this.f29124a, format(str, objArr));
    }

    public void wtf(Throwable th2) {
        Log.wtf(this.f29124a, th2);
    }

    public void v(String str, Object... objArr) {
        if (isLoggable(2)) {
            format(str, objArr);
        }
    }
}
