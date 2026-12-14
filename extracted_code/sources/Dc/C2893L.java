package dc;

import android.content.Context;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: dc.L, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2893L implements P {

    /* renamed from: c, reason: collision with root package name */
    public static C2893L f41953c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f41954d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final HashSet f41955e = new HashSet(Arrays.asList("GET", "HEAD", "POST", "PUT"));

    /* renamed from: a, reason: collision with root package name */
    public C2942x f41956a;

    /* renamed from: b, reason: collision with root package name */
    public S f41957b;

    public static C2893L b(Context context) {
        C2893L c2893l;
        synchronized (f41954d) {
            try {
                if (f41953c == null) {
                    if (S.f41986f == null) {
                        S.f41986f = new S(context);
                    }
                    S s6 = S.f41986f;
                    C2942x c2942x = new C2942x();
                    C2893L c2893l2 = new C2893L();
                    c2893l2.f41957b = s6;
                    c2893l2.f41956a = c2942x;
                    f41953c = c2893l2;
                }
                c2893l = f41953c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2893l;
    }

    public final boolean a(String str, String str2, String str3, HashMap hashMap, String str4) {
        if (str2 != null && !f41955e.contains(str2)) {
            AbstractC2931r0.s("Unsupport http method " + str2 + ". Drop the hit.");
            return false;
        }
        if (C2904d0.b().f42066a != 2) {
            C2942x c2942x = this.f41956a;
            synchronized (c2942x.f42289c) {
                try {
                    long currentTimeMillis = c2942x.f42290d.currentTimeMillis();
                    double d7 = c2942x.f42287a;
                    double d8 = 60;
                    if (d7 < d8) {
                        double d10 = (currentTimeMillis - c2942x.f42288b) / 2000;
                        if (d10 > 0.0d) {
                            c2942x.f42287a = Math.min(d8, d7 + d10);
                        }
                    }
                    c2942x.f42288b = currentTimeMillis;
                    double d11 = c2942x.f42287a;
                    if (d11 < 1.0d) {
                        AbstractC2931r0.s("No more tokens available.");
                        AbstractC2931r0.s("Too many hits sent too quickly (rate throttled).");
                        return false;
                    }
                    c2942x.f42287a = d11 - 1.0d;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        S s6 = this.f41957b;
        s6.f41987a.add(new T(s6, s6, s6.f41991e.currentTimeMillis(), str, str2, str3, hashMap, str4));
        return true;
    }
}
