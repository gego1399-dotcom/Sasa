package com.google.android.recaptcha.internal;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class Z4 extends AbstractC2388b5 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f32147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2415e5 f32148g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z4(C2415e5 c2415e5, int i10) {
        super(c2415e5);
        this.f32147f = i10;
        switch (i10) {
            case 1:
                Objects.requireNonNull(c2415e5);
                this.f32148g = c2415e5;
                super(c2415e5);
                break;
            case 2:
                Objects.requireNonNull(c2415e5);
                this.f32148g = c2415e5;
                super(c2415e5);
                break;
            default:
                Objects.requireNonNull(c2415e5);
                this.f32148g = c2415e5;
                break;
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2388b5
    public final Object b(int i10) {
        switch (this.f32147f) {
            case 0:
                return this.f32148g.a()[i10];
            case 1:
                return new C2397c5(this.f32148g, i10);
            default:
                return this.f32148g.b()[i10];
        }
    }
}
