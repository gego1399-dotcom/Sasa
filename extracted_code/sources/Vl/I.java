package Vl;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface I extends Closeable, Flushable {
    M B();

    void G1(C1019j c1019j, long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
