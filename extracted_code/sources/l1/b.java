package L1;

import C2.AbstractC0226t;
import Q1.h;
import android.location.LocationRequest;
import android.os.Build;
import im.c;
import j0.f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f9536a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9537b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9538c;

    /* renamed from: d, reason: collision with root package name */
    public final float f9539d;

    public b(long j10, int i10, long j11, float f6) {
        this.f9537b = j10;
        this.f9536a = i10;
        this.f9538c = j11;
        this.f9539d = f6;
    }

    public final LocationRequest a(String str) {
        long j10 = this.f9537b;
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0226t.o(this);
        }
        Class cls = Integer.TYPE;
        Object obj = null;
        try {
            if (c.f47267a == null) {
                c.f47267a = Class.forName("android.location.LocationRequest");
            }
            Method method = c.f47268b;
            Class cls2 = Long.TYPE;
            if (method == null) {
                Method declaredMethod = c.f47267a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls2, Float.TYPE, Boolean.TYPE);
                c.f47268b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object invoke = c.f47268b.invoke(null, str, Long.valueOf(j10), Float.valueOf(this.f9539d), Boolean.FALSE);
            if (invoke != null) {
                if (c.f47269c == null) {
                    Method declaredMethod2 = c.f47267a.getDeclaredMethod("setQuality", cls);
                    c.f47269c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                c.f47269c.invoke(invoke, Integer.valueOf(this.f9536a));
                if (c.f47270d == null) {
                    Method declaredMethod3 = c.f47267a.getDeclaredMethod("setFastestInterval", cls2);
                    c.f47270d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method2 = c.f47270d;
                long j11 = this.f9538c;
                if (j11 != -1) {
                    j10 = j11;
                }
                method2.invoke(invoke, Long.valueOf(j10));
                obj = invoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return (LocationRequest) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9536a == bVar.f9536a && this.f9537b == bVar.f9537b && this.f9538c == bVar.f9538c && Float.compare(bVar.f9539d, this.f9539d) == 0;
    }

    public final int hashCode() {
        int i10 = this.f9536a * 31;
        long j10 = this.f9537b;
        int i11 = (i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f9538c;
        return i11 + ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder m = f.m("Request[");
        long j10 = this.f9537b;
        if (j10 != Long.MAX_VALUE) {
            m.append("@");
            h.a(j10, m);
            int i10 = this.f9536a;
            if (i10 == 100) {
                m.append(" HIGH_ACCURACY");
            } else if (i10 == 102) {
                m.append(" BALANCED");
            } else if (i10 == 104) {
                m.append(" LOW_POWER");
            }
        } else {
            m.append("PASSIVE");
        }
        long j11 = this.f9538c;
        if (j11 != -1 && j11 < j10) {
            m.append(", minUpdateInterval=");
            h.a(j11, m);
        }
        float f6 = this.f9539d;
        if (f6 > 0.0d) {
            m.append(", minUpdateDistance=");
            m.append(f6);
        }
        if (0 > j10) {
            m.append(", maxUpdateDelay=");
            h.a(0L, m);
        }
        m.append(']');
        return m.toString();
    }
}
