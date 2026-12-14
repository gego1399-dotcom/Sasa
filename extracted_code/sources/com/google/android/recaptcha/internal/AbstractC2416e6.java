package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* renamed from: com.google.android.recaptcha.internal.e6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2416e6 {

    /* renamed from: a, reason: collision with root package name */
    public static final long[] f32294a;

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f32295b;

    /* renamed from: c, reason: collision with root package name */
    public static final long[] f32296c;

    /* renamed from: d, reason: collision with root package name */
    public static final C2398c6[][] f32297d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2398c6[] f32298e;

    /* renamed from: f, reason: collision with root package name */
    public static final BigInteger f32299f;

    /* renamed from: g, reason: collision with root package name */
    public static final BigInteger f32300g;

    /* renamed from: h, reason: collision with root package name */
    public static final BigInteger f32301h;

    static {
        BigInteger subtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f32299f = subtract;
        BigInteger mod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(subtract)).mod(subtract);
        f32300g = mod;
        BigInteger mod2 = BigInteger.valueOf(2L).multiply(mod).mod(subtract);
        f32301h = mod2;
        BigInteger valueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger modPow = valueOf.modPow(subtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), subtract);
        V2.r rVar = new V2.r(26, (byte) 0);
        BigInteger mod3 = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(subtract)).mod(subtract);
        rVar.f16521c = mod3;
        BigInteger multiply = mod3.pow(2).subtract(bigInteger).multiply(mod.multiply(mod3.pow(2)).add(bigInteger).modInverse(subtract));
        BigInteger modPow2 = multiply.modPow(subtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), subtract);
        if (!modPow2.pow(2).subtract(multiply).mod(subtract).equals(BigInteger.ZERO)) {
            modPow2 = modPow2.multiply(modPow).mod(subtract);
        }
        if (modPow2.testBit(0)) {
            modPow2 = subtract.subtract(modPow2);
        }
        rVar.f16520b = modPow2;
        f32294a = AbstractC2550t6.F(b(mod));
        f32295b = AbstractC2550t6.F(b(mod2));
        f32296c = AbstractC2550t6.F(b(modPow));
        f32297d = (C2398c6[][]) Array.newInstance((Class<?>) C2398c6.class, 32, 8);
        V2.r rVar2 = rVar;
        for (int i10 = 0; i10 < 32; i10++) {
            V2.r rVar3 = rVar2;
            for (int i11 = 0; i11 < 8; i11++) {
                f32297d[i10][i11] = c(rVar3);
                rVar3 = a(rVar3, rVar2);
            }
            for (int i12 = 0; i12 < 8; i12++) {
                rVar2 = a(rVar2, rVar2);
            }
        }
        V2.r a2 = a(rVar, rVar);
        f32298e = new C2398c6[8];
        for (int i13 = 0; i13 < 8; i13++) {
            f32298e[i13] = c(rVar);
            rVar = a(rVar, a2);
        }
    }

    public static V2.r a(V2.r rVar, V2.r rVar2) {
        V2.r rVar3 = new V2.r(26, (byte) 0);
        BigInteger multiply = f32300g.multiply(((BigInteger) rVar.f16520b).multiply((BigInteger) rVar2.f16520b).multiply((BigInteger) rVar.f16521c).multiply((BigInteger) rVar2.f16521c));
        BigInteger bigInteger = f32299f;
        BigInteger mod = multiply.mod(bigInteger);
        BigInteger add = ((BigInteger) rVar.f16520b).multiply((BigInteger) rVar2.f16521c).add(((BigInteger) rVar2.f16520b).multiply((BigInteger) rVar.f16521c));
        BigInteger bigInteger2 = BigInteger.ONE;
        rVar3.f16520b = add.multiply(bigInteger2.add(mod).modInverse(bigInteger)).mod(bigInteger);
        rVar3.f16521c = ((BigInteger) rVar.f16521c).multiply((BigInteger) rVar2.f16521c).add(((BigInteger) rVar.f16520b).multiply((BigInteger) rVar2.f16520b)).multiply(bigInteger2.subtract(mod).modInverse(bigInteger)).mod(bigInteger);
        return rVar3;
    }

    public static byte[] b(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i10 = 0; i10 < 16; i10++) {
            byte b7 = bArr[i10];
            int i11 = 31 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b7;
        }
        return bArr;
    }

    public static C2398c6 c(V2.r rVar) {
        BigInteger add = ((BigInteger) rVar.f16521c).add((BigInteger) rVar.f16520b);
        BigInteger bigInteger = f32299f;
        return new C2398c6(AbstractC2550t6.F(b(add.mod(bigInteger))), AbstractC2550t6.F(b(((BigInteger) rVar.f16521c).subtract((BigInteger) rVar.f16520b).mod(bigInteger))), AbstractC2550t6.F(b(f32301h.multiply((BigInteger) rVar.f16520b).multiply((BigInteger) rVar.f16521c).mod(bigInteger))));
    }
}
