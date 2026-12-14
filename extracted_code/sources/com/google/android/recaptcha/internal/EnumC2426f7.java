package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.f7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public enum EnumC2426f7 implements V {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f32329a;

    EnumC2426f7(int i10) {
        this.f32329a = i10;
    }

    public static EnumC2426f7 b(int i10) {
        if (i10 == 0) {
            return UNKNOWN_HASH;
        }
        if (i10 == 1) {
            return SHA1;
        }
        if (i10 == 2) {
            return SHA384;
        }
        if (i10 == 3) {
            return SHA256;
        }
        if (i10 == 4) {
            return SHA512;
        }
        if (i10 != 5) {
            return null;
        }
        return SHA224;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f32329a;
        }
        AbstractC2374a0.a();
        throw null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f32329a);
    }
}
