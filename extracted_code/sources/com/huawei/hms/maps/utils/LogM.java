package com.huawei.hms.maps.utils;

import android.text.TextUtils;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class LogM {

    /* renamed from: a, reason: collision with root package name */
    private static StringBuffer f34756a = new StringBuffer();

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f34757b = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f34758c = Log.isLoggable("HmsMapSite", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f34759d = Log.isLoggable("HmsMapSite", 3);

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f34760e = Log.isLoggable("HmsMapSite", 4);

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f34761f = Log.isLoggable("HmsMapSite", 5);

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f34762g = Log.isLoggable("HmsMapSite", 6);

    private LogM() {
    }

    private static String a(long j10) {
        return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss SSS").format(new Date(j10));
    }

    public static void d(String str, String str2) {
        if (f34759d) {
            d(str, str2, (Throwable) null, false);
        }
    }

    public static void e(String str, String str2) {
        if (f34762g) {
            e(str, str2, (Throwable) null, false);
        }
    }

    public static String getErrLog() {
        if (f34756a.length() <= 0) {
            return "";
        }
        String stringBuffer = f34756a.toString();
        f34756a.setLength(0);
        return stringBuffer;
    }

    public static String getLogMsg(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(maf.a(str2));
        }
        return sb2.toString();
    }

    public static void i(String str, String str2) {
        if (f34760e) {
            i(str, str2, (Throwable) null, false);
        }
    }

    public static void v(String str, String str2) {
        if (f34758c) {
            maf.a(a(str), str2);
        }
    }

    public static void w(String str, String str2) {
        if (f34761f) {
            w(str, str2, (Throwable) null, false);
        }
    }

    private static String a(String str) {
        if (str == null) {
            return "HmsMapKit";
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return "HmsMapKit_" + str + "_" + (stackTrace.length > 5 ? stackTrace[5].getLineNumber() : 0);
    }

    public static void d(String str, String str2, String str3) {
        if (f34759d) {
            d(str, str2, str3, (Throwable) null);
        }
    }

    public static void e(String str, String str2, String str3) {
        if (f34762g) {
            e(str, str2, str3, (Throwable) null);
        }
    }

    public static void i(String str, String str2, String str3) {
        if (f34760e) {
            i(str, str2, str3, (Throwable) null);
        }
    }

    public static void w(String str, String str2, String str3) {
        if (f34761f) {
            w(str, str2, str3, (Throwable) null);
        }
    }

    private static String a(String str, boolean z5) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z5) {
                str = maf.a(str);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static void d(String str, String str2, String str3, Throwable th2) {
        if (f34759d) {
            String a2 = a(str);
            if (th2 == null) {
                maf.a(a2, str2, str3);
            } else {
                maf.a(a2, str2, str3, th2);
            }
        }
    }

    public static void e(String str, String str2, String str3, Throwable th2) {
        String str4;
        if (f34762g) {
            String a2 = a(str);
            if (th2 == null) {
                maf.d(a2, str2, str3);
                str4 = getLogMsg(str2, str3);
            } else {
                maf.d(a2, str2, str3, th2);
                str4 = getLogMsg(str2, str3) + System.lineSeparator() + Log.getStackTraceString(maf.a(th2));
            }
            a(str, str4);
        }
    }

    public static void i(String str, String str2, String str3, Throwable th2) {
        if (f34760e) {
            String a2 = a(str);
            if (th2 == null) {
                maf.b(a2, str2, str3);
            } else {
                maf.b(a2, str2, str3, th2);
            }
        }
    }

    public static void w(String str, String str2, String str3, Throwable th2) {
        String str4;
        if (f34761f) {
            String a2 = a(str);
            if (th2 == null) {
                maf.c(a2, str2, str3);
                str4 = getLogMsg(str2, str3);
            } else {
                maf.c(a2, str2, str3, th2);
                str4 = getLogMsg(str2, str3) + System.lineSeparator() + Log.getStackTraceString(maf.a(th2));
            }
            a(str, str4);
        }
    }

    private static void a(String str, String str2) {
        StringBuffer stringBuffer;
        if (TextUtils.isEmpty(str)) {
            str = "HmsMapKit";
        }
        if (f34756a.length() == 0) {
            stringBuffer = f34756a;
        } else {
            stringBuffer = f34756a;
            stringBuffer.append(System.lineSeparator());
        }
        stringBuffer.append(a(System.currentTimeMillis()));
        stringBuffer.append(" ");
        stringBuffer.append(str);
        stringBuffer.append(":");
        stringBuffer.append(str2);
        if (f34756a.length() > 3072) {
            f34756a.setLength(0);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        if (f34759d) {
            d(str, str2, th2, false);
        }
    }

    public static void e(String str, String str2, Throwable th2, boolean z5) {
        String str3;
        if (f34762g) {
            String a2 = a(str);
            if (th2 == null) {
                maf.d(a2, str2, z5);
                str3 = a(str2, z5);
            } else {
                maf.d(a2, str2, th2, z5);
                str3 = a(str2, z5) + System.lineSeparator() + Log.getStackTraceString(maf.a(th2));
            }
            a(str, str3);
        }
    }

    public static void i(String str, String str2, Throwable th2) {
        if (f34760e) {
            i(str, str2, th2, false);
        }
    }

    public static void w(String str, String str2, Throwable th2) {
        if (f34761f) {
            w(str, str2, th2, false);
        }
    }

    public static void d(String str, String str2, Throwable th2, boolean z5) {
        if (f34759d) {
            String a2 = a(str);
            if (th2 == null) {
                maf.a(a2, str2, z5);
            } else {
                maf.a(a2, str2, th2, z5);
            }
        }
    }

    public static void e(String str, String str2, boolean z5) {
        if (f34762g) {
            e(str, str2, (Throwable) null, z5);
        }
    }

    public static void i(String str, String str2, Throwable th2, boolean z5) {
        if (f34760e) {
            String a2 = a(str);
            if (th2 == null) {
                maf.b(a2, str2, z5);
            } else {
                maf.b(a2, str2, th2, z5);
            }
        }
    }

    public static void w(String str, String str2, Throwable th2, boolean z5) {
        String str3;
        if (f34761f) {
            String a2 = a(str);
            if (th2 == null) {
                maf.c(a2, str2, z5);
                str3 = a(str2, z5);
            } else {
                maf.c(a2, str2, th2, z5);
                str3 = a(str2, z5) + System.lineSeparator() + Log.getStackTraceString(maf.a(th2));
            }
            a(str, str3);
        }
    }

    public static void d(String str, String str2, boolean z5) {
        if (f34759d) {
            d(str, str2, (Throwable) null, z5);
        }
    }

    public static void i(String str, String str2, boolean z5) {
        if (f34760e) {
            i(str, str2, (Throwable) null, z5);
        }
    }

    public static void w(String str, String str2, boolean z5) {
        if (f34761f) {
            w(str, str2, (Throwable) null, z5);
        }
    }
}
