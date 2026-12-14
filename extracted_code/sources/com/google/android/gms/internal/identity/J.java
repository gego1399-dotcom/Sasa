package com.google.android.gms.internal.identity;

import io.sentry.config.a;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class J extends N implements ListIterator {

    /* renamed from: b, reason: collision with root package name */
    public final int f29499b;

    /* renamed from: c, reason: collision with root package name */
    public int f29500c;

    /* renamed from: d, reason: collision with root package name */
    public final L f29501d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(L l10, int i10) {
        super(0);
        int size = l10.size();
        if (i10 < 0 || i10 > size) {
            throw new IndexOutOfBoundsException(a.Z(i10, size, "index"));
        }
        this.f29499b = size;
        this.f29500c = i10;
        this.f29501d = l10;
    }

    public final Object a(int i10) {
        return this.f29501d.get(i10);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f29500c < this.f29499b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f29500c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f29500c;
        this.f29500c = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f29500c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f29500c - 1;
        this.f29500c = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f29500c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
