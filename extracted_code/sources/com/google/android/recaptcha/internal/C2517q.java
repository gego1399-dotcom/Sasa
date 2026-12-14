package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* renamed from: com.google.android.recaptcha.internal.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2517q implements Y5 {

    /* renamed from: a, reason: collision with root package name */
    public final RSAPublicKey f32593a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC2499o f32594b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC2499o f32595c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32596d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f32597e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f32598f;

    public /* synthetic */ C2517q(RSAPublicKey rSAPublicKey, EnumC2499o enumC2499o, EnumC2499o enumC2499o2, int i10, byte[] bArr, byte[] bArr2) {
        if (AbstractC2389b6.a()) {
            throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        M6.e(enumC2499o);
        if (!enumC2499o.equals(enumC2499o2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        M6.n(rSAPublicKey.getModulus().bitLength());
        M6.s(rSAPublicKey.getPublicExponent());
        this.f32593a = rSAPublicKey;
        this.f32594b = enumC2499o;
        this.f32595c = enumC2499o2;
        this.f32596d = i10;
        this.f32597e = bArr;
        this.f32598f = bArr2;
    }

    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f32597e;
        int length = bArr3.length;
        if (length == 0) {
            b(bArr, bArr2);
        } else {
            if (!U6.b(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        RSAPublicKey rSAPublicKey = this.f32593a;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int bitLength = modulus.bitLength() + 7;
        int bitLength2 = modulus.bitLength() + 6;
        if (bitLength / 8 != bArr.length) {
            throw new GeneralSecurityException("invalid signature's length");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            throw new GeneralSecurityException("signature out of range");
        }
        byte[] q5 = M6.q(bigInteger.modPow(publicExponent, modulus), bitLength2 / 8);
        int bitLength3 = modulus.bitLength() - 1;
        EnumC2499o enumC2499o = this.f32594b;
        M6.e(enumC2499o);
        C2481m c2481m = C2481m.f32500c;
        MessageDigest messageDigest = (MessageDigest) c2481m.f32502a.a(AbstractC2550t6.q(enumC2499o));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f32598f;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] digest = messageDigest.digest();
        int digestLength = messageDigest.getDigestLength();
        int length = q5.length;
        int i10 = this.f32596d;
        if (length < digestLength + i10 + 2) {
            throw new GeneralSecurityException("inconsistent");
        }
        if (q5[length - 1] != -68) {
            throw new GeneralSecurityException("inconsistent");
        }
        int i11 = length - digestLength;
        int i12 = i11 - 1;
        byte[] copyOf = Arrays.copyOf(q5, i12);
        int length2 = copyOf.length;
        byte[] copyOfRange = Arrays.copyOfRange(q5, length2, length2 + digestLength);
        int i13 = 0;
        while (true) {
            long j10 = (length * 8) - bitLength3;
            if (i13 < j10) {
                if (((copyOf[i13 / 8] >> (7 - (i13 % 8))) & 1) != 0) {
                    throw new GeneralSecurityException("inconsistent");
                }
                i13++;
            } else {
                MessageDigest messageDigest2 = (MessageDigest) c2481m.f32502a.a(AbstractC2550t6.q(this.f32595c));
                int digestLength2 = messageDigest2.getDigestLength();
                byte[] bArr4 = new byte[i12];
                int i14 = 0;
                int i15 = 0;
                while (i14 <= (i11 - 2) / digestLength2) {
                    messageDigest2.reset();
                    messageDigest2.update(copyOfRange);
                    int i16 = i10;
                    messageDigest2.update(M6.q(BigInteger.valueOf(i14), 4));
                    byte[] digest2 = messageDigest2.digest();
                    int length3 = digest2.length;
                    System.arraycopy(digest2, 0, bArr4, i15, Math.min(length3, i12 - i15));
                    i15 += length3;
                    i14++;
                    i10 = i16;
                    messageDigest2 = messageDigest2;
                }
                int i17 = i10;
                byte[] bArr5 = new byte[i12];
                for (int i18 = 0; i18 < i12; i18++) {
                    bArr5[i18] = (byte) (bArr4[i18] ^ copyOf[i18]);
                }
                for (int i19 = 0; i19 <= j10; i19++) {
                    int i20 = i19 / 8;
                    bArr5[i20] = (byte) ((~(1 << (7 - (i19 % 8)))) & bArr5[i20]);
                }
                int i21 = 0;
                while (true) {
                    int i22 = (i11 - i17) - 2;
                    if (i21 >= i22) {
                        if (bArr5[i22] != 1) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        byte[] copyOfRange2 = Arrays.copyOfRange(bArr5, i12 - i17, i12);
                        int i23 = digestLength + 8;
                        byte[] bArr6 = new byte[i23 + i17];
                        System.arraycopy(digest, 0, bArr6, 8, digest.length);
                        System.arraycopy(copyOfRange2, 0, bArr6, i23, copyOfRange2.length);
                        if (!MessageDigest.isEqual(messageDigest.digest(bArr6), copyOfRange)) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        return;
                    }
                    if (bArr5[i21] != 0) {
                        throw new GeneralSecurityException("inconsistent");
                    }
                    i21++;
                }
            }
        }
    }
}
