package com.huawei.hms.hatool;

import java.util.Map;

/* loaded from: classes4.dex */
public abstract class a1 {
    public static void a(String str, String str2, long j10) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            h6.a(j10);
        }
    }

    public static int b(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.d();
        }
        return 7;
    }

    public static boolean c(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.g();
        }
        return true;
    }

    public static String d(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.f() : "";
    }

    public static boolean e(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.i();
        }
        return false;
    }

    public static String f(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.h() : "";
    }

    public static String g(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.n() : "";
    }

    private static s0 h(String str, String str2) {
        l1 a2 = s.c().a(str);
        if (a2 == null) {
            return null;
        }
        if (!"alltype".equals(str2)) {
            return a2.a(str2);
        }
        s0 a10 = a2.a("oper");
        return a10 == null ? a2.a("maint") : a10;
    }

    public static Map<String, String> i(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.k();
        }
        return null;
    }

    public static long j(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.l();
        }
        return 0L;
    }

    public static int k(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.b();
        }
        return 10;
    }

    public static String l(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.o() : "";
    }

    public static String m(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.q() : "";
    }

    public static String n(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.m() : "";
    }

    public static String o(String str, String str2) {
        s0 h6 = h(str, str2);
        return h6 != null ? h6.p() : "";
    }

    public static boolean a(String str, String str2) {
        s0 h6 = h(str, str2);
        if (h6 != null) {
            return h6.a();
        }
        return true;
    }
}
