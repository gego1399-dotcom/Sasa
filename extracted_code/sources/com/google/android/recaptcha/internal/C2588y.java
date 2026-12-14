package com.google.android.recaptcha.internal;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.recaptcha.internal.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2588y extends AbstractC2597z {

    /* renamed from: b, reason: collision with root package name */
    public int f32816b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32817c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f32818d;

    public C2588y(E e10) {
        super(0);
        this.f32818d = e10;
        this.f32816b = 0;
        this.f32817c = e10.s();
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2597z
    public final byte a() {
        int i10 = this.f32816b;
        if (i10 >= this.f32817c) {
            throw new NoSuchElementException();
        }
        this.f32816b = i10 + 1;
        return this.f32818d.r(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32816b < this.f32817c;
    }
}
