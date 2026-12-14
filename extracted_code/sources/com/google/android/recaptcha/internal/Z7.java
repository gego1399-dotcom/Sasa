package com.google.android.recaptcha.internal;

import java.math.BigInteger;

/* loaded from: classes3.dex */
public final class Z7 extends j8 {

    /* renamed from: d, reason: collision with root package name */
    public final W7 f32150d;

    /* renamed from: e, reason: collision with root package name */
    public final BigInteger f32151e;

    /* renamed from: f, reason: collision with root package name */
    public final C2534s f32152f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f32153g;

    public Z7(W7 w72, BigInteger bigInteger, C2534s c2534s, Integer num) {
        this.f32150d = w72;
        this.f32151e = bigInteger;
        this.f32152f = c2534s;
        this.f32153g = num;
    }

    @Override // com.google.android.recaptcha.internal.j8
    public final C2534s H() {
        return this.f32152f;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final /* synthetic */ W5 d() {
        return this.f32150d;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final Integer m() {
        return this.f32153g;
    }
}
