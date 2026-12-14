package com.google.android.gms.common.api;

import Fb.j;
import Fb.k;
import android.os.Bundle;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataBuffer;
import com.google.android.gms.common.data.DataBufferIterator;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class DataBufferResponse<T, R extends AbstractDataBuffer<T> & k> extends j implements DataBuffer<T> {
    public DataBufferResponse() {
    }

    @Override // com.google.android.gms.common.data.DataBuffer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((AbstractDataBuffer) this.f5106a).release();
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final Object get(int i10) {
        return ((AbstractDataBuffer) this.f5106a).get(i10);
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final int getCount() {
        return ((AbstractDataBuffer) this.f5106a).getCount();
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final Bundle getMetadata() {
        return ((AbstractDataBuffer) this.f5106a).getMetadata();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        AbstractDataBuffer abstractDataBuffer = (AbstractDataBuffer) this.f5106a;
        abstractDataBuffer.getClass();
        return new DataBufferIterator(abstractDataBuffer);
    }

    @Override // com.google.android.gms.common.data.DataBuffer, Fb.h
    public final void release() {
        ((AbstractDataBuffer) this.f5106a).release();
    }

    /* JADX WARN: Incorrect types in method signature: (TR;)V */
    /* JADX WARN: Multi-variable type inference failed */
    public DataBufferResponse(AbstractDataBuffer abstractDataBuffer) {
        super(abstractDataBuffer);
    }
}
