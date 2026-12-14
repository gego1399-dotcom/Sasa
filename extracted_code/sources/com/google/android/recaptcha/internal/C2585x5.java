package com.google.android.recaptcha.internal;

import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.x5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2585x5 extends AbstractC2469k5 {

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f32811c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f32812d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f32813e;

    public C2585x5(int i10, int i11, Object[] objArr) {
        this.f32811c = objArr;
        this.f32812d = i10;
        this.f32813e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        M6.t(i10, this.f32813e);
        Object obj = this.f32811c[i10 + i10 + this.f32812d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32813e;
    }
}
