package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* renamed from: com.google.android.recaptcha.internal.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2597z implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32841a;

    public abstract byte a();

    @Override // java.util.Iterator, java.util.ListIterator
    public /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f32841a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
