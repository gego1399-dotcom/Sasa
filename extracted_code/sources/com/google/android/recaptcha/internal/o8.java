package com.google.android.recaptcha.internal;

import java.io.Serializable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class o8 implements Y5 {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f32573f = {48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32574a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f32575b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f32576c;

    /* renamed from: d, reason: collision with root package name */
    public final PublicKey f32577d;

    /* renamed from: e, reason: collision with root package name */
    public final Serializable f32578e;

    public /* synthetic */ o8(RSAPublicKey rSAPublicKey, EnumC2499o enumC2499o, byte[] bArr, byte[] bArr2) {
        if (AbstractC2389b6.a()) {
            throw new GeneralSecurityException("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
        }
        M6.e(enumC2499o);
        M6.n(rSAPublicKey.getModulus().bitLength());
        M6.s(rSAPublicKey.getPublicExponent());
        this.f32577d = rSAPublicKey;
        this.f32578e = enumC2499o;
        this.f32575b = bArr;
        this.f32576c = bArr2;
    }

    public static o8 b(Q7 q72) {
        Provider h6 = AbstractC2550t6.h();
        if (h6 == null) {
            throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
        }
        if (AbstractC2550t6.l(1)) {
            return new o8(q72.f31937e.b(), q72.f31938f.b(), q72.f31936d.f31857a.equals(U5.f32052B) ? new byte[]{0} : new byte[0], h6);
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        switch (this.f32574a) {
            case 0:
                byte[] bArr3 = this.f32575b;
                int length = bArr3.length;
                if (bArr.length != length + 64) {
                    throw new GeneralSecurityException("Invalid signature length: 64");
                }
                if (!U6.b(bArr3, bArr)) {
                    throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                }
                Signature signature = Signature.getInstance("Ed25519", (Provider) this.f32578e);
                signature.initVerify(this.f32577d);
                signature.update(bArr2);
                signature.update(this.f32576c);
                try {
                    if (signature.verify(bArr, length, 64)) {
                        return;
                    }
                } catch (RuntimeException unused) {
                }
                throw new GeneralSecurityException("Signature check failed.");
            default:
                byte[] bArr4 = this.f32575b;
                int length2 = bArr4.length;
                if (length2 == 0) {
                    c(bArr, bArr2);
                    return;
                } else {
                    if (!U6.b(bArr4, bArr)) {
                        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                    }
                    c(Arrays.copyOfRange(bArr, length2, bArr.length), bArr2);
                    return;
                }
        }
    }

    public void c(byte[] bArr, byte[] bArr2) {
        byte[] g8;
        int i10;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.f32577d;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int bitLength = (modulus.bitLength() + 7) / 8;
        if (bitLength != bArr.length) {
            throw new GeneralSecurityException("invalid signature's length");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            throw new GeneralSecurityException("signature out of range");
        }
        byte[] q5 = M6.q(bigInteger.modPow(publicExponent, modulus), bitLength);
        EnumC2499o enumC2499o = (EnumC2499o) this.f32578e;
        M6.e(enumC2499o);
        MessageDigest messageDigest = (MessageDigest) C2481m.f32500c.f32502a.a(AbstractC2550t6.q(enumC2499o));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f32576c;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] digest = messageDigest.digest();
        int ordinal = enumC2499o.ordinal();
        int i11 = 2;
        if (ordinal == 2) {
            g8 = M6.g("3031300d060960864801650304020105000420");
        } else if (ordinal == 3) {
            g8 = M6.g("3041300d060960864801650304020205000430");
        } else {
            if (ordinal != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(enumC2499o.toString()));
            }
            g8 = M6.g("3051300d060960864801650304020305000440");
        }
        int length = digest.length;
        int i12 = length + 19;
        if (bitLength < length + 30) {
            throw new GeneralSecurityException("intended encoded message length too short");
        }
        byte[] bArr4 = new byte[bitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i13 = 0;
        while (true) {
            i10 = i11 + 1;
            if (i13 >= (bitLength - i12) - 3) {
                break;
            }
            bArr4[i11] = -1;
            i13++;
            i11 = i10;
        }
        bArr4[i11] = 0;
        System.arraycopy(g8, 0, bArr4, i10, 19);
        System.arraycopy(digest, 0, bArr4, i11 + 20, digest.length);
        if (!MessageDigest.isEqual(q5, bArr4)) {
            throw new GeneralSecurityException("invalid signature");
        }
    }

    public o8(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) {
        if (AbstractC2550t6.l(1)) {
            if (bArr.length == 32) {
                this.f32577d = KeyFactory.getInstance("Ed25519", provider).generatePublic(new X509EncodedKeySpec(M6.i(f32573f, bArr)));
                this.f32575b = bArr2;
                this.f32576c = bArr3;
                this.f32578e = provider;
                return;
            }
            throw new IllegalArgumentException("Given public key's length is not 32.");
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }
}
