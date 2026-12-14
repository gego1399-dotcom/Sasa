package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.r6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2532r6 extends M6 {

    /* renamed from: d, reason: collision with root package name */
    public final L6 f32618d;

    public C2532r6(L6 l62) {
        this.f32618d = l62;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final W5 d() {
        L6 l62 = this.f32618d;
        return new C2524q6((String) l62.f31829a, (U5) l62.f31833e);
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final Integer m() {
        return (Integer) this.f32618d.f31834f;
    }
}
