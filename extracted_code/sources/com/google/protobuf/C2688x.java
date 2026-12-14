package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2688x {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C2688x f33535a;

    /* renamed from: b, reason: collision with root package name */
    public static final C2688x f33536b;

    static {
        C2688x c2688x = new C2688x();
        Map map = Collections.EMPTY_MAP;
        f33536b = c2688x;
    }

    public static C2688x a() {
        C2688x c2688x;
        C2688x c2688x2 = f33535a;
        if (c2688x2 != null) {
            return c2688x2;
        }
        synchronized (C2688x.class) {
            try {
                c2688x = f33535a;
                if (c2688x == null) {
                    Class cls = AbstractC2686w.f33531a;
                    C2688x c2688x3 = null;
                    if (cls != null) {
                        try {
                            c2688x3 = (C2688x) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c2688x = c2688x3 != null ? c2688x3 : f33536b;
                    f33535a = c2688x;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2688x;
    }
}
