package Ml;

import A.B;
import Kl.n;
import Vl.C1019j;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f10448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f10449e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, long j10) {
        super(gVar);
        this.f10449e = gVar;
        this.f10448d = j10;
        if (j10 == 0) {
            a();
        }
    }

    @Override // Ml.a, Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(B.k(j10, "byteCount < 0: ").toString());
        }
        if (this.f10439b) {
            throw new IllegalStateException("closed");
        }
        long j11 = this.f10448d;
        if (j11 == 0) {
            return -1L;
        }
        long J1 = super.J1(sink, Math.min(j11, j10));
        if (J1 == -1) {
            ((n) this.f10449e.f10459d).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        long j12 = this.f10448d - J1;
        this.f10448d = j12;
        if (j12 == 0) {
            a();
        }
        return J1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z5;
        if (this.f10439b) {
            return;
        }
        if (this.f10448d != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = Hl.b.f6703a;
            Intrinsics.d(timeUnit, "timeUnit");
            try {
                z5 = Hl.b.u(this, 100);
            } catch (IOException unused) {
                z5 = false;
            }
            if (!z5) {
                ((n) this.f10449e.f10459d).k();
                a();
            }
        }
        this.f10439b = true;
    }
}
