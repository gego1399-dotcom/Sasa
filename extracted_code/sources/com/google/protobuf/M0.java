package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class M0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f33395a;

    public M0(Unsafe unsafe) {
        this.f33395a = unsafe;
    }

    public final int a(Class cls) {
        return this.f33395a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f33395a.arrayIndexScale(cls);
    }

    public abstract void c(long j10, long j11, byte[] bArr);

    public abstract boolean d(long j10, Object obj);

    public abstract byte e(long j10);

    public abstract byte f(long j10, Object obj);

    public abstract double g(long j10, Object obj);

    public abstract float h(long j10, Object obj);

    public final int i(long j10, Object obj) {
        return this.f33395a.getInt(obj, j10);
    }

    public final long j(long j10, Object obj) {
        return this.f33395a.getLong(obj, j10);
    }

    public final Object k(long j10, Object obj) {
        return this.f33395a.getObject(obj, j10);
    }

    public final long l(Field field) {
        return this.f33395a.objectFieldOffset(field);
    }

    public abstract void m(Object obj, long j10, boolean z5);

    public abstract void n(Object obj, long j10, byte b7);

    public abstract void o(Object obj, long j10, double d7);

    public abstract void p(Object obj, long j10, float f6);

    public final void q(long j10, int i10, Object obj) {
        this.f33395a.putInt(obj, j10, i10);
    }

    public final void r(Object obj, long j10, long j11) {
        this.f33395a.putLong(obj, j10, j11);
    }

    public final void s(long j10, Object obj, Object obj2) {
        this.f33395a.putObject(obj, j10, obj2);
    }

    public boolean t() {
        Unsafe unsafe = this.f33395a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th2) {
            N0.a(th2);
            return false;
        }
    }

    public abstract boolean u();
}
