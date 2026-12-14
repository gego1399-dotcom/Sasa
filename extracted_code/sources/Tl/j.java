package Tl;

import Kl.m;
import Rh.C;
import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1021l;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1021l f15879a;

    /* renamed from: b, reason: collision with root package name */
    public final i f15880b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15881c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15882d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15883e;

    /* renamed from: f, reason: collision with root package name */
    public int f15884f;

    /* renamed from: g, reason: collision with root package name */
    public long f15885g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15886h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15887i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f15888j;

    /* renamed from: k, reason: collision with root package name */
    public final C1019j f15889k;

    /* renamed from: l, reason: collision with root package name */
    public final C1019j f15890l;
    public a m;
    public final byte[] n;

    public j(InterfaceC1021l source, g frameCallback, boolean z5, boolean z6) {
        Intrinsics.d(source, "source");
        Intrinsics.d(frameCallback, "frameCallback");
        this.f15879a = source;
        this.f15880b = frameCallback;
        this.f15881c = z5;
        this.f15882d = z6;
        this.f15889k = new C1019j();
        this.f15890l = new C1019j();
        this.n = null;
    }

    public final void a() {
        String str;
        short s6;
        j jVar;
        k kVar;
        long j10 = this.f15885g;
        if (j10 > 0) {
            this.f15879a.Y0(this.f15889k, j10);
        }
        switch (this.f15884f) {
            case 8:
                C1019j c1019j = this.f15889k;
                long j11 = c1019j.f17162b;
                if (j11 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                m mVar = null;
                if (j11 != 0) {
                    s6 = c1019j.readShort();
                    str = this.f15889k.m();
                    String f6 = (s6 < 1000 || s6 >= 5000) ? j0.f.f(s6, "Code must be in range [1000,5000): ") : ((1004 > s6 || s6 >= 1007) && (1015 > s6 || s6 >= 3000)) ? null : C.j(s6, "Code ", " is reserved and may not be used.");
                    if (f6 != null) {
                        throw new ProtocolException(f6);
                    }
                } else {
                    str = "";
                    s6 = 1005;
                }
                g webSocket = (g) this.f15880b;
                webSocket.getClass();
                if (s6 == -1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                synchronized (webSocket) {
                    try {
                        if (webSocket.f15869s != -1) {
                            throw new IllegalStateException("already closed");
                        }
                        webSocket.f15869s = s6;
                        webSocket.f15870t = str;
                        if (webSocket.f15868r && webSocket.f15866p.isEmpty()) {
                            m mVar2 = webSocket.n;
                            webSocket.n = null;
                            jVar = webSocket.f15862j;
                            webSocket.f15862j = null;
                            kVar = webSocket.f15863k;
                            webSocket.f15863k = null;
                            webSocket.f15864l.e();
                            mVar = mVar2;
                        } else {
                            jVar = null;
                            kVar = null;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    webSocket.f15854b.getClass();
                    Intrinsics.d(webSocket, "webSocket");
                    if (mVar != null) {
                        webSocket.f15854b.s(webSocket, s6, str);
                    }
                    this.f15883e = true;
                    return;
                } finally {
                    if (mVar != null) {
                        Hl.b.d(mVar);
                    }
                    if (jVar != null) {
                        Hl.b.d(jVar);
                    }
                    if (kVar != null) {
                        Hl.b.d(kVar);
                    }
                }
            case 9:
                i iVar = this.f15880b;
                C1019j c1019j2 = this.f15889k;
                C1022m payload = c1019j2.X0(c1019j2.f17162b);
                g gVar = (g) iVar;
                synchronized (gVar) {
                    try {
                        Intrinsics.d(payload, "payload");
                        if (!gVar.u && (!gVar.f15868r || !gVar.f15866p.isEmpty())) {
                            gVar.f15865o.add(payload);
                            gVar.g();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                i iVar2 = this.f15880b;
                C1019j c1019j3 = this.f15889k;
                C1022m payload2 = c1019j3.X0(c1019j3.f17162b);
                g gVar2 = (g) iVar2;
                synchronized (gVar2) {
                    Intrinsics.d(payload2, "payload");
                    gVar2.f15872w = false;
                }
                return;
            default:
                int i10 = this.f15884f;
                byte[] bArr = Hl.b.f6703a;
                String hexString = Integer.toHexString(i10);
                Intrinsics.c(hexString, "toHexString(this)");
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    public final void b() {
        boolean z5;
        if (this.f15883e) {
            throw new IOException("closed");
        }
        InterfaceC1021l interfaceC1021l = this.f15879a;
        long h6 = interfaceC1021l.B().h();
        interfaceC1021l.B().b();
        try {
            byte readByte = interfaceC1021l.readByte();
            byte[] bArr = Hl.b.f6703a;
            interfaceC1021l.B().g(h6, TimeUnit.NANOSECONDS);
            int i10 = readByte & 15;
            this.f15884f = i10;
            boolean z6 = (readByte & 128) != 0;
            this.f15886h = z6;
            boolean z10 = (readByte & 8) != 0;
            this.f15887i = z10;
            if (z10 && !z6) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z11 = (readByte & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z11) {
                    z5 = false;
                } else {
                    if (!this.f15881c) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z5 = true;
                }
                this.f15888j = z5;
            } else if (z11) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((readByte & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((readByte & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte readByte2 = interfaceC1021l.readByte();
            boolean z12 = (readByte2 & 128) != 0;
            if (z12) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j10 = readByte2 & Byte.MAX_VALUE;
            this.f15885g = j10;
            if (j10 == 126) {
                this.f15885g = interfaceC1021l.readShort() & 65535;
            } else if (j10 == 127) {
                long readLong = interfaceC1021l.readLong();
                this.f15885g = readLong;
                if (readLong < 0) {
                    StringBuilder sb2 = new StringBuilder("Frame length 0x");
                    String hexString = Long.toHexString(this.f15885g);
                    Intrinsics.c(hexString, "toHexString(this)");
                    sb2.append(hexString);
                    sb2.append(" > 0x7FFFFFFFFFFFFFFF");
                    throw new ProtocolException(sb2.toString());
                }
            }
            if (this.f15887i && this.f15885g > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z12) {
                byte[] bArr2 = this.n;
                Intrinsics.checkNotNull(bArr2);
                interfaceC1021l.readFully(bArr2);
            }
        } catch (Throwable th2) {
            interfaceC1021l.B().g(h6, TimeUnit.NANOSECONDS);
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a aVar = this.m;
        if (aVar != null) {
            aVar.close();
        }
    }
}
