package Vl;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class C implements InterfaceC1020k {

    /* renamed from: a, reason: collision with root package name */
    public final I f17109a;

    /* renamed from: b, reason: collision with root package name */
    public final C1019j f17110b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17111c;

    public C(I sink) {
        Intrinsics.d(sink, "sink");
        this.f17109a = sink;
        this.f17110b = new C1019j();
    }

    @Override // Vl.I
    public final M B() {
        return this.f17109a.B();
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k C1(int i10, byte[] bArr) {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.write(bArr, 0, i10);
        a();
        return this;
    }

    @Override // Vl.I
    public final void G1(C1019j source, long j10) {
        Intrinsics.d(source, "source");
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.G1(source, j10);
        a();
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k K1(long j10) {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.T(j10);
        a();
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k M() {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        C1019j c1019j = this.f17110b;
        long j10 = c1019j.f17162b;
        if (j10 > 0) {
            this.f17109a.G1(c1019j, j10);
        }
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k O1(int i10, int i11, String string) {
        Intrinsics.d(string, "string");
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.g0(i10, i11, string);
        a();
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k Q0(long j10) {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.C(j10);
        a();
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final long S(K k10) {
        long j10 = 0;
        while (true) {
            long J1 = ((C1014e) k10).J1(this.f17110b, 8192L);
            if (J1 == -1) {
                return j10;
            }
            j10 += J1;
            a();
        }
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k Z1(C1022m byteString) {
        Intrinsics.d(byteString, "byteString");
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.u(byteString);
        a();
        return this;
    }

    public final InterfaceC1020k a() {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        C1019j c1019j = this.f17110b;
        long c2 = c1019j.c();
        if (c2 > 0) {
            this.f17109a.G1(c1019j, c2);
        }
        return this;
    }

    @Override // Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        I i10 = this.f17109a;
        if (this.f17111c) {
            return;
        }
        try {
            C1019j c1019j = this.f17110b;
            long j10 = c1019j.f17162b;
            if (j10 > 0) {
                i10.G1(c1019j, j10);
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            i10.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f17111c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // Vl.InterfaceC1020k, Vl.I, java.io.Flushable
    public final void flush() {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        C1019j c1019j = this.f17110b;
        long j10 = c1019j.f17162b;
        I i10 = this.f17109a;
        if (j10 > 0) {
            i10.G1(c1019j, j10);
        }
        i10.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f17111c;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k m0(String string) {
        Intrinsics.d(string, "string");
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.i0(string);
        a();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f17109a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        Intrinsics.d(source, "source");
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        int write = this.f17110b.write(source);
        a();
        return write;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k writeByte(int i10) {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.v(i10);
        a();
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k writeInt(int i10) {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.X(i10);
        a();
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k writeShort(int i10) {
        if (this.f17111c) {
            throw new IllegalStateException("closed");
        }
        this.f17110b.e0(i10);
        a();
        return this;
    }

    @Override // Vl.InterfaceC1020k
    public final C1019j y() {
        return this.f17110b;
    }

    @Override // Vl.InterfaceC1020k
    public final InterfaceC1020k write(byte[] source) {
        Intrinsics.d(source, "source");
        if (!this.f17111c) {
            this.f17110b.m3write(source);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
