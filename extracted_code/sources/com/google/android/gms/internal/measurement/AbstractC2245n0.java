package com.google.android.gms.internal.measurement;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mi.AbstractC4307q;

/* renamed from: com.google.android.gms.internal.measurement.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2245n0 extends M {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb;
    protected Z0 zzc;

    public AbstractC2245n0() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = Z0.f30108f;
    }

    public static AbstractC2245n0 c(AbstractC2245n0 abstractC2245n0, byte[] bArr, C2155e0 c2155e0) {
        int length = bArr.length;
        if (length != 0) {
            AbstractC2245n0 g8 = abstractC2245n0.g();
            try {
                T0 a2 = Q0.f29935c.a(g8.getClass());
                a2.f(g8, bArr, 0, length, new P(c2155e0));
                a2.d(g8);
                abstractC2245n0 = g8;
            } catch (X0 e10) {
                throw e10.a();
            } catch (C2364z0 e11) {
                if (e11.f30513a) {
                    throw new C2364z0(e11.getMessage(), e11);
                }
                throw e11;
            } catch (IOException e12) {
                if (e12.getCause() instanceof C2364z0) {
                    throw ((C2364z0) e12.getCause());
                }
                throw new C2364z0(e12.getMessage(), e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        q(abstractC2245n0);
        return abstractC2245n0;
    }

    public static AbstractC2245n0 m(Class cls) {
        Map map = zze;
        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) map.get(cls);
        if (abstractC2245n0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2245n0 = (AbstractC2245n0) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC2245n0 != null) {
            return abstractC2245n0;
        }
        AbstractC2245n0 abstractC2245n02 = (AbstractC2245n0) ((AbstractC2245n0) AbstractC2156e1.d(cls)).r(6);
        if (abstractC2245n02 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC2245n02);
        return abstractC2245n02;
    }

    public static void n(Class cls, AbstractC2245n0 abstractC2245n0) {
        abstractC2245n0.f();
        zze.put(cls, abstractC2245n0);
    }

    public static Object o(Method method, AbstractC2245n0 abstractC2245n0, Object... objArr) {
        try {
            return method.invoke(abstractC2245n0, objArr);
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

    public static final boolean p(AbstractC2245n0 abstractC2245n0, boolean z5) {
        byte byteValue = ((Byte) abstractC2245n0.r(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c2 = Q0.f29935c.a(abstractC2245n0.getClass()).c(abstractC2245n0);
        if (z5) {
            abstractC2245n0.r(2);
        }
        return c2;
    }

    public static void q(AbstractC2245n0 abstractC2245n0) {
        if (abstractC2245n0 != null && !p(abstractC2245n0, true)) {
            throw new X0().a();
        }
    }

    @Override // com.google.android.gms.internal.measurement.M
    public final int b(T0 t02) {
        if (e()) {
            int i10 = t02.i(this);
            if (i10 >= 0) {
                return i10;
            }
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(i10).length() + 42, i10, "serialized size must be non-negative, was "));
        }
        int i11 = this.zzb & Integer.MAX_VALUE;
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        int i12 = t02.i(this);
        if (i12 < 0) {
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(i12).length() + 42, i12, "serialized size must be non-negative, was "));
        }
        this.zzb = (this.zzb & LinearLayoutManager.INVALID_OFFSET) | i12;
        return i12;
    }

    public final void d(AbstractC2135c0 abstractC2135c0) {
        Q0.f29935c.a(getClass()).g(this, V2.o(abstractC2135c0));
    }

    public final boolean e() {
        return (this.zzb & LinearLayoutManager.INVALID_OFFSET) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Q0.f29935c.a(getClass()).j(this, (AbstractC2245n0) obj);
    }

    public final void f() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final AbstractC2245n0 g() {
        return (AbstractC2245n0) r(4);
    }

    public final void h() {
        Q0.f29935c.a(getClass()).d(this);
        f();
    }

    public final int hashCode() {
        if (e()) {
            return Q0.f29935c.a(getClass()).h(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int h6 = Q0.f29935c.a(getClass()).h(this);
        this.zza = h6;
        return h6;
    }

    public final AbstractC2225l0 i() {
        return (AbstractC2225l0) r(5);
    }

    public final AbstractC2225l0 j() {
        AbstractC2225l0 abstractC2225l0 = (AbstractC2225l0) r(5);
        abstractC2225l0.g(this);
        return abstractC2225l0;
    }

    public final void k() {
        this.zzb = (this.zzb & LinearLayoutManager.INVALID_OFFSET) | Integer.MAX_VALUE;
    }

    public final int l() {
        if (e()) {
            int i10 = Q0.f29935c.a(getClass()).i(this);
            if (i10 >= 0) {
                return i10;
            }
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(i10).length() + 42, i10, "serialized size must be non-negative, was "));
        }
        int i11 = this.zzb & Integer.MAX_VALUE;
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        int i12 = Q0.f29935c.a(getClass()).i(this);
        if (i12 < 0) {
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(i12).length() + 42, i12, "serialized size must be non-negative, was "));
        }
        this.zzb = (this.zzb & LinearLayoutManager.INVALID_OFFSET) | i12;
        return i12;
    }

    public abstract Object r(int i10);

    public final String toString() {
        return K0.a(this, super.toString());
    }
}
