package com.google.android.recaptcha.internal;

import java.security.spec.ECParameterSpec;

/* loaded from: classes3.dex */
public final class F7 {

    /* renamed from: c, reason: collision with root package name */
    public static final F7 f31662c = new F7("NIST_P256", AbstractC2434g6.f32344a);

    /* renamed from: d, reason: collision with root package name */
    public static final F7 f31663d = new F7("NIST_P384", AbstractC2434g6.f32345b);

    /* renamed from: e, reason: collision with root package name */
    public static final F7 f31664e = new F7("NIST_P521", AbstractC2434g6.f32346c);

    /* renamed from: a, reason: collision with root package name */
    public final String f31665a;

    /* renamed from: b, reason: collision with root package name */
    public final ECParameterSpec f31666b;

    public F7(String str, ECParameterSpec eCParameterSpec) {
        this.f31665a = str;
        this.f31666b = eCParameterSpec;
    }

    public final String toString() {
        return this.f31665a;
    }
}
