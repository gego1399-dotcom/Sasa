package com.google.android.gms.common.data;

import Fb.h;
import android.os.Bundle;
import java.io.Closeable;

/* loaded from: classes3.dex */
public interface DataBuffer<T> extends Iterable<T>, h, Closeable {
    void close();

    Object get(int i10);

    int getCount();

    Bundle getMetadata();

    default void release() {
        close();
    }
}
