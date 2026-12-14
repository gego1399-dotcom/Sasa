package Ig;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class F implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public H f7960a;

    /* renamed from: b, reason: collision with root package name */
    public H f7961b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f7962c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I f7963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7964e;

    public F(I i10, int i11) {
        this.f7964e = i11;
        this.f7963d = i10;
        this.f7960a = i10.f7979c.f7970d;
        this.f7962c = i10.f7981e;
    }

    public final Object a() {
        return b();
    }

    public final H b() {
        H h6 = this.f7960a;
        I i10 = this.f7963d;
        if (h6 == i10.f7979c) {
            throw new NoSuchElementException();
        }
        if (i10.f7981e != this.f7962c) {
            throw new ConcurrentModificationException();
        }
        this.f7960a = h6.f7970d;
        this.f7961b = h6;
        return h6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7960a != this.f7963d.f7979c;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f7964e) {
            case 1:
                return b().f7972f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        H h6 = this.f7961b;
        if (h6 == null) {
            throw new IllegalStateException();
        }
        I i10 = this.f7963d;
        i10.c(h6, true);
        this.f7961b = null;
        this.f7962c = i10.f7981e;
    }
}
