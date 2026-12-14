package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class E0 extends AbstractList implements RandomAccess, InterfaceC2055e0 {

    /* renamed from: a, reason: collision with root package name */
    public final C2053d0 f29352a;

    public E0(C2053d0 c2053d0) {
        this.f29352a = c2053d0;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2055e0
    public final List C() {
        return Collections.unmodifiableList(this.f29352a.f29401b);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2055e0
    public final InterfaceC2055e0 a() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return this.f29352a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new D0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new C0(this, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29352a.f29401b.size();
    }
}
