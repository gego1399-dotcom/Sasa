package com.shakebugs.shake.internal;

import android.util.Log;
import com.shakebugs.shake.LogLevel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d4 {

    /* renamed from: a, reason: collision with root package name */
    public static final d4 f40394a = new d4();

    private d4() {
    }

    public static final boolean a() {
        return false;
    }

    public static final void b(String msg) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            n.a(LogLevel.ERROR, msg);
        }
        Log.e("Shake", msg);
    }

    public static final void c(String msg) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            n.a(LogLevel.INFO, msg);
        }
    }

    public static final void d(String msg) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            n.a(LogLevel.WARN, msg);
        }
        Log.w("Shake", msg);
    }

    public static final void a(String msg) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            n.a(LogLevel.DEBUG, msg);
        }
        a();
    }

    public static final void c(String msg, Throwable th2) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            LogLevel logLevel = LogLevel.ERROR;
            StringBuilder v10 = Rh.C.v("\n     ", msg, "\n     ");
            v10.append(Log.getStackTraceString(th2));
            v10.append("\n     ");
            n.a(logLevel, kotlin.text.l.Y0(v10.toString()));
        }
    }

    public static final void b(String msg, Throwable th2) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            LogLevel logLevel = LogLevel.ERROR;
            StringBuilder v10 = Rh.C.v("\n     ", msg, "\n     ");
            v10.append(Log.getStackTraceString(th2));
            v10.append("\n     ");
            n.a(logLevel, kotlin.text.l.Y0(v10.toString()));
        }
        Log.e("Shake", msg, th2);
    }

    public static final void a(String msg, Throwable th2) {
        Intrinsics.d(msg, "msg");
        o3 n = t7.n();
        if (n != null) {
            LogLevel logLevel = LogLevel.DEBUG;
            StringBuilder v10 = Rh.C.v("\n     ", msg, "\n     ");
            v10.append(Log.getStackTraceString(th2));
            v10.append("\n     ");
            n.a(logLevel, kotlin.text.l.Y0(v10.toString()));
        }
        a();
    }
}
