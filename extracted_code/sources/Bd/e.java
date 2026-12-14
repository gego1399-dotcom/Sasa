package Bd;

import P4.y;
import Rh.C;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import od.InterfaceC4498c;

/* loaded from: classes.dex */
public final class e implements InterfaceC4498c {

    /* renamed from: c, reason: collision with root package name */
    public static final List f1947c = Arrays.asList(64);

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f1948d = new byte[16];

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f1949e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public final o f1950a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f1951b;

    public e(byte[] bArr) {
        if (!j0.f.a(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (!f1947c.contains(Integer.valueOf(bArr.length))) {
            throw new InvalidKeyException(C.k(bArr.length, " bytes; key must have 64 bytes", new StringBuilder("invalid key size: ")));
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f1951b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f1950a = new o(copyOfRange);
    }

    @Override // od.InterfaceC4498c
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) l.f1968e.a("AES/CTR/NoPadding");
        byte[] c2 = c(bArr2, bArr);
        byte[] bArr3 = (byte[]) c2.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(1, new SecretKeySpec(this.f1951b, "AES"), new IvParameterSpec(bArr3));
        return Vb.c.n(c2, cipher.doFinal(bArr));
    }

    @Override // od.InterfaceC4498c
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) l.f1968e.a("AES/CTR/NoPadding");
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) copyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(2, new SecretKeySpec(this.f1951b, "AES"), new IvParameterSpec(bArr3));
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] doFinal = cipher.doFinal(copyOfRange2);
        if (copyOfRange2.length == 0 && doFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
            doFinal = new byte[0];
        }
        if (Vb.c.t(copyOfRange, c(bArr2, doFinal))) {
            return doFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    public final byte[] c(byte[]... bArr) {
        byte[] Z10;
        int length = bArr.length;
        o oVar = this.f1950a;
        if (length == 0) {
            return oVar.c(16, f1949e);
        }
        byte[] c2 = oVar.c(16, f1948d);
        for (int i10 = 0; i10 < bArr.length - 1; i10++) {
            byte[] bArr2 = bArr[i10];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            c2 = Vb.c.Z(y.L(c2), oVar.c(16, bArr2));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < c2.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - c2.length;
            Z10 = Arrays.copyOf(bArr3, bArr3.length);
            for (int i11 = 0; i11 < c2.length; i11++) {
                int i12 = length2 + i11;
                Z10[i12] = (byte) (Z10[i12] ^ c2[i11]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] copyOf = Arrays.copyOf(bArr3, 16);
            copyOf[bArr3.length] = Byte.MIN_VALUE;
            Z10 = Vb.c.Z(copyOf, y.L(c2));
        }
        return oVar.c(16, Z10);
    }
}
