package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class L implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f29796a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f29797b;

    public L(C2284r0 c2284r0, Iterator it, Iterator it2) {
        this.f29796a = it;
        this.f29797b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f29796a.hasNext()) {
            return true;
        }
        return this.f29797b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f29796a;
        if (it.hasNext()) {
            return new J2(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f29797b;
        if (it2.hasNext()) {
            return new J2((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
