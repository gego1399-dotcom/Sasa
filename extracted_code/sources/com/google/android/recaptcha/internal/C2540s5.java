package com.google.android.recaptcha.internal;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.recaptcha.internal.s5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2540s5 extends AbstractC2597z {

    /* renamed from: b, reason: collision with root package name */
    public final Object f32644b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f32645c;

    public C2540s5(Object obj) {
        super(1);
        this.f32644b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f32645c;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2597z, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (this.f32645c) {
            throw new NoSuchElementException();
        }
        this.f32645c = true;
        return this.f32644b;
    }
}
