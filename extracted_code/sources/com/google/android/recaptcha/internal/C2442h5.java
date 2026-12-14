package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.h5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2442h5 extends X4 {

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC2469k5 f32371d;

    public C2442h5(AbstractC2469k5 abstractC2469k5, int i10) {
        super(abstractC2469k5.size(), i10);
        this.f32371d = abstractC2469k5;
    }

    @Override // com.google.android.recaptcha.internal.X4
    public final Object b(int i10) {
        return this.f32371d.get(i10);
    }
}
