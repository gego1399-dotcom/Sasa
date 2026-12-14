package com.huawei.hms.base.log;

import android.os.Process;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private String f33743b;

    /* renamed from: c, reason: collision with root package name */
    private String f33744c;

    /* renamed from: d, reason: collision with root package name */
    private int f33745d;

    /* renamed from: g, reason: collision with root package name */
    private String f33748g;

    /* renamed from: h, reason: collision with root package name */
    private int f33749h;

    /* renamed from: i, reason: collision with root package name */
    private int f33750i;

    /* renamed from: j, reason: collision with root package name */
    private int f33751j;

    /* renamed from: a, reason: collision with root package name */
    private final StringBuilder f33742a = new StringBuilder();

    /* renamed from: e, reason: collision with root package name */
    private long f33746e = 0;

    /* renamed from: f, reason: collision with root package name */
    private long f33747f = 0;

    public e(int i10, String str, int i11, String str2) {
        this.f33744c = "HMS";
        this.f33751j = i10;
        this.f33743b = str;
        this.f33745d = i11;
        if (str2 != null) {
            this.f33744c = str2;
        }
        b();
    }

    public static String a(int i10) {
        return i10 != 3 ? i10 != 4 ? i10 != 5 ? i10 != 6 ? String.valueOf(i10) : "E" : "W" : "I" : "D";
    }

    private e b() {
        this.f33746e = System.currentTimeMillis();
        Thread currentThread = Thread.currentThread();
        this.f33747f = currentThread.getId();
        this.f33749h = Process.myPid();
        StackTraceElement[] stackTrace = currentThread.getStackTrace();
        int length = stackTrace.length;
        int i10 = this.f33751j;
        if (length > i10) {
            StackTraceElement stackTraceElement = stackTrace[i10];
            this.f33748g = stackTraceElement.getFileName();
            this.f33750i = stackTraceElement.getLineNumber();
        }
        return this;
    }

    public String c() {
        StringBuilder sb2 = new StringBuilder();
        b(sb2);
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        b(sb2);
        a(sb2);
        return sb2.toString();
    }

    public <T> e a(T t9) {
        this.f33742a.append(t9);
        return this;
    }

    public e a(Throwable th2) {
        a((e) '\n').a((e) Log.getStackTraceString(th2));
        return this;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        a(sb2);
        return sb2.toString();
    }

    private StringBuilder b(StringBuilder sb2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb2.append('[');
        sb2.append(simpleDateFormat.format(Long.valueOf(this.f33746e)));
        String a2 = a(this.f33745d);
        sb2.append(' ');
        sb2.append(a2);
        sb2.append('/');
        sb2.append(this.f33744c);
        sb2.append('/');
        sb2.append(this.f33743b);
        sb2.append(' ');
        sb2.append(this.f33749h);
        sb2.append(':');
        sb2.append(this.f33747f);
        sb2.append(' ');
        sb2.append(this.f33748g);
        sb2.append(':');
        sb2.append(this.f33750i);
        sb2.append(']');
        return sb2;
    }

    private StringBuilder a(StringBuilder sb2) {
        sb2.append(' ');
        sb2.append(this.f33742a.toString());
        return sb2;
    }
}
