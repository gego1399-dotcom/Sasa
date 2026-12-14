package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public abstract class J0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f29359a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f29360b;

    /* renamed from: c, reason: collision with root package name */
    public static final I0 f29361c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f29362d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f29363e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f29364f;

    /* JADX WARN: Removed duplicated region for block: B:15:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    static {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.J0.<clinit>():void");
    }

    public static int a(long j10, Object obj) {
        return f29361c.f29357a.getInt(obj, j10);
    }

    public static long b(long j10, Object obj) {
        return f29361c.f29357a.getLong(obj, j10);
    }

    public static Object c(Class cls) {
        try {
            return f29359a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static Object d(long j10, Object obj) {
        return f29361c.f29357a.getObject(obj, j10);
    }

    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged(new F0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void f(Object obj, long j10, boolean z5) {
        I0 i02 = f29361c;
        long j11 = (-4) & j10;
        int i10 = i02.f29357a.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        i02.f29357a.putInt(obj, j11, ((z5 ? 1 : 0) << i11) | ((~(255 << i11)) & i10));
    }

    public static /* synthetic */ void g(Object obj, long j10, boolean z5) {
        I0 i02 = f29361c;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        i02.f29357a.putInt(obj, j11, ((z5 ? 1 : 0) << i10) | ((~(255 << i10)) & i02.f29357a.getInt(obj, j11)));
    }

    public static void h(long j10, int i10, Object obj) {
        f29361c.f29357a.putInt(obj, j10, i10);
    }

    public static void i(Object obj, long j10, long j11) {
        f29361c.f29357a.putLong(obj, j10, j11);
    }

    public static void j(long j10, Object obj, Object obj2) {
        f29361c.f29357a.putObject(obj, j10, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean k(long j10, Object obj) {
        return ((byte) ((f29361c.f29357a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean l(long j10, Object obj) {
        return ((byte) ((f29361c.f29357a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static boolean m(Class cls) {
        int i10 = O.f29374a;
        try {
            Class cls2 = f29360b;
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

    public static void n(Class cls) {
        if (f29363e) {
            f29361c.f29357a.arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (f29363e) {
            f29361c.f29357a.arrayIndexScale(cls);
        }
    }

    public static Field p() {
        Field field;
        Field field2;
        int i10 = O.f29374a;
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
