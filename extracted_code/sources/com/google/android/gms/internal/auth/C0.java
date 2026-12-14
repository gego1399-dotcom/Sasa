package com.google.android.gms.internal.auth;

import java.util.ListIterator;

/* loaded from: classes3.dex */
public final class C0 implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    public final ListIterator f29348a;

    public C0(E0 e02, int i10) {
        this.f29348a = e02.f29352a.listIterator(i10);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f29348a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f29348a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f29348a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f29348a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f29348a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f29348a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
