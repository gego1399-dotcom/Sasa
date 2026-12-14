package com.huawei.hms.common.util;

import Rh.C;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import j0.f;
import java.io.IOException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class Logger {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f33885a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final String f33886b = "Logger";

    /* renamed from: c, reason: collision with root package name */
    private static final String f33887c = "|";

    /* renamed from: d, reason: collision with root package name */
    private static final int f33888d = 8;

    /* renamed from: e, reason: collision with root package name */
    private static final int f33889e = 20;

    /* renamed from: f, reason: collision with root package name */
    private static final String f33890f = "dynamic-api_";

    public static class b extends Throwable {

        /* renamed from: a, reason: collision with root package name */
        private static final long f33891a = 7129050843360571879L;

        /* renamed from: b, reason: collision with root package name */
        private String f33892b;

        /* renamed from: c, reason: collision with root package name */
        private Throwable f33893c;

        /* renamed from: d, reason: collision with root package name */
        private Throwable f33894d;

        private b(Throwable th2) {
            this.f33894d = th2;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th2 = this.f33893c;
            if (th2 == this) {
                return null;
            }
            return th2;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f33892b;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th2 = this.f33894d;
            if (th2 == null) {
                return "";
            }
            String name = th2.getClass().getName();
            if (this.f33892b == null) {
                return name;
            }
            String concat = name.concat(": ");
            if (this.f33892b.startsWith(concat)) {
                return this.f33892b;
            }
            StringBuilder m = f.m(concat);
            m.append(this.f33892b);
            return m.toString();
        }

        public void a(String str) {
            this.f33892b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Throwable th2) {
            this.f33893c = th2;
        }
    }

    private static int a(int i10, String str, String str2) {
        return Log.println(i10, a(str), a(str2, 7));
    }

    public static String anonymizeMessage(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            if (i10 % 2 == 1) {
                charArray[i10] = '*';
            }
        }
        return new String(charArray);
    }

    public static void d(String str, Object obj) {
        println(3, str, obj);
    }

    public static void e(String str, Object obj) {
        println(6, str, obj);
    }

    public static String format(String str, Object... objArr) {
        return str == null ? "" : String.format(Locale.ROOT, str, objArr);
    }

    public static void i(String str, Object obj) {
        println(4, str, obj);
    }

    public static boolean isLoggable(int i10) {
        return Log.isLoggable(f33890f, i10);
    }

    public static void println(int i10, String str, Object obj) {
        if (i10 >= 3 && isLoggable(i10)) {
            a(i10, str, obj == null ? "null" : obj.toString());
        }
    }

    public static void v(String str, Object obj) {
        println(2, str, obj);
    }

    public static void w(String str, Object obj) {
        println(5, str, obj);
    }

    private static String a(int i10) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length <= i10) {
            return "";
        }
        StackTraceElement stackTraceElement = stackTrace[i10];
        return Process.myPid() + "-" + Process.myTid() + "|" + stackTraceElement.getFileName() + "|" + stackTraceElement.getClassName() + "|" + stackTraceElement.getMethodName() + "|" + stackTraceElement.getLineNumber();
    }

    public static void d(String str, String str2, Object... objArr) {
        println(3, str, str2, objArr);
    }

    public static void e(String str, String str2, Throwable th2) {
        Log.e(a(str), a(str2, 5), a(th2));
    }

    public static void i(String str, String str2, Object... objArr) {
        println(4, str, str2, objArr);
    }

    public static void println(int i10, String str, String str2, Object... objArr) {
        if (i10 < 3) {
            return;
        }
        if (str2 == null) {
            Log.w(f33886b, "format is null, not log");
            return;
        }
        try {
            if (isLoggable(i10)) {
                a(i10, str, format(str2, objArr));
            }
        } catch (IllegalFormatException e10) {
            w(f33886b, "log format error".concat(str2), e10);
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        println(2, str, str2, objArr);
    }

    public static void w(String str, String str2, Throwable th2) {
        Log.w(a(str), a(str2, 5), a(th2));
    }

    private static String a(String str) {
        return C.p(f33890f, str);
    }

    public static void e(String str, String str2, Object... objArr) {
        println(6, str, str2, objArr);
    }

    public static void w(String str, String str2, Object... objArr) {
        println(5, str, str2, objArr);
    }

    private static String a(String str, int i10) {
        if (!TextUtils.isEmpty(str)) {
            return C.u(new StringBuilder(), a(i10), "|", str);
        }
        return a(i10);
    }

    private static Throwable a(Throwable th2) {
        if (isLoggable(3)) {
            return th2;
        }
        if (th2 == null) {
            return null;
        }
        int i10 = ((th2 instanceof IOException) || (th2 instanceof JSONException)) ? 8 : f33889e;
        b bVar = new b(th2);
        StackTraceElement[] stackTrace = bVar.getStackTrace();
        if (stackTrace.length > i10) {
            bVar.setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i10));
        } else {
            bVar.setStackTrace(stackTrace);
        }
        bVar.a(anonymizeMessage(th2.getMessage()));
        Throwable cause = th2.getCause();
        b bVar2 = bVar;
        while (cause != null) {
            b bVar3 = new b(cause);
            bVar3.a(anonymizeMessage(cause.getMessage()));
            bVar2.a(bVar3);
            cause = cause.getCause();
            bVar2 = bVar3;
        }
        return bVar;
    }
}
