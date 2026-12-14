package ej;

import com.google.android.gms.internal.auth.AbstractC2083t;

/* loaded from: classes4.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f44231a;

    static {
        boolean z5 = true;
        try {
            String property = System.getProperty("rx3.purge-enabled");
            if (property != null) {
                z5 = "true".equals(property);
            }
        } catch (Throwable th2) {
            AbstractC2083t.O(th2);
        }
        f44231a = z5;
    }
}
