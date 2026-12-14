package Mf;

import android.content.Context;
import android.os.Build;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static volatile e f10272d;

    /* renamed from: a, reason: collision with root package name */
    public volatile Boolean f10273a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Boolean f10274b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f10275c;

    public e(Context context) {
        this.f10275c = context;
        b();
    }

    public static e a(Context context) {
        if (f10272d == null) {
            synchronized (e.class) {
                try {
                    if (f10272d == null) {
                        f10272d = new e(context);
                    }
                } finally {
                }
            }
        }
        return f10272d;
    }

    public final boolean b() {
        boolean z5;
        if (this.f10273a != null) {
            return this.f10273a.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f10273a != null) {
                    z5 = this.f10273a.booleanValue();
                } else {
                    z5 = this.f10275c != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && Build.VERSION.SDK_INT <= 30;
                    this.f10273a = Boolean.valueOf(z5);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }
}
