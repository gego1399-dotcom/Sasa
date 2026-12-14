package com.google.android.recaptcha.internal;

import java.security.spec.ECPoint;

/* loaded from: classes3.dex */
public final class K7 extends j8 {

    /* renamed from: d, reason: collision with root package name */
    public final H7 f31816d;

    /* renamed from: e, reason: collision with root package name */
    public final ECPoint f31817e;

    /* renamed from: f, reason: collision with root package name */
    public final C2534s f31818f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f31819g;

    public K7(H7 h72, ECPoint eCPoint, C2534s c2534s, Integer num) {
        this.f31816d = h72;
        this.f31817e = eCPoint;
        this.f31818f = c2534s;
        this.f31819g = num;
    }

    @Override // com.google.android.recaptcha.internal.j8
    public final C2534s H() {
        return this.f31818f;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final /* synthetic */ W5 d() {
        return this.f31816d;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final Integer m() {
        return this.f31819g;
    }
}
