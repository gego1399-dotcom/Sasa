package Qj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class i implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final long f12968a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12969b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12970c;

    /* renamed from: d, reason: collision with root package name */
    public long f12971d;

    public i(long j10, long j11, long j12) {
        this.f12968a = j12;
        this.f12969b = j11;
        boolean z5 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z5 = true;
        }
        this.f12970c = z5;
        this.f12971d = z5 ? j10 : j11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12970c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j10 = this.f12971d;
        if (j10 != this.f12969b) {
            this.f12971d = this.f12968a + j10;
        } else {
            if (!this.f12970c) {
                throw new NoSuchElementException();
            }
            this.f12970c = false;
        }
        return Long.valueOf(j10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
