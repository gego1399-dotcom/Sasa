package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class L0 extends M0 {
    public L0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.protobuf.M0
    public final void c(long j10, long j11, byte[] bArr) {
        this.f33395a.copyMemory((Object) null, j10, bArr, N0.f33401f, j11);
    }

    @Override // com.google.protobuf.M0
    public final boolean d(long j10, Object obj) {
        return this.f33395a.getBoolean(obj, j10);
    }

    @Override // com.google.protobuf.M0
    public final byte e(long j10) {
        return this.f33395a.getByte(j10);
    }

    @Override // com.google.protobuf.M0
    public final byte f(long j10, Object obj) {
        return this.f33395a.getByte(obj, j10);
    }

    @Override // com.google.protobuf.M0
    public final double g(long j10, Object obj) {
        return this.f33395a.getDouble(obj, j10);
    }

    @Override // com.google.protobuf.M0
    public final float h(long j10, Object obj) {
        return this.f33395a.getFloat(obj, j10);
    }

    @Override // com.google.protobuf.M0
    public final void m(Object obj, long j10, boolean z5) {
        this.f33395a.putBoolean(obj, j10, z5);
    }

    @Override // com.google.protobuf.M0
    public final void n(Object obj, long j10, byte b7) {
        this.f33395a.putByte(obj, j10, b7);
    }

    @Override // com.google.protobuf.M0
    public final void o(Object obj, long j10, double d7) {
        this.f33395a.putDouble(obj, j10, d7);
    }

    @Override // com.google.protobuf.M0
    public final void p(Object obj, long j10, float f6) {
        this.f33395a.putFloat(obj, j10, f6);
    }

    @Override // com.google.protobuf.M0
    public final boolean t() {
        if (!super.t()) {
            return false;
        }
        try {
            Class<?> cls = this.f33395a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th2) {
            N0.a(th2);
            return false;
        }
    }

    @Override // com.google.protobuf.M0
    public final boolean u() {
        Unsafe unsafe = this.f33395a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (N0.e() != null) {
                    try {
                        Class<?> cls3 = this.f33395a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th2) {
                        N0.a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                N0.a(th3);
            }
        }
        return false;
    }
}
