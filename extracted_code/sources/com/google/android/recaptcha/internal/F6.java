package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class F6 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f31660a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f31661b;

    public /* synthetic */ F6(Iterator it, Iterator it2) {
        this.f31660a = it;
        this.f31661b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31660a.hasNext() || this.f31661b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it = this.f31660a;
        return it.hasNext() ? it.next() : this.f31661b.next();
    }
}
