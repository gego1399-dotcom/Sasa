package Vl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class r implements K {

    /* renamed from: a, reason: collision with root package name */
    public final K f17181a;

    public r(K delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f17181a = delegate;
    }

    @Override // Vl.K
    public final M B() {
        return this.f17181a.B();
    }

    @Override // Vl.K
    public long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        return this.f17181a.J1(sink, j10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f17181a.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f17181a + ')';
    }
}
