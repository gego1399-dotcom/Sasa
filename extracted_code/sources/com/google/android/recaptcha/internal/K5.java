package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class K5 implements I5 {

    /* renamed from: a, reason: collision with root package name */
    public static final K5 f31811a;

    /* renamed from: b, reason: collision with root package name */
    public static final K5 f31812b;

    /* renamed from: c, reason: collision with root package name */
    public static final Unsafe f31813c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f31814d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ K5[] f31815e;

    static {
        Unsafe b7;
        K5 k52 = new K5("UNSAFE_LITTLE_ENDIAN", 0);
        f31811a = k52;
        K5 k53 = new K5("UNSAFE_BIG_ENDIAN", 1);
        f31812b = k53;
        f31815e = new K5[]{k52, k53};
        try {
            try {
                b7 = Unsafe.getUnsafe();
            } catch (Exception e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10);
            }
        } catch (SecurityException unused) {
            try {
                b7 = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, J5.f31796a);
            } catch (Exception unused2) {
                b7 = b();
                Unsafe unsafe = b7;
            }
        }
        f31813c = b7;
        f31814d = b7.arrayBaseOffset(byte[].class);
        if (b7.arrayIndexScale(byte[].class) != 1) {
            throw new AssertionError();
        }
    }

    public static /* synthetic */ Unsafe b() {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    public static K5[] values() {
        return (K5[]) f31815e.clone();
    }

    @Override // com.google.android.recaptcha.internal.I5
    public final /* synthetic */ long a(int i10, byte[] bArr) {
        int ordinal = ordinal();
        int i11 = f31814d;
        if (ordinal == 0) {
            return f31813c.getLong(bArr, i10 + i11);
        }
        if (ordinal != 1) {
            throw null;
        }
        return Long.reverseBytes(f31813c.getLong(bArr, i10 + i11));
    }
}
