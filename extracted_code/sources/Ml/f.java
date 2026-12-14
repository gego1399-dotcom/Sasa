package Ml;

import A.B;
import Vl.C1019j;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f extends a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f10454d;

    @Override // Ml.a, Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(B.k(j10, "byteCount < 0: ").toString());
        }
        if (this.f10439b) {
            throw new IllegalStateException("closed");
        }
        if (this.f10454d) {
            return -1L;
        }
        long J1 = super.J1(sink, j10);
        if (J1 != -1) {
            return J1;
        }
        this.f10454d = true;
        a();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10439b) {
            return;
        }
        if (!this.f10454d) {
            a();
        }
        this.f10439b = true;
    }
}
