package Zk;

import Wk.r;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class m implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19408a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f19409b = true;

    /* renamed from: c, reason: collision with root package name */
    public final Object f19410c;

    public /* synthetic */ m(int i10, Object obj) {
        this.f19408a = i10;
        this.f19410c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f19408a) {
        }
        return this.f19409b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f19408a) {
            case 0:
                if (!this.f19409b) {
                    throw new NoSuchElementException();
                }
                this.f19409b = false;
                return this.f19410c;
            case 1:
                if (!this.f19409b) {
                    throw new NoSuchElementException();
                }
                this.f19409b = false;
                return this.f19410c;
            default:
                if (!this.f19409b) {
                    throw new NoSuchElementException();
                }
                this.f19409b = false;
                return ((r) this.f19410c).f18071a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f19408a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
