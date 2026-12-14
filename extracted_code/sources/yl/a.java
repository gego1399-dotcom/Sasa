package Yl;

import A2.k;
import android.os.Trace;
import j0.f;

/* loaded from: classes.dex */
public abstract class a implements AutoCloseable {
    public static String a(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void b(String str) {
        if (str.length() > 127) {
            str = f.h(str.substring(0, 124), "...");
        }
        Trace.beginSection(str);
    }

    public static void c(String str) {
        Trace.beginSection(k.c0(a(str)));
    }
}
