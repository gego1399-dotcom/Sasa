package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class N0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f33396a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f33397b;

    /* renamed from: c, reason: collision with root package name */
    public static final M0 f33398c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f33399d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f33400e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f33401f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f33402g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f33403h;

    static {
        Unsafe j10 = j();
        f33396a = j10;
        f33397b = AbstractC2651e.f33446a;
        boolean f6 = f(Long.TYPE);
        boolean f10 = f(Integer.TYPE);
        M0 m02 = null;
        if (j10 != null) {
            if (!AbstractC2651e.a()) {
                m02 = new L0(j10);
            } else if (f6) {
                m02 = new K0(j10);
            } else if (f10) {
                m02 = new J0(j10);
            }
        }
        f33398c = m02;
        f33399d = m02 == null ? false : m02.u();
        f33400e = m02 == null ? false : m02.t();
        f33401f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field e10 = e();
        f33402g = (e10 == null || m02 == null) ? -1L : m02.l(e10);
        f33403h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(N0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static Object b(Class cls) {
        try {
            return f33396a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int c(Class cls) {
        if (f33400e) {
            return f33398c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f33400e) {
            f33398c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (AbstractC2651e.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean f(Class cls) {
        if (!AbstractC2651e.a()) {
            return false;
        }
        try {
            Class cls2 = f33397b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(long j10, byte[] bArr) {
        return f33398c.f(f33401f + j10, bArr);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((f33398c.i((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((f33398c.i((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new I0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j10, byte b7) {
        f33398c.n(bArr, f33401f + j10, b7);
    }

    public static void l(Object obj, long j10, byte b7) {
        long j11 = (-4) & j10;
        int i10 = f33398c.i(j11, obj);
        int i11 = ((~((int) j10)) & 3) << 3;
        n(j11, ((255 & b7) << i11) | (i10 & (~(255 << i11))), obj);
    }

    public static void m(Object obj, long j10, byte b7) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        n(j11, ((255 & b7) << i10) | (f33398c.i(j11, obj) & (~(255 << i10))), obj);
    }

    public static void n(long j10, int i10, Object obj) {
        f33398c.q(j10, i10, obj);
    }

    public static void o(Object obj, long j10, long j11) {
        f33398c.r(obj, j10, j11);
    }

    public static void p(long j10, Object obj, Object obj2) {
        f33398c.s(j10, obj, obj2);
    }
}
