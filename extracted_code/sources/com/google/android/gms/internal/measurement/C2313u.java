package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2313u extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final int f30438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2323v f30439b;

    public C2313u(C2323v c2323v, int i10) {
        this.f30439b = c2323v;
        this.f30438a = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.f30439b.f30459a, f(), n(), obj, this.f30438a == -1 ? C2323v.f30458f : C2333w.f30473b) >= 0;
    }

    public final int f() {
        int i10 = this.f30438a;
        if (i10 == -1) {
            return 0;
        }
        return this.f30439b.f30460b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ae.j(1, this);
    }

    public final int n() {
        return this.f30439b.f30460b[this.f30438a + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return n() - f();
    }
}
