package com.incognia.internal;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AKn {

    /* renamed from: W, reason: collision with root package name */
    public final BigInteger f35139W;

    /* renamed from: b, reason: collision with root package name */
    public final BigInteger f35140b;

    /* renamed from: f9, reason: collision with root package name */
    public final SecureRandom f35141f9 = new SecureRandom();

    public AKn(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f35140b = bigInteger;
        this.f35139W = bigInteger2;
    }

    public final byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        int bitLength = (this.f35140b.bitLength() + 7) >>> 3;
        if (bArr.length > bitLength - 66) {
            throw new SecurityException();
        }
        t9 t9Var = new t9();
        t9Var.b(0, bArr2);
        byte[] b7 = t9Var.b();
        t9Var.W();
        byte[] bArr3 = new byte[32];
        int i10 = bitLength - 33;
        byte[] bArr4 = new byte[i10];
        System.arraycopy(b7, 0, bArr4, 0, 32);
        bArr4[(i10 - bArr.length) - 1] = 1;
        System.arraycopy(bArr, 0, bArr4, i10 - bArr.length, bArr.length);
        int i11 = 0;
        int i12 = 32;
        while (i12 > 0) {
            int i13 = i12 + 4;
            byte[] bArr5 = new byte[i13];
            this.f35141f9.nextBytes(bArr5);
            for (int i14 = 0; i14 < i13 && i12 > 0; i14++) {
                byte b8 = bArr5[i14];
                if (b8 != 0) {
                    bArr3[i11] = b8;
                    i12--;
                    i11++;
                }
            }
        }
        b(bArr4, t9Var, bArr3);
        b(bArr3, t9Var, bArr4);
        byte[] bArr6 = new byte[bitLength];
        System.arraycopy(bArr3, 0, bArr6, 1, 32);
        System.arraycopy(bArr4, 0, bArr6, 33, i10);
        return b(new BigInteger(1, bArr6).modPow(this.f35139W, this.f35140b), (this.f35140b.bitLength() + 7) >>> 3);
    }

    public static byte[] b(BigInteger bigInteger, int i10) {
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i10) {
            return byteArray;
        }
        if (length == i10 + 1 && byteArray[0] == 0) {
            byte[] bArr = new byte[i10];
            System.arraycopy(byteArray, 1, bArr, 0, i10);
            Arrays.fill(byteArray, (byte) 0);
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(byteArray, 0, bArr2, i10 - length, length);
        Arrays.fill(byteArray, (byte) 0);
        return bArr2;
    }

    public static void b(byte[] bArr, t9 t9Var, byte[] bArr2) {
        byte[] bArr3 = new byte[4];
        int i10 = 0;
        while (i10 < bArr.length) {
            t9Var.b(bArr2);
            t9Var.b(4, bArr3);
            byte[] b7 = t9Var.b();
            t9Var.W();
            for (int i11 = 0; i11 < 32 && i10 < bArr.length; i11++) {
                bArr[i10] = (byte) (bArr[i10] ^ b7[i11]);
                i10++;
            }
            byte b8 = (byte) (bArr3[3] + 1);
            bArr3[3] = b8;
            if (b8 == 0) {
                byte b10 = (byte) (bArr3[2] + 1);
                bArr3[2] = b10;
                if (b10 == 0) {
                    byte b11 = (byte) (bArr3[1] + 1);
                    bArr3[1] = b11;
                    if (b11 == 0) {
                        bArr3[0] = (byte) (bArr3[0] + 1);
                    }
                }
            }
        }
    }
}
