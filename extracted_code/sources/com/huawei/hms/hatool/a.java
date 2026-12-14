package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static z0 f34185a;

    private static synchronized z0 a() {
        z0 z0Var;
        synchronized (a.class) {
            try {
                if (f34185a == null) {
                    f34185a = q.c().b();
                }
                z0Var = f34185a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z0Var;
    }

    public static void b(int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a() == null || !q1.b().a()) {
            return;
        }
        if (i10 == 1 || i10 == 0) {
            f34185a.b(i10, str, linkedHashMap);
            return;
        }
        v.d("hmsSdk", "Data type no longer collects range.type: " + i10);
    }

    public static void c() {
        if (a() == null || !q1.b().a()) {
            return;
        }
        f34185a.a(-1);
    }

    public static void a(int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a() == null || !q1.b().a()) {
            return;
        }
        if (i10 == 1 || i10 == 0) {
            f34185a.a(i10, str, linkedHashMap);
            return;
        }
        v.d("hmsSdk", "Data type no longer collects range.type: " + i10);
    }

    public static boolean b() {
        return q.c().a();
    }

    @Deprecated
    public static void a(Context context, String str, String str2) {
        if (a() != null) {
            f34185a.a(context, str, str2);
        }
    }
}
