package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1282p {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C1282p f21316a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1282p f21317b;

    static {
        C1282p c1282p = new C1282p();
        Map map = Collections.EMPTY_MAP;
        f21317b = c1282p;
    }

    public static C1282p a() {
        C1282p c1282p;
        X x10 = X.f21243c;
        C1282p c1282p2 = f21316a;
        if (c1282p2 != null) {
            return c1282p2;
        }
        synchronized (C1282p.class) {
            try {
                c1282p = f21316a;
                if (c1282p == null) {
                    Class cls = AbstractC1281o.f21314a;
                    C1282p c1282p3 = null;
                    if (cls != null) {
                        try {
                            c1282p3 = (C1282p) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c1282p = c1282p3 != null ? c1282p3 : f21317b;
                    f21316a = c1282p;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1282p;
    }
}
