package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static volatile r f32972a;

    /* renamed from: b, reason: collision with root package name */
    public static final r f32973b;

    static {
        r rVar = new r();
        Map map = Collections.EMPTY_MAP;
        f32973b = rVar;
    }

    public static r a() {
        r rVar;
        r rVar2 = f32972a;
        if (rVar2 != null) {
            return rVar2;
        }
        synchronized (r.class) {
            try {
                rVar = f32972a;
                if (rVar == null) {
                    Class cls = AbstractC2622q.f32964a;
                    r rVar3 = null;
                    if (cls != null) {
                        try {
                            rVar3 = (r) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    rVar = rVar3 != null ? rVar3 : f32973b;
                    f32972a = rVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rVar;
    }
}
