package Ak;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class E implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f863a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f863a) {
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f863a) {
            case 0:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f863a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
