package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class k0 extends AbstractList implements I, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final H f32950a;

    public k0(H h6) {
        this.f32950a = h6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final void A0(C2613h c2613h) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final List e() {
        return Collections.unmodifiableList(this.f32950a.f32883b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final I g() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f32950a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        Ak.M m = new Ak.M(2);
        m.f880b = this.f32950a.iterator();
        return m;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final Object j(int i10) {
        return this.f32950a.f32883b.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        Ak.L l10 = new Ak.L(1);
        l10.f878b = this.f32950a.listIterator(i10);
        return l10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32950a.size();
    }
}
