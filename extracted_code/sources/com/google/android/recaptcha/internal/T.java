package com.google.android.recaptcha.internal;

import Ak.C0111h;
import R1.AbstractC0752d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public abstract class T extends AbstractC2552u {
    private static final Map zzd = new ConcurrentHashMap();
    private int zza;
    protected D0 zzc;

    public T() {
        this.zzb = 0;
        this.zza = -1;
        this.zzc = D0.f31578f;
    }

    public static T l(Class cls) {
        Map map = zzd;
        T t9 = (T) map.get(cls);
        if (t9 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t9 = (T) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t9 != null) {
            return t9;
        }
        T t10 = (T) ((T) I0.a(cls)).u(6);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, t10);
        return t10;
    }

    public static void m(Class cls, T t9) {
        t9.g();
        zzd.put(cls, t9);
    }

    public static Object n(Method method, T t9, Object... objArr) {
        try {
            return method.invoke(t9, objArr);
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

    public static T o(T t9, E e10) {
        M m = M.f31841a;
        int i10 = AbstractC2570w.f32705a;
        M m6 = M.f31841a;
        AbstractC0752d0 F5 = e10.F();
        T h6 = t9.h();
        try {
            InterfaceC2580x0 a2 = C2535s0.f32620c.a(h6.getClass());
            Ac.h hVar = (Ac.h) F5.f13137b;
            if (hVar == null) {
                hVar = new Ac.h(F5);
            }
            a2.f(h6, hVar, m6);
            a2.d(h6);
            F5.q();
            t(h6);
            t(h6);
            return h6;
        } catch (C0 e11) {
            throw new C2392c0(e11.getMessage());
        } catch (C2392c0 e12) {
            if (e12.f32216a) {
                throw new C2392c0(e12.getMessage(), e12);
            }
            throw e12;
        } catch (IOException e13) {
            if (e13.getCause() instanceof C2392c0) {
                throw ((C2392c0) e13.getCause());
            }
            throw new C2392c0(e13.getMessage(), e13);
        } catch (RuntimeException e14) {
            if (e14.getCause() instanceof C2392c0) {
                throw ((C2392c0) e14.getCause());
            }
            throw e14;
        }
    }

    public static T p(T t9, E e10, M m) {
        AbstractC0752d0 F5 = e10.F();
        T h6 = t9.h();
        try {
            InterfaceC2580x0 a2 = C2535s0.f32620c.a(h6.getClass());
            Ac.h hVar = (Ac.h) F5.f13137b;
            if (hVar == null) {
                hVar = new Ac.h(F5);
            }
            a2.f(h6, hVar, m);
            a2.d(h6);
            F5.q();
            t(h6);
            return h6;
        } catch (C0 e11) {
            throw new C2392c0(e11.getMessage());
        } catch (C2392c0 e12) {
            if (e12.f32216a) {
                throw new C2392c0(e12.getMessage(), e12);
            }
            throw e12;
        } catch (IOException e13) {
            if (e13.getCause() instanceof C2392c0) {
                throw ((C2392c0) e13.getCause());
            }
            throw new C2392c0(e13.getMessage(), e13);
        } catch (RuntimeException e14) {
            if (e14.getCause() instanceof C2392c0) {
                throw ((C2392c0) e14.getCause());
            }
            throw e14;
        }
    }

    public static T q(T t9, byte[] bArr) {
        int length = bArr.length;
        M m = M.f31841a;
        int i10 = AbstractC2570w.f32705a;
        T s6 = s(t9, bArr, length, M.f31841a);
        t(s6);
        return s6;
    }

    public static final boolean r(T t9, boolean z5) {
        byte byteValue = ((Byte) t9.u(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c2 = C2535s0.f32620c.a(t9.getClass()).c(t9);
        if (z5) {
            t9.u(2);
        }
        return c2;
    }

    public static T s(T t9, byte[] bArr, int i10, M m) {
        if (i10 == 0) {
            return t9;
        }
        T h6 = t9.h();
        try {
            InterfaceC2580x0 a2 = C2535s0.f32620c.a(h6.getClass());
            com.google.android.gms.internal.measurement.P p10 = new com.google.android.gms.internal.measurement.P();
            m.getClass();
            a2.j(h6, bArr, 0, i10, p10);
            a2.d(h6);
            return h6;
        } catch (C0 e10) {
            throw new C2392c0(e10.getMessage());
        } catch (C2392c0 e11) {
            if (e11.f32216a) {
                throw new C2392c0(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2392c0) {
                throw ((C2392c0) e12.getCause());
            }
            throw new C2392c0(e12.getMessage(), e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static void t(T t9) {
        if (t9 != null && !r(t9, true)) {
            throw new C2392c0(new C0().getMessage());
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2552u
    public final void a(C0111h c0111h) {
        InterfaceC2580x0 a2 = C2535s0.f32620c.a(getClass());
        C2446i0 c2446i0 = (C2446i0) c0111h.f923e;
        if (c2446i0 == null) {
            c2446i0 = new C2446i0();
            c2446i0.f32377a = c0111h;
            c0111h.f923e = c2446i0;
        }
        a2.h(this, c2446i0);
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2552u
    public final int b() {
        if (v()) {
            int g8 = C2535s0.f32620c.a(getClass()).g(this);
            if (g8 >= 0) {
                return g8;
            }
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(g8).length() + 42, g8, "serialized size must be non-negative, was "));
        }
        int i10 = this.zza & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int g9 = C2535s0.f32620c.a(getClass()).g(this);
        if (g9 < 0) {
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(g9).length() + 42, g9, "serialized size must be non-negative, was "));
        }
        this.zza = (this.zza & LinearLayoutManager.INVALID_OFFSET) | g9;
        return g9;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2552u
    public final int e(InterfaceC2580x0 interfaceC2580x0) {
        if (v()) {
            int g8 = interfaceC2580x0.g(this);
            if (g8 >= 0) {
                return g8;
            }
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(g8).length() + 42, g8, "serialized size must be non-negative, was "));
        }
        int i10 = this.zza & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int g9 = interfaceC2580x0.g(this);
        if (g9 < 0) {
            throw new IllegalStateException(AbstractC4307q.e(String.valueOf(g9).length() + 42, g9, "serialized size must be non-negative, was "));
        }
        this.zza = (this.zza & LinearLayoutManager.INVALID_OFFSET) | g9;
        return g9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C2535s0.f32620c.a(getClass()).e(this, (T) obj);
    }

    public final void g() {
        this.zza &= Integer.MAX_VALUE;
    }

    public final T h() {
        return (T) u(4);
    }

    public final int hashCode() {
        if (v()) {
            return C2535s0.f32620c.a(getClass()).i(this);
        }
        int i10 = this.zzb;
        if (i10 != 0) {
            return i10;
        }
        int i11 = C2535s0.f32620c.a(getClass()).i(this);
        this.zzb = i11;
        return i11;
    }

    public final Q i() {
        return (Q) u(5);
    }

    public final Q j() {
        Q q5 = (Q) u(5);
        q5.f(this);
        return q5;
    }

    public final void k() {
        this.zza = (this.zza & LinearLayoutManager.INVALID_OFFSET) | Integer.MAX_VALUE;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC2482m0.f32503a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(obj);
        AbstractC2482m0.b(this, sb2, 0);
        return sb2.toString();
    }

    public abstract Object u(int i10);

    public final boolean v() {
        return (this.zza & LinearLayoutManager.INVALID_OFFSET) != 0;
    }
}
