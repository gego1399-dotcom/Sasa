package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f32963a;

    public p0(Unsafe unsafe) {
        this.f32963a = unsafe;
    }

    public final int a(Class cls) {
        return this.f32963a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f32963a.arrayIndexScale(cls);
    }

    public abstract boolean c(long j10, Object obj);

    public abstract byte d(long j10, Object obj);

    public abstract double e(long j10, Object obj);

    public abstract float f(long j10, Object obj);

    public final int g(long j10, Object obj) {
        return this.f32963a.getInt(obj, j10);
    }

    public final long h(long j10, Object obj) {
        return this.f32963a.getLong(obj, j10);
    }

    public final Object i(long j10, Object obj) {
        return this.f32963a.getObject(obj, j10);
    }

    public final long j(Field field) {
        return this.f32963a.objectFieldOffset(field);
    }

    public abstract void k(Object obj, long j10, boolean z5);

    public abstract void l(Object obj, long j10, byte b7);

    public abstract void m(Object obj, long j10, double d7);

    public abstract void n(Object obj, long j10, float f6);

    public final void o(long j10, int i10, Object obj) {
        this.f32963a.putInt(obj, j10, i10);
    }

    public final void p(Object obj, long j10, long j11) {
        this.f32963a.putLong(obj, j10, j11);
    }

    public final void q(long j10, Object obj, Object obj2) {
        this.f32963a.putObject(obj, j10, obj2);
    }

    public boolean r() {
        Unsafe unsafe = this.f32963a;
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
            q0.a(th2);
            return false;
        }
    }

    public abstract boolean s();
}
