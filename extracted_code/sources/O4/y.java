package O4;

import android.util.Log;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f11159b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static volatile y f11160c;

    /* renamed from: a, reason: collision with root package name */
    public final int f11161a;

    public y(int i10) {
        this.f11161a = i10;
    }

    public static y c() {
        y yVar;
        synchronized (f11159b) {
            try {
                if (f11160c == null) {
                    f11160c = new y(3);
                }
                yVar = f11160c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return yVar;
    }

    public static String d(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public final void a(String str, String str2) {
        if (this.f11161a <= 6) {
            Log.e(str, str2);
        }
    }

    public final void b(String str, String str2, Throwable th2) {
        if (this.f11161a <= 6) {
            Log.e(str, str2, th2);
        }
    }

    public final void e(String str, String str2) {
        if (this.f11161a <= 5) {
            Log.w(str, str2);
        }
    }
}
