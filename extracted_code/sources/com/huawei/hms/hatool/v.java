package com.huawei.hms.hatool;

/* loaded from: classes4.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static m0 f34363a = new m0();

    public static void a(int i10) {
        f34363a.a(i10);
    }

    public static void b(String str, String str2) {
        if (!b() || str == null || str2 == null) {
            return;
        }
        f34363a.b(6, str, str2);
    }

    public static void c(String str, String str2) {
        if (!c() || str == null || str2 == null) {
            return;
        }
        f34363a.b(4, str, str2);
    }

    public static void d(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f34363a.b(4, str, str2);
    }

    public static void e(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f34363a.b(5, str, str2);
    }

    public static void f(String str, String str2) {
        if (!d() || str == null || str2 == null) {
            return;
        }
        f34363a.b(5, str, str2);
    }

    public static void a(String str, String str2) {
        if (!a() || str == null || str2 == null) {
            return;
        }
        f34363a.b(3, str, str2);
    }

    public static void b(String str, String str2, Object... objArr) {
        d(str, String.format(str2, objArr));
    }

    private static boolean c() {
        return f34363a.b(4);
    }

    private static boolean d() {
        return f34363a.b(5);
    }

    public static void a(String str, String str2, Object... objArr) {
        if (!c() || str == null || str2 == null) {
            return;
        }
        f34363a.b(4, str, String.format(str2, objArr));
    }

    private static boolean b() {
        return f34363a.b(6);
    }

    private static boolean a() {
        return f34363a.b(3);
    }
}
