package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.v2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2326v2 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f30467a;

    public C2326v2(Iterator it) {
        this.f30467a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30467a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new J2((String) this.f30467a.next());
    }
}
