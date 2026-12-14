package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k9 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final P8 f30292a;

    /* renamed from: b, reason: collision with root package name */
    public int f30293b;

    /* renamed from: c, reason: collision with root package name */
    public int f30294c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l9 f30295d;

    public /* synthetic */ k9(l9 l9Var, P8 p82, int i10) {
        this.f30295d = l9Var;
        this.f30292a = p82;
        int i11 = i10 & 31;
        this.f30293b = i11;
        this.f30294c = i10 >>> (i11 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30293b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f30293b;
        l9 l9Var = this.f30295d;
        AbstractC2184h abstractC2184h = l9Var.f30305b;
        int a2 = abstractC2184h.a();
        Object cast = this.f30292a.f29931b.cast(i10 >= a2 ? l9Var.f30306c.d(i10 - a2) : abstractC2184h.d(i10));
        int i11 = this.f30294c;
        if (i11 == 0) {
            this.f30293b = -1;
            return cast;
        }
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i11) + 1;
        this.f30294c >>>= numberOfTrailingZeros;
        this.f30293b += numberOfTrailingZeros;
        return cast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
