package com.google.android.recaptcha.internal;

import java.math.BigInteger;

/* loaded from: classes3.dex */
public final class f8 extends j8 {

    /* renamed from: d, reason: collision with root package name */
    public final d8 f32330d;

    /* renamed from: e, reason: collision with root package name */
    public final BigInteger f32331e;

    /* renamed from: f, reason: collision with root package name */
    public final C2534s f32332f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f32333g;

    public f8(d8 d8Var, BigInteger bigInteger, C2534s c2534s, Integer num) {
        this.f32330d = d8Var;
        this.f32331e = bigInteger;
        this.f32332f = c2534s;
        this.f32333g = num;
    }

    @Override // com.google.android.recaptcha.internal.j8
    public final C2534s H() {
        return this.f32332f;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final /* synthetic */ W5 d() {
        return this.f32330d;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final Integer m() {
        return this.f32333g;
    }
}
