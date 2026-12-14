package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class l0 extends m0 {
    public l0(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean c(long j10, Object obj) {
        return this.f21306a.getBoolean(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final double d(long j10, Object obj) {
        return this.f21306a.getDouble(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final float e(long j10, Object obj) {
        return this.f21306a.getFloat(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void j(Object obj, long j10, boolean z5) {
        this.f21306a.putBoolean(obj, j10, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void k(Object obj, long j10, byte b7) {
        this.f21306a.putByte(obj, j10, b7);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void l(Object obj, long j10, double d7) {
        this.f21306a.putDouble(obj, j10, d7);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void m(Object obj, long j10, float f6) {
        this.f21306a.putFloat(obj, j10, f6);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean q() {
        if (!super.q()) {
            return false;
        }
        try {
            Class<?> cls = this.f21306a.getClass();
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
            n0.a(th2);
            return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean r() {
        Unsafe unsafe = this.f21306a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (n0.g() != null) {
                    try {
                        Class<?> cls3 = this.f21306a.getClass();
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
                        n0.a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                n0.a(th3);
            }
        }
        return false;
    }
}
