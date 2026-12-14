package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* loaded from: classes3.dex */
public final class b8 {

    /* renamed from: g, reason: collision with root package name */
    public static final BigInteger f32201g;

    /* renamed from: h, reason: collision with root package name */
    public static final BigInteger f32202h;

    /* renamed from: a, reason: collision with root package name */
    public Integer f32203a = null;

    /* renamed from: b, reason: collision with root package name */
    public BigInteger f32204b = d8.f32255g;

    /* renamed from: c, reason: collision with root package name */
    public c8 f32205c = null;

    /* renamed from: d, reason: collision with root package name */
    public c8 f32206d = null;

    /* renamed from: e, reason: collision with root package name */
    public Integer f32207e = null;

    /* renamed from: f, reason: collision with root package name */
    public U5 f32208f = U5.f32061K;

    static {
        BigInteger valueOf = BigInteger.valueOf(2L);
        f32201g = valueOf;
        f32202h = valueOf.pow(256);
    }

    public final void a(int i10) {
        this.f32203a = Integer.valueOf(i10);
    }

    public final void b(int i10) {
        if (i10 < 0) {
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i10)));
        }
        this.f32207e = Integer.valueOf(i10);
    }

    public final d8 c() {
        Integer num = this.f32203a;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (this.f32204b == null) {
            throw new GeneralSecurityException("publicExponent is not set");
        }
        if (this.f32205c == null) {
            throw new GeneralSecurityException("signature hash type is not set");
        }
        if (this.f32206d == null) {
            throw new GeneralSecurityException("mgf1 hash type is not set");
        }
        if (this.f32208f == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (this.f32207e == null) {
            throw new GeneralSecurityException("salt length is not set");
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.f32203a, 2048));
        }
        if (this.f32205c != this.f32206d) {
            throw new GeneralSecurityException("MGF1 hash is different from signature hash");
        }
        BigInteger bigInteger = this.f32204b;
        int compareTo = bigInteger.compareTo(d8.f32255g);
        if (compareTo != 0) {
            if (compareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f32201g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f32202h) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new d8(this.f32203a.intValue(), this.f32204b, this.f32208f, this.f32205c, this.f32206d, this.f32207e.intValue());
    }
}
