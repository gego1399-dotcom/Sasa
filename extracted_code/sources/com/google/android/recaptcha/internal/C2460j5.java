package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.j5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2460j5 extends AbstractC2469k5 {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f32439c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f32440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC2469k5 f32441e;

    public C2460j5(AbstractC2469k5 abstractC2469k5, int i10, int i11) {
        this.f32441e = abstractC2469k5;
        this.f32439c = i10;
        this.f32440d = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        M6.t(i10, this.f32440d);
        return this.f32441e.get(i10 + this.f32439c);
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final Object[] n() {
        return this.f32441e.n();
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int r() {
        return this.f32441e.r() + this.f32439c;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int s() {
        return this.f32441e.r() + this.f32439c + this.f32440d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32440d;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2469k5, java.util.List
    /* renamed from: x */
    public final AbstractC2469k5 subList(int i10, int i11) {
        M6.x(i10, i11, this.f32440d);
        int i12 = this.f32439c;
        return this.f32441e.subList(i10 + i12, i11 + i12);
    }
}
