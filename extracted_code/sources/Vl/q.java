package Vl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class q implements I {

    /* renamed from: a, reason: collision with root package name */
    public final I f17180a;

    public q(I delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f17180a = delegate;
    }

    @Override // Vl.I
    public final M B() {
        return this.f17180a.B();
    }

    @Override // Vl.I
    public void G1(C1019j source, long j10) {
        Intrinsics.d(source, "source");
        this.f17180a.G1(source, j10);
    }

    @Override // Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f17180a.close();
    }

    @Override // Vl.I, java.io.Flushable
    public void flush() {
        this.f17180a.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f17180a + ')';
    }
}
