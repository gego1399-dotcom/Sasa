package com.google.android.recaptcha.internal;

import java.math.BigInteger;

/* renamed from: com.google.android.recaptcha.internal.f6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2425f6 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2425f6 f32317d;

    /* renamed from: a, reason: collision with root package name */
    public final BigInteger f32318a;

    /* renamed from: b, reason: collision with root package name */
    public final BigInteger f32319b;

    /* renamed from: c, reason: collision with root package name */
    public final BigInteger f32320c;

    static {
        BigInteger bigInteger = BigInteger.ONE;
        f32317d = new C2425f6(bigInteger, bigInteger, BigInteger.ZERO);
    }

    public C2425f6(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f32318a = bigInteger;
        this.f32319b = bigInteger2;
        this.f32320c = bigInteger3;
    }
}
