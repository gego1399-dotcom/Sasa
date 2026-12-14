package com.incognia.internal;

/* loaded from: classes.dex */
public final class iAM {

    /* renamed from: f9, reason: collision with root package name */
    public static final byte[] f37402f9 = new byte[64];
    public static final byte[] sVU = new byte[64];

    /* renamed from: W, reason: collision with root package name */
    public final t9 f37403W;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f37404b;

    static {
        for (int i10 = 0; i10 < 64; i10++) {
            f37402f9[i10] = 54;
            sVU[i10] = 92;
        }
    }

    public iAM(byte[] bArr) {
        this.f37404b = bArr;
        t9 t9Var = new t9();
        this.f37403W = t9Var;
        byte[] b7 = xFC.b(f37402f9, b(bArr));
        t9Var.b(b7.length, b7);
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3 = new byte[64];
        if (bArr.length > 64) {
            t9 t9Var = new t9();
            t9Var.b(bArr.length, bArr);
            bArr2 = t9Var.b();
        } else {
            bArr2 = bArr;
        }
        if (bArr2.length < 64) {
            int length = 64 - bArr2.length;
            byte[] bArr4 = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                bArr4[i10] = 0;
            }
            int length2 = bArr2.length;
            byte[] bArr5 = new byte[length2 + length];
            System.arraycopy(bArr2, 0, bArr5, 0, length2);
            System.arraycopy(bArr4, 0, bArr5, length2, length);
            bArr3 = bArr5;
        }
        return bArr2.length == 64 ? bArr : bArr3;
    }
}
