package Qj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f12953a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12954b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12955c;

    /* renamed from: d, reason: collision with root package name */
    public int f12956d;

    public b(char c2, char c4, int i10) {
        this.f12953a = i10;
        this.f12954b = c4;
        boolean z5 = false;
        if (i10 <= 0 ? Intrinsics.e(c2, c4) >= 0 : Intrinsics.e(c2, c4) <= 0) {
            z5 = true;
        }
        this.f12955c = z5;
        this.f12956d = z5 ? c2 : c4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12955c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f12956d;
        if (i10 != this.f12954b) {
            this.f12956d = this.f12953a + i10;
        } else {
            if (!this.f12955c) {
                throw new NoSuchElementException();
            }
            this.f12955c = false;
        }
        return Character.valueOf((char) i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
