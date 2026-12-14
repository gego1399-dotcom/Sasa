package O2;

import android.os.Build;

/* loaded from: classes3.dex */
public abstract class j implements H2.a {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f11051a;

    static {
        boolean z5;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z5 = true;
                f11051a = z5;
            }
        }
        z5 = false;
        f11051a = z5;
    }
}
