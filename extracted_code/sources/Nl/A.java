package Nl;

import Vl.C1019j;
import Vl.InterfaceC1020k;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class A implements Closeable {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f10856f = Logger.getLogger(g.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1020k f10857a;

    /* renamed from: b, reason: collision with root package name */
    public final C1019j f10858b;

    /* renamed from: c, reason: collision with root package name */
    public int f10859c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10860d;

    /* renamed from: e, reason: collision with root package name */
    public final C0633e f10861e;

    public A(Vl.C sink) {
        Intrinsics.d(sink, "sink");
        this.f10857a = sink;
        C1019j c1019j = new C1019j();
        this.f10858b = c1019j;
        this.f10859c = 16384;
        this.f10861e = new C0633e(c1019j);
    }

    public final synchronized void a(D peerSettings) {
        try {
            Intrinsics.d(peerSettings, "peerSettings");
            if (this.f10860d) {
                throw new IOException("closed");
            }
            int i10 = this.f10859c;
            int i11 = peerSettings.f10866a;
            if ((i11 & 32) != 0) {
                i10 = peerSettings.f10867b[5];
            }
            this.f10859c = i10;
            if (((i11 & 2) != 0 ? peerSettings.f10867b[1] : -1) != -1) {
                C0633e c0633e = this.f10861e;
                int i12 = (i11 & 2) != 0 ? peerSettings.f10867b[1] : -1;
                c0633e.getClass();
                int min = Math.min(i12, 16384);
                int i13 = c0633e.f10896d;
                if (i13 != min) {
                    if (min < i13) {
                        c0633e.f10894b = Math.min(c0633e.f10894b, min);
                    }
                    c0633e.f10895c = true;
                    c0633e.f10896d = min;
                    int i14 = c0633e.f10900h;
                    if (min < i14) {
                        if (min == 0) {
                            C0631c[] c0631cArr = c0633e.f10897e;
                            ArraysKt.E(0, c0631cArr.length, null, c0631cArr);
                            c0633e.f10898f = c0633e.f10897e.length - 1;
                            c0633e.f10899g = 0;
                            c0633e.f10900h = 0;
                        } else {
                            c0633e.a(i14 - min);
                        }
                    }
                }
            }
            c(0, 0, 4, 1);
            this.f10857a.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(boolean z5, int i10, C1019j c1019j, int i11) {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        c(i10, i11, 0, z5 ? 1 : 0);
        if (i11 > 0) {
            InterfaceC1020k interfaceC1020k = this.f10857a;
            Intrinsics.checkNotNull(c1019j);
            interfaceC1020k.G1(c1019j, i11);
        }
    }

    public final void c(int i10, int i11, int i12, int i13) {
        Level level = Level.FINE;
        Logger logger = f10856f;
        if (logger.isLoggable(level)) {
            logger.fine(g.a(false, i10, i11, i12, i13));
        }
        if (i11 > this.f10859c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f10859c + ": " + i11).toString());
        }
        if ((Integer.MIN_VALUE & i10) != 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "reserved bit set: ").toString());
        }
        byte[] bArr = Hl.b.f6703a;
        InterfaceC1020k interfaceC1020k = this.f10857a;
        Intrinsics.d(interfaceC1020k, "<this>");
        interfaceC1020k.writeByte((i11 >>> 16) & 255);
        interfaceC1020k.writeByte((i11 >>> 8) & 255);
        interfaceC1020k.writeByte(i11 & 255);
        interfaceC1020k.writeByte(i12 & 255);
        interfaceC1020k.writeByte(i13 & 255);
        interfaceC1020k.writeInt(i10 & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f10860d = true;
        this.f10857a.close();
    }

    public final synchronized void d(int i10, EnumC0630b enumC0630b, byte[] bArr) {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        if (enumC0630b.f10876a == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        c(0, bArr.length + 8, 7, 0);
        this.f10857a.writeInt(i10);
        this.f10857a.writeInt(enumC0630b.f10876a);
        if (bArr.length != 0) {
            this.f10857a.write(bArr);
        }
        this.f10857a.flush();
    }

    public final synchronized void e(boolean z5, int i10, ArrayList arrayList) {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        this.f10861e.d(arrayList);
        long j10 = this.f10858b.f17162b;
        long min = Math.min(this.f10859c, j10);
        int i11 = j10 == min ? 4 : 0;
        if (z5) {
            i11 |= 1;
        }
        c(i10, (int) min, 1, i11);
        this.f10857a.G1(this.f10858b, min);
        if (j10 > min) {
            long j11 = j10 - min;
            while (j11 > 0) {
                long min2 = Math.min(this.f10859c, j11);
                j11 -= min2;
                c(i10, (int) min2, 9, j11 == 0 ? 4 : 0);
                this.f10857a.G1(this.f10858b, min2);
            }
        }
    }

    public final synchronized void f(int i10, int i11, boolean z5) {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        c(0, 8, 6, z5 ? 1 : 0);
        this.f10857a.writeInt(i10);
        this.f10857a.writeInt(i11);
        this.f10857a.flush();
    }

    public final synchronized void flush() {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        this.f10857a.flush();
    }

    public final synchronized void g(int i10, EnumC0630b enumC0630b) {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        if (enumC0630b.f10876a == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        c(i10, 4, 3, 0);
        this.f10857a.writeInt(enumC0630b.f10876a);
        this.f10857a.flush();
    }

    public final synchronized void h(int i10, long j10) {
        if (this.f10860d) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        c(i10, 4, 8, 0);
        this.f10857a.writeInt((int) j10);
        this.f10857a.flush();
    }
}
