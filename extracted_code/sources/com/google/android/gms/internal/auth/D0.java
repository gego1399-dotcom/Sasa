package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class D0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f29350a;

    public D0(E0 e02) {
        this.f29350a = e02.f29352a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29350a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f29350a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
