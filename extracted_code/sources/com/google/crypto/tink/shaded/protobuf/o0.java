package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class o0 extends p0 {
    public o0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final boolean c(long j10, Object obj) {
        return this.f32963a.getBoolean(obj, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final byte d(long j10, Object obj) {
        return this.f32963a.getByte(obj, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final double e(long j10, Object obj) {
        return this.f32963a.getDouble(obj, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final float f(long j10, Object obj) {
        return this.f32963a.getFloat(obj, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void k(Object obj, long j10, boolean z5) {
        this.f32963a.putBoolean(obj, j10, z5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void l(Object obj, long j10, byte b7) {
        this.f32963a.putByte(obj, j10, b7);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void m(Object obj, long j10, double d7) {
        this.f32963a.putDouble(obj, j10, d7);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final void n(Object obj, long j10, float f6) {
        this.f32963a.putFloat(obj, j10, f6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final boolean r() {
        if (!super.r()) {
            return false;
        }
        try {
            Class<?> cls = this.f32963a.getClass();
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
            q0.a(th2);
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p0
    public final boolean s() {
        Unsafe unsafe = this.f32963a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (q0.e() != null) {
                    try {
                        Class<?> cls3 = this.f32963a.getClass();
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
                        q0.a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                q0.a(th3);
            }
        }
        return false;
    }
}
