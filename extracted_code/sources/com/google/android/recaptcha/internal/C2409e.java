package com.google.android.recaptcha.internal;

import android.os.Build;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2409e implements Y5 {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f32262g = new byte[0];

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f32263h = {0};

    /* renamed from: a, reason: collision with root package name */
    public final RSAPublicKey f32264a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32265b;

    /* renamed from: c, reason: collision with root package name */
    public final PSSParameterSpec f32266c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f32267d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f32268e;

    /* renamed from: f, reason: collision with root package name */
    public final Provider f32269f;

    public C2409e(RSAPublicKey rSAPublicKey, c8 c8Var, c8 c8Var2, int i10, byte[] bArr, byte[] bArr2, Provider provider) {
        String str;
        String str2;
        MGF1ParameterSpec mGF1ParameterSpec;
        if (!AbstractC2550t6.l(2)) {
            throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (!c8Var.equals(c8Var2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        M6.n(rSAPublicKey.getModulus().bitLength());
        M6.s(rSAPublicKey.getPublicExponent());
        this.f32264a = rSAPublicKey;
        if (c8Var == c8.f32230b) {
            str = "SHA256withRSA/PSS";
        } else if (c8Var == c8.f32231c) {
            str = "SHA384withRSA/PSS";
        } else {
            if (c8Var != c8.f32232d) {
                throw new IllegalArgumentException("Unsupported hash: ".concat(String.valueOf(c8Var)));
            }
            str = "SHA512withRSA/PSS";
        }
        this.f32265b = str;
        c8 c8Var3 = c8.f32232d;
        c8 c8Var4 = c8.f32231c;
        c8 c8Var5 = c8.f32230b;
        if (c8Var == c8Var5) {
            str2 = "SHA-256";
        } else if (c8Var == c8Var4) {
            str2 = "SHA-384";
        } else {
            if (c8Var != c8Var3) {
                throw new IllegalArgumentException("Unsupported MD hash: ".concat(String.valueOf(c8Var)));
            }
            str2 = "SHA-512";
        }
        if (c8Var2 == c8Var5) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (c8Var2 == c8Var4) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (c8Var2 != c8Var3) {
                throw new IllegalArgumentException("Unsupported MGF1 hash: ".concat(String.valueOf(c8Var2)));
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        this.f32266c = new PSSParameterSpec(str2, "MGF1", mGF1ParameterSpec, i10, 1);
        this.f32267d = bArr;
        this.f32268e = bArr2;
        this.f32269f = provider;
    }

    public static C2409e b(f8 f8Var) {
        int i10 = U6.f32085a;
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project")) {
            (!Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT)).getClass();
        }
        Provider h6 = AbstractC2550t6.h();
        if (h6 == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", h6);
        BigInteger bigInteger = f8Var.f32331e;
        d8 d8Var = f8Var.f32330d;
        return new C2409e((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, d8Var.f32257b)), d8Var.f32259d, d8Var.f32260e, d8Var.f32261f, f8Var.f32332f.b(), d8Var.f32258c.equals(U5.f32060J) ? f32263h : f32262g, h6);
    }

    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f32267d;
        if (!U6.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature = Signature.getInstance(this.f32265b, this.f32269f);
        signature.initVerify(this.f32264a);
        signature.setParameter(this.f32266c);
        signature.update(bArr2);
        byte[] bArr4 = this.f32268e;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (!signature.verify(bArr, length2, length - length2)) {
            throw new GeneralSecurityException("signature verification failed");
        }
    }
}
