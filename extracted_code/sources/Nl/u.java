package Nl;

import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1021l;
import Vl.K;
import Vl.M;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class u implements K {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1021l f10962a;

    /* renamed from: b, reason: collision with root package name */
    public int f10963b;

    /* renamed from: c, reason: collision with root package name */
    public int f10964c;

    /* renamed from: d, reason: collision with root package name */
    public int f10965d;

    /* renamed from: e, reason: collision with root package name */
    public int f10966e;

    /* renamed from: f, reason: collision with root package name */
    public int f10967f;

    public u(InterfaceC1021l source) {
        Intrinsics.d(source, "source");
        this.f10962a = source;
    }

    @Override // Vl.K
    public final M B() {
        return this.f10962a.B();
    }

    @Override // Vl.K
    public final long J1(C1019j sink, long j10) {
        int i10;
        int readInt;
        Intrinsics.d(sink, "sink");
        do {
            int i11 = this.f10966e;
            InterfaceC1021l interfaceC1021l = this.f10962a;
            if (i11 == 0) {
                interfaceC1021l.skip(this.f10967f);
                this.f10967f = 0;
                if ((this.f10964c & 4) == 0) {
                    i10 = this.f10965d;
                    int t9 = Hl.b.t(interfaceC1021l);
                    this.f10966e = t9;
                    this.f10963b = t9;
                    int readByte = interfaceC1021l.readByte() & 255;
                    this.f10964c = interfaceC1021l.readByte() & 255;
                    Logger logger = v.f10968d;
                    if (logger.isLoggable(Level.FINE)) {
                        C1022m c1022m = g.f10903a;
                        logger.fine(g.a(true, this.f10965d, this.f10963b, readByte, this.f10964c));
                    }
                    readInt = interfaceC1021l.readInt() & Integer.MAX_VALUE;
                    this.f10965d = readInt;
                    if (readByte != 9) {
                        throw new IOException(readByte + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long J1 = interfaceC1021l.J1(sink, Math.min(j10, i11));
                if (J1 != -1) {
                    this.f10966e -= (int) J1;
                    return J1;
                }
            }
            return -1L;
        } while (readInt == i10);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
