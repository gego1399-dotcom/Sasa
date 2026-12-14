package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class H0 extends AbstractList implements Z, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final Y f33383a;

    public H0(Y y6) {
        this.f33383a = y6;
    }

    @Override // com.google.protobuf.Z
    public final List e() {
        return Collections.unmodifiableList(this.f33383a.f33437b);
    }

    @Override // com.google.protobuf.Z
    public final Z g() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f33383a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        Ak.M m = new Ak.M(3);
        m.f880b = this.f33383a.iterator();
        return m;
    }

    @Override // com.google.protobuf.Z
    public final Object j(int i10) {
        return this.f33383a.f33437b.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        Ak.L l10 = new Ak.L(2);
        l10.f878b = this.f33383a.listIterator(i10);
        return l10;
    }

    @Override // com.google.protobuf.Z
    public final void p(AbstractC2663k abstractC2663k) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33383a.size();
    }
}
