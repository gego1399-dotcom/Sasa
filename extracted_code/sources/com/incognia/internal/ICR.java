package com.incognia.internal;

import androidx.room.I;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.UUID;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt;
import kotlin.text.a;

/* loaded from: classes.dex */
public abstract class ICR {
    public static String W(String str) {
        Charset charset = a.f50919a;
        byte[] bytes = str.getBytes(charset);
        byte[] bArr = {(byte) 16226659, (byte) 6452, (byte) 2123, (byte) 130348082, (byte) 502699363, (byte) 6246, (byte) 18264, (byte) 459385, (byte) 618, (byte) 199287, (byte) 20592, (byte) 811830326, (byte) 1336690, (byte) 4211, (byte) 3297124, (byte) 117349};
        byte[] b7 = b();
        byte[] W5 = new F(bArr, b7, null).W(bytes);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(b7);
            byteArrayOutputStream.write(W5);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Arrays.fill(bArr, (byte) 0);
            Arrays.fill(b7, (byte) 0);
            return StringsKt.g2(new String(cT.W(2, byteArray), charset)).toString();
        } catch (IOException e10) {
            throw new SecurityException(e10);
        }
    }

    public static String b(String str) {
        byte[] b7 = cT.b(3, str.getBytes());
        byte[] bArr = {(byte) 16226659, (byte) 6452, (byte) 2123, (byte) 130348082, (byte) 502699363, (byte) 6246, (byte) 18264, (byte) 459385, (byte) 618, (byte) 199287, (byte) 20592, (byte) 811830326, (byte) 1336690, (byte) 4211, (byte) 3297124, (byte) 117349};
        byte[] b8 = new F(bArr, ArraysKt.copyOfRange(b7, 0, 16), null).b(ArraysKt.copyOfRange(b7, 16, b7.length));
        Arrays.fill(bArr, (byte) 0);
        return StringsKt.g2(new String(b8, a.f50919a)).toString();
    }

    public static byte[] f9(byte[] bArr) {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr2 = new byte[16];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = new byte[32];
        secureRandom.nextBytes(bArr3);
        F f6 = new F(bArr3, bArr2, cT.b(0, Jfe.b().f35728b));
        Deflater deflater = new Deflater(5, true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
        try {
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                deflaterOutputStream.close();
                deflater.end();
                byte[] W5 = f6.W(byteArrayOutputStream.toByteArray());
                if (f6.f35420W == null) {
                    throw new SecurityException();
                }
                byte[] bArr4 = f6.f35420W;
                iAM iam = new iAM(bArr4);
                iam.f37403W.b(f6.f35421b);
                iam.f37403W.b(W5);
                t9 t9Var = new t9();
                byte[] b7 = xFC.b(iAM.sVU, iAM.b(bArr4));
                byte[] b8 = iam.f37403W.b();
                int length = b7.length;
                int i10 = length + 32;
                byte[] bArr5 = new byte[i10];
                System.arraycopy(b7, 0, bArr5, 0, length);
                System.arraycopy(b8, 0, bArr5, length, 32);
                t9Var.b(i10, bArr5);
                byte[] U10 = ArraysKt.U(W5, ArraysKt.Z(t9Var.b(), I.U1(0, f6.f35419J)));
                byte[] b10 = ((Q6I) X8.W()).WdK.b(bArr3);
                byte[] bArr6 = new byte[b10.length + 16 + U10.length];
                System.arraycopy(b10, 0, bArr6, 0, b10.length);
                System.arraycopy(bArr2, 0, bArr6, b10.length, 16);
                System.arraycopy(U10, 0, bArr6, b10.length + 16, U10.length);
                return bArr6;
            } finally {
            }
        } catch (Throwable th2) {
            deflater.end();
            throw th2;
        }
    }

    public static String sVU(String str) {
        boolean z5;
        byte[] b7 = cT.b(2, str.getBytes());
        byte b8 = (byte) 614;
        byte[] bArr = {(byte) 16226611, (byte) 6502, (byte) 2099, (byte) 130348086, (byte) 502699313, (byte) 6197, (byte) 18275, (byte) 459365, b8, (byte) 199268, (byte) 20578, (byte) 811830369, (byte) 1336625, (byte) 4198, (byte) 3297079, (byte) 117347};
        if (b7.length == 0) {
            throw new SecurityException();
        }
        byte b10 = (byte) 16226625;
        byte[] bArr2 = {b10, (byte) 6518, (byte) 2157, (byte) 130348129, (byte) 502699376, (byte) 6260, (byte) 18245, (byte) 459338, b8, (byte) 199272, (byte) 20528, (byte) 811830370, (byte) 1336695, (byte) 4186, (byte) 3297072, (byte) 117296};
        if (b7.length >= 16) {
            byte[] copyOfRange = ArraysKt.copyOfRange(b7, 0, 16);
            z5 = Arrays.equals(copyOfRange, bArr2);
            Arrays.fill(copyOfRange, (byte) 0);
            Arrays.fill(bArr2, (byte) 0);
        } else {
            z5 = false;
        }
        if (z5) {
            byte[] b11 = new F(bArr, b(), null).b(ArraysKt.copyOfRange(b7, 16, b7.length));
            byte[] copyOfRange2 = ArraysKt.copyOfRange(b11, 16, b11.length);
            Arrays.fill(bArr, (byte) 0);
            return StringsKt.g2(new String(copyOfRange2, a.f50919a)).toString();
        }
        byte[] bArr3 = {b10, (byte) 6465, (byte) 2113, (byte) 130348097, (byte) 502699329, (byte) 6209, (byte) 18241, (byte) 459329, (byte) 577, (byte) 199233, (byte) 20545, (byte) 811830337, (byte) 1336641, (byte) 4161, (byte) 3297089, (byte) 117313};
        byte[] b12 = new F(bArr, bArr3, null).b(b7);
        Arrays.fill(bArr3, (byte) 0);
        Arrays.fill(bArr, (byte) 0);
        return StringsKt.g2(new String(b12, a.f50919a)).toString();
    }

    public static byte[] b() {
        t9 t9Var = new t9();
        t9Var.b(UUID.randomUUID().toString().getBytes(a.f50919a));
        return ArraysKt.copyOfRange(t9Var.b(), 0, 16);
    }

    public static String b(byte[] bArr) {
        byte[] bArr2 = {(byte) 16226659, (byte) 6452, (byte) 2123, (byte) 130348082, (byte) 502699363, (byte) 6246, (byte) 18264, (byte) 459385, (byte) 618, (byte) 199287, (byte) 20592, (byte) 811830326, (byte) 1336690, (byte) 4211, (byte) 3297124, (byte) 117349};
        byte[] b7 = new F(bArr2, ArraysKt.copyOfRange(bArr, 0, 16), null).b(ArraysKt.copyOfRange(bArr, 16, bArr.length));
        Arrays.fill(bArr2, (byte) 0);
        return StringsKt.g2(new String(b7, a.f50919a)).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0301  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] W(byte[] r50) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.ICR.W(byte[]):byte[]");
    }

    public static String f9(String str) {
        byte[] bytes = str.getBytes(a.f50919a);
        byte[] bArr = {1};
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr2 = new byte[16];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = new byte[32];
        secureRandom.nextBytes(bArr3);
        F f6 = new F(bArr3, bArr2, cT.b(0, new byte[]{(byte) 16226668, (byte) 6480, (byte) 2166, (byte) 130348110, (byte) 502699365, (byte) 6220, (byte) 18251, (byte) 459368, (byte) 585, (byte) 199242, (byte) 20531, (byte) 811830337, (byte) 1336662, (byte) 4162, (byte) 3297130, (byte) 117347, (byte) 455795, (byte) 16940617, (byte) 1439861, (byte) 98075472, (byte) 1021552, (byte) 108, (byte) 33482611, (byte) 6766, (byte) 759151, (byte) 1400173415, (byte) 757068, (byte) 71, (byte) 468556, (byte) 33878, (byte) 75, (byte) 1519202, (byte) 82, (byte) 197704, (byte) 12154, (byte) 30771, (byte) 1863015, (byte) 369017, (byte) 103657577, (byte) 12023858, (byte) 846180, (byte) 494129, (byte) 144246869, (byte) 2091069}));
        Deflater deflater = new Deflater(5, true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
        try {
            try {
                deflaterOutputStream.write(bytes);
                deflaterOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                deflaterOutputStream.close();
                deflater.end();
                byte[] W5 = f6.W(byteArrayOutputStream.toByteArray());
                if (f6.f35420W != null) {
                    byte[] bArr4 = f6.f35420W;
                    iAM iam = new iAM(bArr4);
                    iam.f37403W.b(f6.f35421b);
                    iam.f37403W.b(W5);
                    t9 t9Var = new t9();
                    byte[] b7 = xFC.b(iAM.sVU, iAM.b(bArr4));
                    byte[] b8 = iam.f37403W.b();
                    int length = b7.length;
                    int i10 = length + 32;
                    byte[] bArr5 = new byte[i10];
                    System.arraycopy(b7, 0, bArr5, 0, length);
                    System.arraycopy(b8, 0, bArr5, length, 32);
                    t9Var.b(i10, bArr5);
                    byte[] U10 = ArraysKt.U(W5, ArraysKt.Z(t9Var.b(), I.U1(0, f6.f35419J)));
                    byte[] b10 = ((Q6I) X8.W()).eHc.b(bArr3);
                    byte[] bArr6 = new byte[b10.length + 17 + U10.length];
                    System.arraycopy(bArr, 0, bArr6, 0, 1);
                    System.arraycopy(b10, 0, bArr6, 1, b10.length);
                    System.arraycopy(bArr2, 0, bArr6, b10.length + 1, 16);
                    System.arraycopy(U10, 0, bArr6, b10.length + 17, U10.length);
                    return cT.f9(11, bArr6);
                }
                throw new SecurityException();
            } finally {
            }
        } catch (Throwable th2) {
            deflater.end();
            throw th2;
        }
    }
}
