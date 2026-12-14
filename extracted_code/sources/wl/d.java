package Wl;

import Vl.C1019j;
import Vl.K;
import Vl.r;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d extends r {

    /* renamed from: b, reason: collision with root package name */
    public final long f18106b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18107c;

    /* renamed from: d, reason: collision with root package name */
    public long f18108d;

    public d(K k10, long j10, boolean z5) {
        super(k10);
        this.f18106b = j10;
        this.f18107c = z5;
    }

    @Override // Vl.r, Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        long j11 = this.f18108d;
        long j12 = this.f18106b;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f18107c) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long J1 = super.J1(sink, j10);
        if (J1 != -1) {
            this.f18108d += J1;
        }
        long j14 = this.f18108d;
        if ((j14 >= j12 || J1 != -1) && j14 <= j12) {
            return J1;
        }
        if (J1 > 0 && j14 > j12) {
            long j15 = sink.f17162b - (j14 - j12);
            C1019j c1019j = new C1019j();
            c1019j.S(sink);
            sink.G1(c1019j, j15);
            c1019j.a();
        }
        StringBuilder n = j0.f.n("expected ", j12, " bytes but got ");
        n.append(this.f18108d);
        throw new IOException(n.toString());
    }
}
