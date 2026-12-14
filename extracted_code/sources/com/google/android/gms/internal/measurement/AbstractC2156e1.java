package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.measurement.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2156e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f30191a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f30192b;

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC2146d1 f30193c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f30194d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f30195e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f30196f;

    /* JADX WARN: Removed duplicated region for block: B:25:0x013c  */
    static {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2156e1.<clinit>():void");
    }

    public static Field a() {
        Field field;
        Field field2;
        int i10 = O.f29847a;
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

    public static void b(Object obj, long j10, byte b7) {
        Unsafe unsafe = (Unsafe) f30193c.f30181a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b7) << i11) | (i10 & (~(255 << i11))));
    }

    public static void c(Object obj, long j10, byte b7) {
        Unsafe unsafe = (Unsafe) f30193c.f30181a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b7) << i10) | (unsafe.getInt(obj, j11) & (~(255 << i10))));
    }

    public static Object d(Class cls) {
        try {
            return f30191a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int e(long j10, Object obj) {
        return ((Unsafe) f30193c.f30181a).getInt(obj, j10);
    }

    public static void f(long j10, int i10, Object obj) {
        ((Unsafe) f30193c.f30181a).putInt(obj, j10, i10);
    }

    public static long g(long j10, Object obj) {
        return ((Unsafe) f30193c.f30181a).getLong(obj, j10);
    }

    public static void h(Object obj, long j10, long j11) {
        ((Unsafe) f30193c.f30181a).putLong(obj, j10, j11);
    }

    public static Object i(long j10, Object obj) {
        return ((Unsafe) f30193c.f30181a).getObject(obj, j10);
    }

    public static void j(long j10, Object obj, Object obj2) {
        ((Unsafe) f30193c.f30181a).putObject(obj, j10, obj2);
    }

    public static void k(byte[] bArr, long j10, byte b7) {
        f30193c.a(bArr, f30195e + j10, b7);
    }

    public static Unsafe l() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C2116a1());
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
            Logger.getLogger(AbstractC2156e1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static boolean m(Class cls) {
        int i10 = O.f29847a;
        try {
            Class cls2 = f30192b;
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

    public static /* synthetic */ boolean n(long j10, Object obj) {
        return ((byte) ((((Unsafe) f30193c.f30181a).getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ boolean o(long j10, Object obj) {
        return ((byte) ((((Unsafe) f30193c.f30181a).getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static int p(Class cls) {
        if (f30194d) {
            return ((Unsafe) f30193c.f30181a).arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void q(Class cls) {
        if (f30194d) {
            ((Unsafe) f30193c.f30181a).arrayIndexScale(cls);
        }
    }
}
