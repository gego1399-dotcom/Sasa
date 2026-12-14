package com.google.android.gms.common.data;

import A.B;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public class DataBufferIterator<T> implements Iterator<T> {

    /* renamed from: a, reason: collision with root package name */
    public final DataBuffer f28944a;

    /* renamed from: b, reason: collision with root package name */
    public int f28945b = -1;

    public DataBufferIterator(DataBuffer dataBuffer) {
        this.f28944a = (DataBuffer) Preconditions.checkNotNull(dataBuffer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28945b < this.f28944a.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            int i10 = this.f28945b;
            throw new NoSuchElementException(B.j(i10, "Cannot advance the iterator beyond ", new StringBuilder(String.valueOf(i10).length() + 35)));
        }
        int i11 = this.f28945b + 1;
        this.f28945b = i11;
        return this.f28944a.get(i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
