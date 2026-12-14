package Nl;

import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1021l;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class v implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f10968d;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1021l f10969a;

    /* renamed from: b, reason: collision with root package name */
    public final u f10970b;

    /* renamed from: c, reason: collision with root package name */
    public final C0632d f10971c;

    static {
        Logger logger = Logger.getLogger(g.class.getName());
        Intrinsics.c(logger, "getLogger(Http2::class.java.name)");
        f10968d = logger;
    }

    public v(Vl.E source) {
        Intrinsics.d(source, "source");
        this.f10969a = source;
        u uVar = new u(source);
        this.f10970b = uVar;
        this.f10971c = new C0632d(uVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x023b, code lost:
    
        throw new java.io.IOException(j0.f.f(r15, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(boolean r19, Nl.m r20) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Nl.v.a(boolean, Nl.m):boolean");
    }

    public final void b(m mVar, int i10, int i11, int i12) {
        int i13;
        boolean z5;
        long j10;
        boolean z6;
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i11 & 8) != 0) {
            byte readByte = this.f10969a.readByte();
            byte[] bArr = Hl.b.f6703a;
            i13 = readByte & 255;
        } else {
            i13 = 0;
        }
        int a2 = t.a(i10, i11, i13);
        InterfaceC1021l source = this.f10969a;
        Intrinsics.d(source, "source");
        r rVar = mVar.f10917b;
        long j11 = 0;
        if (i12 == 0 || (i12 & 1) != 0) {
            z c2 = rVar.c(i12);
            if (c2 == null) {
                mVar.f10917b.h(i12, EnumC0630b.PROTOCOL_ERROR);
                long j12 = a2;
                mVar.f10917b.f(j12);
                source.skip(j12);
            } else {
                byte[] bArr2 = Hl.b.f6703a;
                x xVar = c2.f10990i;
                long j13 = a2;
                xVar.getClass();
                long j14 = j13;
                while (true) {
                    if (j14 <= j11) {
                        z zVar = xVar.f10981f;
                        byte[] bArr3 = Hl.b.f6703a;
                        zVar.f10983b.f(j13);
                        break;
                    }
                    synchronized (xVar.f10981f) {
                        z5 = xVar.f10977b;
                        j10 = j11;
                        z6 = xVar.f10979d.f17162b + j14 > xVar.f10976a;
                        Unit unit = Unit.INSTANCE;
                    }
                    if (z6) {
                        source.skip(j14);
                        xVar.f10981f.e(EnumC0630b.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z5) {
                        source.skip(j14);
                        break;
                    }
                    long J1 = source.J1(xVar.f10978c, j14);
                    if (J1 == -1) {
                        throw new EOFException();
                    }
                    j14 -= J1;
                    z zVar2 = xVar.f10981f;
                    synchronized (zVar2) {
                        try {
                            if (xVar.f10980e) {
                                xVar.f10978c.a();
                            } else {
                                C1019j c1019j = xVar.f10979d;
                                boolean z11 = c1019j.f17162b == j10;
                                c1019j.S(xVar.f10978c);
                                if (z11) {
                                    zVar2.notifyAll();
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    j11 = j10;
                }
                if (z10) {
                    c2.i(Hl.b.f6704b, true);
                }
            }
        } else {
            C1019j c1019j2 = new C1019j();
            long j15 = a2;
            source.n(j15);
            source.J1(c1019j2, j15);
            rVar.f10940i.c(new n(rVar.f10934c + '[' + i12 + "] onData", rVar, i12, c1019j2, a2, z10), 0L);
        }
        this.f10969a.skip(i13);
    }

    public final List c(int i10, int i11, int i12, int i13) {
        u uVar = this.f10970b;
        uVar.f10966e = i10;
        uVar.f10963b = i10;
        uVar.f10967f = i11;
        uVar.f10964c = i12;
        uVar.f10965d = i13;
        C0632d c0632d = this.f10971c;
        Vl.E e10 = c0632d.f10888c;
        ArrayList arrayList = c0632d.f10887b;
        while (!e10.n1()) {
            byte readByte = e10.readByte();
            byte[] bArr = Hl.b.f6703a;
            int i14 = readByte & 255;
            if (i14 == 128) {
                throw new IOException("index == 0");
            }
            if ((readByte & 128) == 128) {
                int e11 = c0632d.e(i14, 127);
                int i15 = e11 - 1;
                if (i15 >= 0) {
                    C0631c[] c0631cArr = f.f10901a;
                    if (i15 <= c0631cArr.length - 1) {
                        arrayList.add(c0631cArr[i15]);
                    }
                }
                int length = c0632d.f10890e + 1 + (i15 - f.f10901a.length);
                if (length >= 0) {
                    C0631c[] c0631cArr2 = c0632d.f10889d;
                    if (length < c0631cArr2.length) {
                        C0631c c0631c = c0631cArr2[length];
                        Intrinsics.checkNotNull(c0631c);
                        arrayList.add(c0631c);
                    }
                }
                throw new IOException(j0.f.f(e11, "Header index too large "));
            }
            if (i14 == 64) {
                C0631c[] c0631cArr3 = f.f10901a;
                C1022m d7 = c0632d.d();
                f.a(d7);
                c0632d.c(new C0631c(d7, c0632d.d()));
            } else if ((readByte & 64) == 64) {
                c0632d.c(new C0631c(c0632d.b(c0632d.e(i14, 63) - 1), c0632d.d()));
            } else if ((readByte & 32) == 32) {
                int e12 = c0632d.e(i14, 31);
                c0632d.f10886a = e12;
                if (e12 < 0 || e12 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + c0632d.f10886a);
                }
                int i16 = c0632d.f10892g;
                if (e12 < i16) {
                    if (e12 == 0) {
                        ArraysKt.E(0, r7.length, null, c0632d.f10889d);
                        c0632d.f10890e = c0632d.f10889d.length - 1;
                        c0632d.f10891f = 0;
                        c0632d.f10892g = 0;
                    } else {
                        c0632d.a(i16 - e12);
                    }
                }
            } else if (i14 == 16 || i14 == 0) {
                C0631c[] c0631cArr4 = f.f10901a;
                C1022m d8 = c0632d.d();
                f.a(d8);
                arrayList.add(new C0631c(d8, c0632d.d()));
            } else {
                arrayList.add(new C0631c(c0632d.b(c0632d.e(i14, 15) - 1), c0632d.d()));
            }
        }
        List G02 = CollectionsKt.G0(arrayList);
        arrayList.clear();
        return G02;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10969a.close();
    }

    public final void d(m mVar, int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        int i13 = 0;
        boolean z5 = (i11 & 1) != 0;
        if ((i11 & 8) != 0) {
            byte readByte = this.f10969a.readByte();
            byte[] bArr = Hl.b.f6703a;
            i13 = readByte & 255;
        }
        if ((i11 & 32) != 0) {
            InterfaceC1021l interfaceC1021l = this.f10969a;
            interfaceC1021l.readInt();
            interfaceC1021l.readByte();
            byte[] bArr2 = Hl.b.f6703a;
            i10 -= 5;
        }
        List headerBlock = c(t.a(i10, i11, i13), i13, i11, i12);
        Intrinsics.d(headerBlock, "headerBlock");
        r rVar = mVar.f10917b;
        if (i12 != 0 && (i12 & 1) == 0) {
            rVar.f10940i.c(new o(rVar.f10934c + '[' + i12 + "] onHeaders", rVar, i12, headerBlock, z5), 0L);
            return;
        }
        synchronized (rVar) {
            z c2 = rVar.c(i12);
            if (c2 != null) {
                Unit unit = Unit.INSTANCE;
                c2.i(Hl.b.v(headerBlock), z5);
                return;
            }
            if (rVar.f10937f) {
                return;
            }
            if (i12 <= rVar.f10935d) {
                return;
            }
            if (i12 % 2 == rVar.f10936e % 2) {
                return;
            }
            z zVar = new z(i12, rVar, false, z5, Hl.b.v(headerBlock));
            rVar.f10935d = i12;
            rVar.f10933b.put(Integer.valueOf(i12), zVar);
            rVar.f10938g.e().c(new k(rVar.f10934c + '[' + i12 + "] onStream", rVar, zVar), 0L);
        }
    }

    public final void e(m mVar, int i10, int i11, int i12) {
        int i13;
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i11 & 8) != 0) {
            byte readByte = this.f10969a.readByte();
            byte[] bArr = Hl.b.f6703a;
            i13 = readByte & 255;
        } else {
            i13 = 0;
        }
        int readInt = this.f10969a.readInt() & Integer.MAX_VALUE;
        List requestHeaders = c(t.a(i10 - 4, i11, i13), i13, i11, i12);
        Intrinsics.d(requestHeaders, "requestHeaders");
        r rVar = mVar.f10917b;
        synchronized (rVar) {
            if (rVar.f10953y.contains(Integer.valueOf(readInt))) {
                rVar.h(readInt, EnumC0630b.PROTOCOL_ERROR);
                return;
            }
            rVar.f10953y.add(Integer.valueOf(readInt));
            rVar.f10940i.c(new o(rVar.f10934c + '[' + readInt + "] onRequest", rVar, readInt, requestHeaders, 1), 0L);
        }
    }
}
