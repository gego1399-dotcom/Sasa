package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f32965a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f32966b;

    /* renamed from: c, reason: collision with root package name */
    public static final p0 f32967c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f32968d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f32969e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f32970f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f32971g;

    static {
        Unsafe j10 = j();
        f32965a = j10;
        f32966b = AbstractC2608c.f32918a;
        boolean f6 = f(Long.TYPE);
        boolean f10 = f(Integer.TYPE);
        p0 p0Var = null;
        if (j10 != null) {
            if (!AbstractC2608c.a()) {
                p0Var = new o0(j10);
            } else if (f6) {
                p0Var = new n0(j10);
            } else if (f10) {
                p0Var = new m0(j10);
            }
        }
        f32967c = p0Var;
        f32968d = p0Var == null ? false : p0Var.s();
        f32969e = p0Var == null ? false : p0Var.r();
        f32970f = c(byte[].class);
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
        if (e10 != null && p0Var != null) {
            p0Var.j(e10);
        }
        f32971g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(q0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static Object b(Class cls) {
        try {
            return f32965a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int c(Class cls) {
        if (f32969e) {
            return f32967c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f32969e) {
            f32967c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (AbstractC2608c.a()) {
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
        if (!AbstractC2608c.a()) {
            return false;
        }
        try {
            Class cls2 = f32966b;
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
        return f32967c.d(f32970f + j10, bArr);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((f32967c.g((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((f32967c.g((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new l0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j10, byte b7) {
        f32967c.l(bArr, f32970f + j10, b7);
    }

    public static void l(Object obj, long j10, byte b7) {
        long j11 = (-4) & j10;
        int g8 = f32967c.g(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        n(j11, ((255 & b7) << i10) | (g8 & (~(255 << i10))), obj);
    }

    public static void m(Object obj, long j10, byte b7) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        n(j11, ((255 & b7) << i10) | (f32967c.g(j11, obj) & (~(255 << i10))), obj);
    }

    public static void n(long j10, int i10, Object obj) {
        f32967c.o(j10, i10, obj);
    }

    public static void o(Object obj, long j10, long j11) {
        f32967c.p(obj, j10, j11);
    }

    public static void p(long j10, Object obj, Object obj2) {
        f32967c.q(j10, obj, obj2);
    }
}
