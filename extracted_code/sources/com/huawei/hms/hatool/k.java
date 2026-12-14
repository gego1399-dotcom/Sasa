package com.huawei.hms.hatool;

import android.util.Pair;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class k extends u0 {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34279a;

        static {
            int[] iArr = new int[d0.values().length];
            f34279a = iArr;
            try {
                iArr[d0.SN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34279a[d0.IMEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34279a[d0.UDID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static f0 a(String str, String str2, String str3, String str4) {
        f0 a2 = u0.a(str, str2, str3, str4);
        String a10 = j.a().a(a1.c(str2, str3));
        long currentTimeMillis = System.currentTimeMillis();
        String b7 = Cf.a.b(q0.f() + a10 + currentTimeMillis);
        a2.f(String.valueOf(currentTimeMillis));
        a2.g(b7);
        return a2;
    }

    public static Map<String, String> b(String str, String str2, String str3) {
        Map<String, String> c2 = u0.c(str, str3);
        Map<String, String> i10 = a1.i(str, str2);
        if (i10 == null) {
            return c2;
        }
        c2.putAll(i10);
        return c2;
    }

    public static h1 a(List<b1> list, String str, String str2, String str3, String str4) {
        v.c("hmsSdk", "generate UploadData");
        h1 b7 = u0.b(str, str2);
        if (b7 == null) {
            return null;
        }
        b7.a(a(m1.d().a(), str, str2, str3));
        b7.a(a(str, str2));
        b7.a(a(str2, str, str4));
        b7.a(a1.g(str, str2));
        b7.a(list);
        return b7;
    }

    public static l a(String str, String str2) {
        l a2 = u0.a(str, str2);
        i c2 = j.a().c(str, str2);
        a2.g(j.a().a(a1.c(str, str2)));
        a2.f(a1.o(str, str2));
        a2.c(j.a().f(str, str2));
        int i10 = a.f34279a[c2.a().ordinal()];
        if (i10 == 1) {
            a2.d(c2.b());
            return a2;
        }
        if (i10 == 2) {
            a2.b(c2.b());
            return a2;
        }
        if (i10 != 3) {
            return a2;
        }
        a2.e(c2.b());
        return a2;
    }

    public static y0 a(String str, String str2, String str3) {
        y0 a2 = u0.a(str, str2, str3);
        Pair<String, String> e10 = j.a().e(str2, str);
        a2.f((String) e10.first);
        a2.g((String) e10.second);
        a2.h(o.b());
        a2.d(j.a().d(str2, str));
        return a2;
    }
}
