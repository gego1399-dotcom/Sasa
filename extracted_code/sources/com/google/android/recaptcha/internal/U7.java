package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* loaded from: classes3.dex */
public final class U7 {

    /* renamed from: e, reason: collision with root package name */
    public static final BigInteger f32086e;

    /* renamed from: f, reason: collision with root package name */
    public static final BigInteger f32087f;

    /* renamed from: a, reason: collision with root package name */
    public Integer f32088a = null;

    /* renamed from: b, reason: collision with root package name */
    public BigInteger f32089b = W7.f32119e;

    /* renamed from: c, reason: collision with root package name */
    public V7 f32090c = null;

    /* renamed from: d, reason: collision with root package name */
    public U5 f32091d = U5.f32057G;

    static {
        BigInteger valueOf = BigInteger.valueOf(2L);
        f32086e = valueOf;
        f32087f = valueOf.pow(256);
    }

    public final void a(int i10) {
        this.f32088a = Integer.valueOf(i10);
    }

    public final W7 b() {
        Integer num = this.f32088a;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (this.f32089b == null) {
            throw new GeneralSecurityException("publicExponent is not set");
        }
        if (this.f32090c == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (this.f32091d == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f32088a));
        }
        BigInteger bigInteger = this.f32089b;
        int compareTo = bigInteger.compareTo(W7.f32119e);
        if (compareTo != 0) {
            if (compareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f32086e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f32087f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new W7(this.f32088a.intValue(), this.f32089b, this.f32091d, this.f32090c);
    }
}
