package com.google.android.gms.internal.auth;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class Y extends M {
    private static final Map zzb = new ConcurrentHashMap();
    protected A0 zzc;
    private int zzd;

    public Y() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = A0.f29334e;
    }

    public static Y a(Class cls) {
        Map map = zzb;
        Y y6 = (Y) map.get(cls);
        if (y6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                y6 = (Y) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (y6 != null) {
            return y6;
        }
        Y y10 = (Y) ((Y) J0.c(cls)).h(6);
        if (y10 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, y10);
        return y10;
    }

    public static Object c(Method method, Y y6, Object... objArr) {
        try {
            return method.invoke(y6, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void e(M0 m02) {
        m02.d();
        zzb.put(M0.class, m02);
    }

    public final Y b() {
        return (Y) h(4);
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C2086u0.f29455c.a(getClass()).b(this, (Y) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & LinearLayoutManager.INVALID_OFFSET) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        return (this.zzd & LinearLayoutManager.INVALID_OFFSET) != 0;
    }

    public abstract Object h(int i10);

    public final int hashCode() {
        if (g()) {
            return C2086u0.f29455c.a(getClass()).c(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int c2 = C2086u0.f29455c.a(getClass()).c(this);
        this.zza = c2;
        return c2;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC2075o0.f29421a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(obj);
        AbstractC2075o0.c(this, sb2, 0);
        return sb2.toString();
    }
}
