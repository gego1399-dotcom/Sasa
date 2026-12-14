package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public abstract class I0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f31773a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f31774b;

    /* renamed from: c, reason: collision with root package name */
    public static final H0 f31775c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f31776d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f31777e;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0132  */
    static {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.I0.<clinit>():void");
    }

    public static Object a(Class cls) {
        try {
            return f31773a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int b(long j10, Object obj) {
        return f31775c.f31749a.getInt(obj, j10);
    }

    public static void c(long j10, int i10, Object obj) {
        f31775c.f31749a.putInt(obj, j10, i10);
    }

    public static long d(long j10, Object obj) {
        return f31775c.f31749a.getLong(obj, j10);
    }

    public static void e(Object obj, long j10, long j11) {
        f31775c.f31749a.putLong(obj, j10, j11);
    }

    public static Object f(long j10, Object obj) {
        return f31775c.f31749a.getObject(obj, j10);
    }

    public static void g(long j10, Object obj, Object obj2) {
        f31775c.f31749a.putObject(obj, j10, obj2);
    }

    public static Unsafe h() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new E0());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(I0.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static boolean i(Class cls) {
        int i10 = AbstractC2570w.f32705a;
        try {
            Class cls2 = f31774b;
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

    public static /* synthetic */ boolean j(long j10, Object obj) {
        return ((byte) ((f31775c.f31749a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ boolean k(long j10, Object obj) {
        return ((byte) ((f31775c.f31749a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ void l(Object obj, long j10, boolean z5) {
        Unsafe unsafe = f31775c.f31749a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((z5 ? 1 : 0) << i11) | ((~(255 << i11)) & i10));
    }

    public static /* synthetic */ void m(Object obj, long j10, boolean z5) {
        Unsafe unsafe = f31775c.f31749a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((z5 ? 1 : 0) << i10) | ((~(255 << i10)) & unsafe.getInt(obj, j11)));
    }

    public static void n(Class cls) {
        if (f31776d) {
            f31775c.f31749a.arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (f31776d) {
            f31775c.f31749a.arrayIndexScale(cls);
        }
    }

    public static Field p() {
        Field field;
        Field field2;
        int i10 = AbstractC2570w.f32705a;
        try {
            field = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            field = null;
        }
        if (field != null) {
            return field;
        }
        try {
            field2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field2 = null;
        }
        if (field2 == null || field2.getType() != Long.TYPE) {
            return null;
        }
        return field2;
    }
}
