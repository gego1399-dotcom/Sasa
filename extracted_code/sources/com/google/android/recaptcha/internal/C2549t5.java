package com.google.android.recaptcha.internal;

import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.t5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2549t5 extends AbstractC2469k5 {

    /* renamed from: e, reason: collision with root package name */
    public static final C2549t5 f32662e = new C2549t5(0, new Object[0]);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f32663c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f32664d;

    public C2549t5(int i10, Object[] objArr) {
        this.f32663c = objArr;
        this.f32664d = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        M6.t(i10, this.f32664d);
        Object obj = this.f32663c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final Object[] n() {
        return this.f32663c;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int r() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2433g5
    public final int s() {
        return this.f32664d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32664d;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2469k5, com.google.android.recaptcha.internal.AbstractC2433g5
    public final int w(Object[] objArr) {
        Object[] objArr2 = this.f32663c;
        int i10 = this.f32664d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }
}
