package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f21307a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f21308b;

    /* renamed from: c, reason: collision with root package name */
    public static final m0 f21309c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f21310d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f21311e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f21312f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f21313g;

    static {
        Unsafe i10 = i();
        f21307a = i10;
        f21308b = AbstractC1269c.f21257a;
        boolean h6 = h(Long.TYPE);
        boolean h10 = h(Integer.TYPE);
        m0 m0Var = null;
        if (i10 != null) {
            if (!AbstractC1269c.a()) {
                m0Var = new l0(i10);
            } else if (h6) {
                m0Var = new k0(i10);
            } else if (h10) {
                m0Var = new j0(i10);
            }
        }
        f21309c = m0Var;
        f21310d = m0Var == null ? false : m0Var.r();
        f21311e = m0Var == null ? false : m0Var.q();
        f21312f = e(byte[].class);
        e(boolean[].class);
        f(boolean[].class);
        e(int[].class);
        f(int[].class);
        e(long[].class);
        f(long[].class);
        e(float[].class);
        f(float[].class);
        e(double[].class);
        f(double[].class);
        e(Object[].class);
        f(Object[].class);
        Field g8 = g();
        if (g8 != null && m0Var != null) {
            m0Var.i(g8);
        }
        f21313g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(n0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static boolean b(long j10, Object obj) {
        return ((byte) ((f21309c.f((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static boolean c(long j10, Object obj) {
        return ((byte) ((f21309c.f((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static Object d(Class cls) {
        try {
            return f21307a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int e(Class cls) {
        if (f21311e) {
            return f21309c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f21311e) {
            f21309c.b(cls);
        }
    }

    public static Field g() {
        Field field;
        Field field2;
        if (AbstractC1269c.a()) {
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

    public static boolean h(Class cls) {
        if (!AbstractC1269c.a()) {
            return false;
        }
        try {
            Class cls2 = f21308b;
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

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new i0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j10, byte b7) {
        f21309c.k(bArr, f21312f + j10, b7);
    }

    public static void k(Object obj, long j10, byte b7) {
        long j11 = (-4) & j10;
        int f6 = f21309c.f(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m(j11, ((255 & b7) << i10) | (f6 & (~(255 << i10))), obj);
    }

    public static void l(Object obj, long j10, byte b7) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m(j11, ((255 & b7) << i10) | (f21309c.f(j11, obj) & (~(255 << i10))), obj);
    }

    public static void m(long j10, int i10, Object obj) {
        f21309c.n(j10, i10, obj);
    }

    public static void n(Object obj, long j10, long j11) {
        f21309c.o(obj, j10, j11);
    }

    public static void o(long j10, Object obj, Object obj2) {
        f21309c.p(j10, obj, obj2);
    }
}
