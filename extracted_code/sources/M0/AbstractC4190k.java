package m0;

import java.util.Iterator;

/* renamed from: m0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4190k implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f51590a = C4189j.f51585e.f51589d;

    /* renamed from: b, reason: collision with root package name */
    public int f51591b;

    /* renamed from: c, reason: collision with root package name */
    public int f51592c;

    public final void a(int i10, int i11, Object[] objArr) {
        this.f51590a = objArr;
        this.f51591b = i10;
        this.f51592c = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f51592c < this.f51591b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
