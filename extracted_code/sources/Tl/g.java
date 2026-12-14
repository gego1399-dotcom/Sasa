package Tl;

import Gl.A;
import Gl.B;
import Gl.D;
import Gl.I;
import Gl.P;
import Gl.z;
import Kl.m;
import Rh.C;
import Vl.AbstractC1010a;
import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1020k;
import Vl.InterfaceC1021l;
import Vl.u;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import oj.RunnableC4532c;
import uj.C4979a;
import xe.C5200d;

/* loaded from: classes4.dex */
public final class g implements P, i {

    /* renamed from: x, reason: collision with root package name */
    public static final List f15852x = o.h(B.HTTP_1_1);

    /* renamed from: a, reason: collision with root package name */
    public final D f15853a;

    /* renamed from: b, reason: collision with root package name */
    public final C4479d f15854b;

    /* renamed from: c, reason: collision with root package name */
    public final Random f15855c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15856d;

    /* renamed from: e, reason: collision with root package name */
    public h f15857e;

    /* renamed from: f, reason: collision with root package name */
    public final long f15858f;

    /* renamed from: g, reason: collision with root package name */
    public final String f15859g;

    /* renamed from: h, reason: collision with root package name */
    public Kl.j f15860h;

    /* renamed from: i, reason: collision with root package name */
    public e f15861i;

    /* renamed from: j, reason: collision with root package name */
    public j f15862j;

    /* renamed from: k, reason: collision with root package name */
    public k f15863k;

    /* renamed from: l, reason: collision with root package name */
    public final Jl.c f15864l;
    public String m;
    public m n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayDeque f15865o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayDeque f15866p;

    /* renamed from: q, reason: collision with root package name */
    public long f15867q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f15868r;

    /* renamed from: s, reason: collision with root package name */
    public int f15869s;

    /* renamed from: t, reason: collision with root package name */
    public String f15870t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f15871v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15872w;

    public g(Jl.e taskRunner, D originalRequest, C4479d listener, Random random, long j10, long j11) {
        Intrinsics.d(taskRunner, "taskRunner");
        Intrinsics.d(originalRequest, "originalRequest");
        Intrinsics.d(listener, "listener");
        this.f15853a = originalRequest;
        this.f15854b = listener;
        this.f15855c = random;
        this.f15856d = j10;
        this.f15857e = null;
        this.f15858f = j11;
        this.f15864l = taskRunner.e();
        this.f15865o = new ArrayDeque();
        this.f15866p = new ArrayDeque();
        this.f15869s = -1;
        String str = originalRequest.f5830b;
        if (!Intrinsics.areEqual("GET", str)) {
            throw new IllegalArgumentException(C.p("Request must be GET: ", str).toString());
        }
        C1022m c1022m = C1022m.f17163d;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        Unit unit = Unit.INSTANCE;
        this.f15859g = AbstractC1010a.a(C5200d.m(-1234567890, bArr).f17164a);
    }

    public final void a(I i10, Kl.e eVar) {
        int i11 = i10.f5855d;
        if (i11 != 101) {
            StringBuilder sb2 = new StringBuilder("Expected HTTP 101 response but was '");
            sb2.append(i11);
            sb2.append(' ');
            throw new ProtocolException(C.s(sb2, i10.f5854c, '\''));
        }
        String a2 = I.a(i10, "Connection");
        if (!"Upgrade".equalsIgnoreCase(a2)) {
            throw new ProtocolException(C.i('\'', "Expected 'Connection' header value 'Upgrade' but was '", a2));
        }
        String a10 = I.a(i10, "Upgrade");
        if (!"websocket".equalsIgnoreCase(a10)) {
            throw new ProtocolException(C.i('\'', "Expected 'Upgrade' header value 'websocket' but was '", a10));
        }
        String a11 = I.a(i10, "Sec-WebSocket-Accept");
        C1022m c1022m = C1022m.f17163d;
        String a12 = AbstractC1010a.a(C5200d.f(this.f15859g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").b("SHA-1").f17164a);
        if (Intrinsics.areEqual(a12, a11)) {
            if (eVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + a12 + "' but was '" + a11 + '\'');
    }

    public final boolean b(int i10, String str) {
        String str2;
        synchronized (this) {
            C1022m c1022m = null;
            try {
                if (i10 < 1000 || i10 >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i10;
                } else if ((1004 > i10 || i10 >= 1007) && (1015 > i10 || i10 >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i10 + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    Intrinsics.checkNotNull(str2);
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    C1022m c1022m2 = C1022m.f17163d;
                    c1022m = C5200d.f(str);
                    if (c1022m.f17164a.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.u && !this.f15868r) {
                    this.f15868r = true;
                    this.f15866p.add(new c(i10, c1022m));
                    g();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public final void c(A a2) {
        D d7 = this.f15853a;
        if (d7.f5831c.f("Sec-WebSocket-Extensions") != null) {
            d(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        z a10 = a2.a();
        byte[] bArr = Hl.b.f6703a;
        a10.f6012e = new D3.d(10);
        a10.c(f15852x);
        A a11 = new A(a10);
        Gl.C b7 = d7.b();
        b7.h("Upgrade", "websocket");
        b7.h("Connection", "Upgrade");
        b7.h("Sec-WebSocket-Key", this.f15859g);
        b7.h("Sec-WebSocket-Version", "13");
        b7.h("Sec-WebSocket-Extensions", "permessage-deflate");
        D b8 = b7.b();
        Kl.j jVar = new Kl.j(a11, b8, true);
        this.f15860h = jVar;
        Intrinsics.checkNotNull(jVar);
        jVar.d(new io.sentry.internal.debugmeta.b(27, this, b8));
    }

    public final void d(Exception exc, I i10) {
        synchronized (this) {
            if (this.u) {
                return;
            }
            this.u = true;
            m mVar = this.n;
            this.n = null;
            j jVar = this.f15862j;
            this.f15862j = null;
            k kVar = this.f15863k;
            this.f15863k = null;
            this.f15864l.e();
            Unit unit = Unit.INSTANCE;
            try {
                C4479d c4479d = this.f15854b;
                c4479d.getClass();
                C4979a.a(new RunnableC4532c(7, c4479d, exc));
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
        }
    }

    public final void e(String name, m mVar) {
        Intrinsics.d(name, "name");
        h hVar = this.f15857e;
        Intrinsics.checkNotNull(hVar);
        synchronized (this) {
            try {
                this.m = name;
                this.n = mVar;
                this.f15863k = new k((InterfaceC1020k) mVar.f9330c, this.f15855c, hVar.f15873a, hVar.f15875c, this.f15858f);
                this.f15861i = new e(this);
                long j10 = this.f15856d;
                if (j10 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                    this.f15864l.c(new f(name.concat(" ping"), this, nanos), nanos);
                }
                if (!this.f15866p.isEmpty()) {
                    g();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f15862j = new j((InterfaceC1021l) mVar.f9329b, this, hVar.f15873a, hVar.f15877e);
    }

    public final void f() {
        while (this.f15869s == -1) {
            j jVar = this.f15862j;
            Intrinsics.checkNotNull(jVar);
            jVar.b();
            if (!jVar.f15887i) {
                i iVar = jVar.f15880b;
                C1019j c1019j = jVar.f15890l;
                int i10 = jVar.f15884f;
                if (i10 != 1 && i10 != 2) {
                    byte[] bArr = Hl.b.f6703a;
                    String hexString = Integer.toHexString(i10);
                    Intrinsics.c(hexString, "toHexString(this)");
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (!jVar.f15883e) {
                    long j10 = jVar.f15885g;
                    if (j10 > 0) {
                        jVar.f15879a.Y0(c1019j, j10);
                    }
                    if (jVar.f15886h) {
                        if (jVar.f15888j) {
                            a aVar = jVar.m;
                            if (aVar == null) {
                                aVar = new a(jVar.f15882d, 1);
                                jVar.m = aVar;
                            }
                            Inflater inflater = (Inflater) aVar.f15841d;
                            C1019j c1019j2 = aVar.f15840c;
                            if (c1019j2.f17162b != 0) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (aVar.f15839b) {
                                inflater.reset();
                            }
                            c1019j2.S(c1019j);
                            c1019j2.X(65535);
                            long bytesRead = inflater.getBytesRead() + c1019j2.f17162b;
                            do {
                                ((u) aVar.f15842e).a(c1019j, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        if (i10 == 1) {
                            String m = c1019j.m();
                            g gVar = (g) iVar;
                            gVar.getClass();
                            C4479d c4479d = gVar.f15854b;
                            c4479d.getClass();
                            C4979a.a(new RunnableC4532c(5, c4479d, m));
                        } else {
                            C1022m bytes = c1019j.X0(c1019j.f17162b);
                            g gVar2 = (g) iVar;
                            gVar2.getClass();
                            Intrinsics.d(bytes, "bytes");
                            C4479d c4479d2 = gVar2.f15854b;
                            c4479d2.getClass();
                            C4979a.a(new RunnableC4532c(6, c4479d2, bytes));
                        }
                    } else {
                        while (!jVar.f15883e) {
                            jVar.b();
                            if (!jVar.f15887i) {
                                break;
                            } else {
                                jVar.a();
                            }
                        }
                        if (jVar.f15884f != 0) {
                            int i11 = jVar.f15884f;
                            byte[] bArr2 = Hl.b.f6703a;
                            String hexString2 = Integer.toHexString(i11);
                            Intrinsics.c(hexString2, "toHexString(this)");
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    }
                }
                throw new IOException("closed");
            }
            jVar.a();
        }
    }

    public final void g() {
        byte[] bArr = Hl.b.f6703a;
        e eVar = this.f15861i;
        if (eVar != null) {
            this.f15864l.c(eVar, 0L);
        }
    }

    public final synchronized boolean h(int i10, C1022m c1022m) {
        if (!this.u && !this.f15868r) {
            long j10 = this.f15867q;
            byte[] bArr = c1022m.f17164a;
            if (bArr.length + j10 > 16777216) {
                b(1001, null);
                return false;
            }
            this.f15867q = j10 + bArr.length;
            this.f15866p.add(new d(i10, c1022m));
            g();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00da, code lost:
    
        if (r2 < 3000) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076 A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #1 {all -> 0x0085, blocks: (B:20:0x0076, B:28:0x0088, B:30:0x008c, B:31:0x0098, B:34:0x00a4, B:38:0x00a8, B:39:0x00a9, B:40:0x00aa, B:42:0x00ae, B:48:0x0126, B:50:0x012a, B:53:0x0143, B:54:0x0145, B:66:0x00dc, B:69:0x0101, B:70:0x010d, B:75:0x00f0, B:76:0x010e, B:78:0x0118, B:79:0x011b, B:80:0x0146, B:81:0x014b, B:47:0x0123, B:33:0x0099), top: B:18:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0134 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0139 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:20:0x0076, B:28:0x0088, B:30:0x008c, B:31:0x0098, B:34:0x00a4, B:38:0x00a8, B:39:0x00a9, B:40:0x00aa, B:42:0x00ae, B:48:0x0126, B:50:0x012a, B:53:0x0143, B:54:0x0145, B:66:0x00dc, B:69:0x0101, B:70:0x010d, B:75:0x00f0, B:76:0x010e, B:78:0x0118, B:79:0x011b, B:80:0x0146, B:81:0x014b, B:47:0x0123, B:33:0x0099), top: B:18:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:20:0x0076, B:28:0x0088, B:30:0x008c, B:31:0x0098, B:34:0x00a4, B:38:0x00a8, B:39:0x00a9, B:40:0x00aa, B:42:0x00ae, B:48:0x0126, B:50:0x012a, B:53:0x0143, B:54:0x0145, B:66:0x00dc, B:69:0x0101, B:70:0x010d, B:75:0x00f0, B:76:0x010e, B:78:0x0118, B:79:0x011b, B:80:0x0146, B:81:0x014b, B:47:0x0123, B:33:0x0099), top: B:18:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [Tl.k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Tl.g.i():boolean");
    }
}
