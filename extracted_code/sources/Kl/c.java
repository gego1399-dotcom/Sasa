package Kl;

import Vl.C1019j;
import Vl.I;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c extends Vl.q {

    /* renamed from: b, reason: collision with root package name */
    public final long f9280b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9281c;

    /* renamed from: d, reason: collision with root package name */
    public long f9282d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f9284f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, I delegate, long j10) {
        super(delegate);
        Intrinsics.d(delegate, "delegate");
        this.f9284f = eVar;
        this.f9280b = j10;
    }

    @Override // Vl.q, Vl.I
    public final void G1(C1019j source, long j10) {
        Intrinsics.d(source, "source");
        if (this.f9283e) {
            throw new IllegalStateException("closed");
        }
        long j11 = this.f9280b;
        if (j11 != -1 && this.f9282d + j10 > j11) {
            StringBuilder n = j0.f.n("expected ", j11, " bytes but received ");
            n.append(this.f9282d + j10);
            throw new ProtocolException(n.toString());
        }
        try {
            super.G1(source, j10);
            this.f9282d += j10;
        } catch (IOException e10) {
            throw a(e10);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f9281c) {
            return iOException;
        }
        this.f9281c = true;
        return this.f9284f.a(false, true, iOException);
    }

    @Override // Vl.q, Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9283e) {
            return;
        }
        this.f9283e = true;
        long j10 = this.f9280b;
        if (j10 != -1 && this.f9282d != j10) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            a(null);
        } catch (IOException e10) {
            throw a(e10);
        }
    }

    @Override // Vl.q, Vl.I, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            throw a(e10);
        }
    }
}
