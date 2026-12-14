package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public abstract class K0 {

    /* renamed from: a, reason: collision with root package name */
    public static final J f29367a;

    static {
        if (J0.f29363e && J0.f29362d) {
            int i10 = O.f29374a;
        }
        f29367a = new J();
    }

    public static /* bridge */ /* synthetic */ int a(int i10, int i11, byte[] bArr) {
        int i12 = i11 - i10;
        byte b7 = bArr[i10 - 1];
        if (i12 == 0) {
            if (b7 > -12) {
                return -1;
            }
            return b7;
        }
        if (i12 == 1) {
            byte b8 = bArr[i10];
            if (b7 > -12 || b8 > -65) {
                return -1;
            }
            return (b8 << 8) ^ b7;
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b10 = bArr[i10];
        byte b11 = bArr[i10 + 1];
        if (b7 > -12 || b10 > -65 || b11 > -65) {
            return -1;
        }
        return (b11 << 16) ^ ((b10 << 8) ^ b7);
    }
}
