package Kl;

import Vl.C1019j;
import Vl.K;
import Vl.r;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d extends r {

    /* renamed from: b, reason: collision with root package name */
    public final long f9285b;

    /* renamed from: c, reason: collision with root package name */
    public long f9286c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9287d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9288e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9289f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f9290g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, K delegate, long j10) {
        super(delegate);
        Intrinsics.d(delegate, "delegate");
        this.f9290g = eVar;
        this.f9285b = j10;
        this.f9287d = true;
        if (j10 == 0) {
            a(null);
        }
    }

    @Override // Vl.r, Vl.K
    public final long J1(C1019j sink, long j10) {
        Intrinsics.d(sink, "sink");
        if (this.f9289f) {
            throw new IllegalStateException("closed");
        }
        try {
            long J1 = this.f17181a.J1(sink, j10);
            if (this.f9287d) {
                this.f9287d = false;
            }
            if (J1 == -1) {
                a(null);
                return -1L;
            }
            long j11 = this.f9286c + J1;
            long j12 = this.f9285b;
            if (j12 == -1 || j11 <= j12) {
                this.f9286c = j11;
                if (j11 == j12) {
                    a(null);
                }
                return J1;
            }
            throw new ProtocolException("expected " + j12 + " bytes but received " + j11);
        } catch (IOException e10) {
            throw a(e10);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f9288e) {
            return iOException;
        }
        this.f9288e = true;
        if (iOException == null && this.f9287d) {
            this.f9287d = false;
        }
        return this.f9290g.a(true, false, iOException);
    }

    @Override // Vl.r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9289f) {
            return;
        }
        this.f9289f = true;
        try {
            super.close();
            a(null);
        } catch (IOException e10) {
            throw a(e10);
        }
    }
}
