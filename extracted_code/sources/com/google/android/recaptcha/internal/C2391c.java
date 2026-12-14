package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* renamed from: com.google.android.recaptcha.internal.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2391c implements Y5 {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f32209f = new byte[0];

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f32210g = {0};

    /* renamed from: a, reason: collision with root package name */
    public final RSAPublicKey f32211a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32212b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f32213c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f32214d;

    /* renamed from: e, reason: collision with root package name */
    public final Provider f32215e;

    public C2391c(RSAPublicKey rSAPublicKey, V7 v72, byte[] bArr, byte[] bArr2, Provider provider) {
        String str;
        if (!AbstractC2550t6.l(2)) {
            throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        M6.n(rSAPublicKey.getModulus().bitLength());
        M6.s(rSAPublicKey.getPublicExponent());
        this.f32211a = rSAPublicKey;
        if (v72 == V7.f32108b) {
            str = "SHA256withRSA";
        } else if (v72 == V7.f32109c) {
            str = "SHA384withRSA";
        } else {
            if (v72 != V7.f32110d) {
                throw new GeneralSecurityException("unknown hash type");
            }
            str = "SHA512withRSA";
        }
        this.f32212b = str;
        this.f32213c = bArr;
        this.f32214d = bArr2;
        this.f32215e = provider;
    }

    public static C2391c b(Z7 z72, Provider provider) {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", provider);
        BigInteger bigInteger = z72.f32151e;
        W7 w72 = z72.f32150d;
        return new C2391c((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, w72.f32121b)), w72.f32123d, z72.f32152f.b(), w72.f32122c.equals(U5.f32056F) ? f32210g : f32209f, provider);
    }

    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f32213c;
        if (!U6.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature = Signature.getInstance(this.f32212b, this.f32215e);
        signature.initVerify(this.f32211a);
        signature.update(bArr2);
        byte[] bArr4 = this.f32214d;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            if (signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length))) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        throw new GeneralSecurityException("Invalid signature");
    }
}
